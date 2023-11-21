package com.ssafy.enjoytrip.service;

import com.ssafy.enjoytrip.dto.Board;
import com.ssafy.enjoytrip.dto.BoardLike;
import com.ssafy.enjoytrip.dto.FileInfo;
import com.ssafy.enjoytrip.dto.Paging;
import com.ssafy.enjoytrip.repository.BoardRepository;
import com.ssafy.enjoytrip.type.ReferenceType;
import com.ssafy.enjoytrip.utils.FileStoreUtil;
import lombok.RequiredArgsConstructor;
import org.apache.ibatis.binding.BindingException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.*;

@Service
@RequiredArgsConstructor
public class BoardService {

    @Value("${file.path}")
    private String uploadPath;

    @Value("${file.path.upload-images}")
    private String uploadImagePath;

    @Value("${file.path.upload-files}")
    private String uploadFilePath;

    private final BoardRepository boardRepository;
    private final FileStoreUtil fileStoreUtil;

    @Transactional
    public Board writeArticle(Board boardDto, MultipartFile[] files) {
        boardRepository.writeArticle(boardDto);
        //System.out.println("파일 이름이 없나");
        if(files != null && files.length != 0){
            List<MultipartFile> flist = Arrays.asList(files);
            List<FileInfo> fileInfos = fileStoreUtil.storeFiles(flist, boardDto.getArticle_no(), ReferenceType.BOARD);
            boardDto.setFileInfos(fileInfos);
        }
//        if(files != null && !files.isEmpty()){
//            boardRepository.registerFile(boardDto);
//        }

        return boardDto;
    }

    public void saveFile(Board boardDto, MultipartFile[] files) throws IOException {
        String today = new SimpleDateFormat("yyMMdd").format(new Date());
        String saveFolder = uploadPath + File.separator + today;
        //logger.debug("저장 폴더 : {}", saveFolder);
        File folder = new File(saveFolder); //이 경로에 해당하는 파일 객체를 만든다.
        if (!folder.exists())
            folder.mkdirs();
        List<FileInfo> fileInfos = new ArrayList<FileInfo>();
        for (MultipartFile mfile : files) {
            FileInfo fileInfoDto = new FileInfo();
            String originalFileName = mfile.getOriginalFilename();
            if (originalFileName != null && !originalFileName.isEmpty()) {
                String saveFileName = UUID.randomUUID().toString()
                        + originalFileName.substring(originalFileName.lastIndexOf('.')); //파일 확장자를 뽑아내기 위해
                fileInfoDto.setSave_folder(today);
                fileInfoDto.setOriginal_file(originalFileName);
                fileInfoDto.setSave_file(saveFileName);
                //logger.debug("원본 파일 이름 : {}, 실제 저장 파일 이름 : {}", mfile.getOriginalFilename(), saveFileName);
                mfile.transferTo(new File(folder, saveFileName)); //실제 파일을 해당 경로에 저장
                fileInfos.add(fileInfoDto);
            }
            //fileInfos.add(fileInfoDto);
        }
        boardDto.setFileInfos(fileInfos);
    }

    public Map<String, Object> listArticle(Map<String, String> map) { //페이징 처리하기
        Map<String, Object> param = new HashMap<String, Object>();
        String key = map.get("key");
        if("user_id".equals(key))
            key = "b.user_id";
        param.put("key", key == null ? "subject" : key);
        param.put("word", map.get("word") == null ? "" : map.get("word"));
        int pgNo = Integer.parseInt(map.get("pgno") == null ? "1" : map.get("pgno"));
        int start = pgNo * Paging.LIST_SIZE - Paging.LIST_SIZE;
        param.put("start", start);
        param.put("listsize", Paging.LIST_SIZE);
        List<Board> list = boardRepository.listArticle(param);
        Paging paging = getPagingInfo(param, pgNo);
        Map<String, Object> json = new HashMap<>();
        json.put("articleList", list);
        json.put("pgInfo", paging);
        return json;
    }

    public List<Board> myListArticle(Map<String, String> map, String userId) { //받아온 userId는 로그인 한 사용자의 아이디
        Map<String, Object> param = new HashMap<String, Object>();
        String key = map.get("key");
        if("user_id".equals(key))
            key = "b.user_id";
        param.put("key", key == null ? "subject" : key);
        param.put("word", map.get("word") == null ? "" : map.get("word"));
        param.put("userid", userId);
        return boardRepository.myListArticle(param);
    }

    private Paging getPagingInfo(Map<String, Object> param, int currentPage) {
        int cnt = boardRepository.getTotalArticleCount(param); //게시판 글의 수
        //Map<String, Object> paging = new HashMap<>();
        //paging.put("pgno", Integer.parseInt(map.get("pgno") == null ? "1" : map.get("pgno")));
        Paging paging = new Paging();
        paging.setBefore(true);
        paging.setNext(true);
        int totalPage = (cnt/Paging.LIST_SIZE) + 1;
        if(currentPage == 1){
            paging.setBefore(false);
        }
        if(currentPage == totalPage){
            paging.setNext(false);
        }
        paging.setStartPg(((currentPage-1) / 10)*10 + 1);
        paging.setEndPg(Math.min(paging.getStartPg() + 9, totalPage));
        paging.setTotalPg(totalPage);
        return paging;
    }

    @Transactional
    public Board getArticle(int articleNo, String userId) { //userId는 로그인 한 사용자의 아이디
        Map<String, Object> param = new HashMap<>();
        param.put("articleNo", articleNo);
        param.put("userId", userId);
        Board article = boardRepository.getArticle(param);
        if(!userId.equals(article.getUser_id())){
            boardRepository.updateHit(articleNo);
        }
        article.setHit(article.getHit() + 1);
        return article;
    }

    @Transactional
    public void clickLike(BoardLike boardLike, String userId) {
        String writer = getBoardWriter(boardLike.getArticle_no()); //게시글 번호로 부터 작성자의 아이디를 얻어온다.
        if(userId.equals(writer)){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "자기글에는 좋아요를 누를 수 없습니다.");
        }
        boardLike.setUser_id(userId);
        int rst;
        try {
            rst = boardRepository.isClickLike(boardLike);
        }catch (BindingException e){ //게시판 좋아요 관리 테이블에 사용자의 이 글번호에 대한 좋아요 기록이 없다.
            boardLike.setIs_done(1);
            boardRepository.clickLike(boardLike);
            boardRepository.updateLike(boardLike.getArticle_no());
            return;
        }
        if(rst != 0){ //누른 좋아요를 취소
            boardLike.setIs_done(0);
            boardRepository.changeLike(boardLike);
            boardRepository.cancelLike(boardLike.getArticle_no());
            //throw new ResponseStatusException(HttpStatus.FORBIDDEN, "이미 좋아요를 누른 글입니다.");
        }else {
            boardLike.setIs_done(1);
            boardRepository.changeLike(boardLike);
            boardRepository.updateLike(boardLike.getArticle_no());
        }
    }

    public String getBoardWriter(int articleNo){
        return boardRepository.getBoardWriter(articleNo);
    }

    public void modifyArticle(Board boardDto) {
        boardRepository.modifyArticle(boardDto);
    }

    @Transactional
    public void deleteArticle(int articleNo) {
        List<FileInfo> filelist = boardRepository.fileInfoList(articleNo);
        if(filelist != null && filelist.size() != 0){
            boardRepository.deleteFile(articleNo);
        }
        boardRepository.deleteArticle(articleNo);
        //서버에 저장된 파일 삭제
        for(FileInfo fileInfo : filelist) {
            File file = new File(uploadPath + File.separator + fileInfo.getSave_folder() + File.separator + fileInfo.getSave_file());
            file.delete();
        }
    }
}
