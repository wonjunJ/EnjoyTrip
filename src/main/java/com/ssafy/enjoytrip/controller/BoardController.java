package com.ssafy.enjoytrip.controller;

import com.ssafy.enjoytrip.dto.Board;
import com.ssafy.enjoytrip.dto.FileInfo;
import com.ssafy.enjoytrip.dto.Paging;
import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.service.BoardService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.apache.http.HttpException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import javax.servlet.http.HttpSession;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.*;

@RestController
@RequestMapping("/board")
@RequiredArgsConstructor
@Api(value = "SSAFY" , tags = {"BOARD"})
public class BoardController {
    private final BoardService boardService;

    @Value("${file.path}")
    private String uploadPath;

    @Value("${file.path.upload-images}")
    private String uploadImagePath;

    @Value("${file.path.upload-files}")
    private String uploadFilePath;

    @ApiOperation(value = "게시판 글쓰기", response = String.class)
    @PostMapping("/write")
    public String write(@RequestBody Board boardDto,
                        @RequestParam(value = "upfile", required = false) MultipartFile[] files,
                        @AuthenticationPrincipal User user) throws IOException {
        //User memberDto = (User) session.getAttribute("userinfo");
        boardDto.setUser_id(user.getUser_id());
        System.out.println(user.getUser_id());

        if (files != null && !files[0].isEmpty()) {
            String today = new SimpleDateFormat("yyMMdd").format(new Date());
            String saveFolder = uploadPath + File.separator + today;
            //logger.debug("저장 폴더 : {}", saveFolder);
            File folder = new File(saveFolder);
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
                }
                fileInfos.add(fileInfoDto);
            }
            boardDto.setFileInfos(fileInfos);
        }
        boardService.writeArticle(boardDto);
        return "글 등록 완료";
    }

    //페이징 처리
    @ApiOperation(value = "게시판에 쓰여진 글들을 반환합니다", response = Map.class)
    @GetMapping("/list")
    public Map<String, Object> list(@RequestParam Map<String, String> map) {
        //logger.debug("list parameter pgno : {}", map.get("pgno"));
        List<Board> list = boardService.listArticle(map);
        Map<String, Object> json = new HashMap<>();
        json.put("articleList", list);
        Paging paging = boardService.getPagingInfo(map);
        json.put("pgInfo", paging);
        //PageNavigation pageNavigation = boardService.makePageNavigation(map);
//            mav.addObject("articles", list);
//            mav.addObject("navigation", pageNavigation);
//            mav.addObject("pgno", map.get("pgno"));
//            mav.addObject("key", map.get("key"));
//            mav.addObject("word", map.get("word"));
//            mav.setViewName("board/list");
        return json;
    }

    @ApiOperation(value = "상세 글 정보를 반환합니다.", response = Board.class)
    @GetMapping("/view/{articleNo}")
    public Board view(@PathVariable("articleNo") int articleNo) {
        //logger.debug("view articleNo : {}", articleNo);
        return boardService.getArticle(articleNo);
    }

    @ApiOperation(value = "글을 수정합니다.", response = String.class)
    @PutMapping("/modify")
    public String modify(@RequestBody Board boardDto, @AuthenticationPrincipal User user) {
        //logger.debug("modify boardDto : {}", boardDto);
        String writer = boardService.getBoardWriter(boardDto.getArticle_no());
        System.out.println(writer);
        if(!writer.equals(user.getUser_id())){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
        boardService.modifyArticle(boardDto);
        return "수정 완료";
    }

    @ApiOperation(value = "선택된 글을 삭제합니다.", response = String.class)
    @DeleteMapping("/delete/{articleNo}")
    public String delete(@PathVariable("articleNo") int articleNo, @AuthenticationPrincipal User user) {
        //logger.debug("delete articleNo : {}", articleNo);
        String writer = boardService.getBoardWriter(articleNo);
        if(!writer.equals(user.getUser_id())){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
//		boardService.deleteArticle(articleNo, servletContext.getRealPath(UPLOAD_PATH));
        boardService.deleteArticle(articleNo, uploadPath);
        return "삭제 완료";
    }
}
