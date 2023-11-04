package com.ssafy.enjoytrip.service;

import com.ssafy.enjoytrip.dto.Board;
import com.ssafy.enjoytrip.dto.FileInfo;
import com.ssafy.enjoytrip.dto.Paging;
import com.ssafy.enjoytrip.repository.BoardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Service
public class BoardService {

    private BoardRepository boardRepository;
    @Autowired
    public BoardService(BoardRepository boardRepository){
        this.boardRepository = boardRepository;
    }

    @Transactional
    public void writeArticle(Board boardDto) throws Exception {
        boardRepository.writeArticle(boardDto);
        List<FileInfo> files = boardDto.getFileInfos();
        if(files != null && !files.isEmpty()){
            boardRepository.registerFile(boardDto);
        }
    }

    public List<Board> listArticle(Map<String, String> map) throws Exception { //페이징 처리하기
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
        return boardRepository.listArticle(param);
    }

    public Paging getPagingInfo(Map<String, String> map) throws Exception {
        Map<String, Object> param = new HashMap<String, Object>();
        String key = map.get("key");
        if("user_id".equals(key))
            key = "b.user_id";
        param.put("key", key == null ? "subject" : key);
        param.put("word", map.get("word") == null ? "" : map.get("word"));
        int cnt = boardRepository.getTotalArticleCount(param); //게시판 글의 수
        //Map<String, Object> paging = new HashMap<>();
        //paging.put("pgno", Integer.parseInt(map.get("pgno") == null ? "1" : map.get("pgno")));
        Paging paging = new Paging();
        paging.setBefore(true);
        paging.setNext(true);
        int totalPage = (cnt/Paging.LIST_SIZE) + 1;
        int currentPage = Integer.parseInt(map.get("pgno") == null ? "1" : map.get("pgno"));
        if(currentPage == 1){
            paging.setBefore(false);
        }
        if(currentPage == totalPage){
            paging.setNext(false);
        }
        paging.setStartPg(((currentPage-1) / 10)*10 + 1);
        paging.setEndPg(Math.min(paging.getStartPg() + 9, totalPage));
        return paging;
    }

    public Board getArticle(int articleNo) throws Exception {
        return boardRepository.getArticle(articleNo);
    }

    public void updateHit(int articleNo) throws Exception {
        boardRepository.updateHit(articleNo);
    }

    public void modifyArticle(Board boardDto) throws Exception {
        boardRepository.modifyArticle(boardDto);
    }

    @Transactional
    public void deleteArticle(int articleNo, String path) throws Exception {
        List<FileInfo> filelist = boardRepository.fileInfoList(articleNo);
        boardRepository.deleteFile(articleNo);
        boardRepository.deleteArticle(articleNo);
        //서버에 저장된 파일 삭제
        for(FileInfo fileInfo : filelist) {
            File file = new File(path + File.separator + fileInfo.getSave_folder() + File.separator + fileInfo.getSave_file());
            file.delete();
        }
    }
}
