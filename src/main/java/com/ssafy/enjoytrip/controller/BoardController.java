package com.ssafy.enjoytrip.controller;

import com.ssafy.enjoytrip.dto.*;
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
import javax.validation.Valid;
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

    @ApiOperation(value = "게시판 글쓰기", response = String.class)
    @PostMapping(value = "/write", consumes = "multipart/form-data;charset=UTF-8")
    public Board write(@ModelAttribute @Valid Board boardDto,
                        @RequestParam(value = "upfile", required = false) MultipartFile[] files,
                        @AuthenticationPrincipal User user)  {
        //User memberDto = (User) session.getAttribute("userinfo");
        System.out.println(boardDto.getSubject());
        boardDto.setUser_id(user.getUser_id());
        boardDto.setUser_name(user.getUser_name());
        boardDto.setIs_notice(0);
//        if (files != null && !files[0].isEmpty()) {
//            boardService.saveFile(boardDto, files); //서버 저장소에 파일만 저장시키는 로직, DB 접근x
//        }
        return boardService.writeArticle(boardDto, files);
    }

    //페이징 처리
    @ApiOperation(value = "게시판에 쓰여진 글들을 반환합니다", response = Map.class)
    @GetMapping("/list")
    public Map<String, Object> list(@RequestParam Map<String, String> map) {
        //logger.debug("list parameter pgno : {}", map.get("pgno"));
        return boardService.listArticle(map); //json객체를 리턴
    }

    @ApiOperation(value = "내가 쓴 글들을 반환합니다", response = Map.class)
    @GetMapping("/mylist")
    public List<Board> myList(@RequestParam Map<String, String> map, @AuthenticationPrincipal User user) {
        //logger.debug("list parameter pgno : {}", map.get("pgno"));
        return boardService.myListArticle(map, user.getUser_id()); //객체의 리스트를 리턴
    }

    @ApiOperation(value = "상세 글 정보를 반환합니다.", response = Board.class)
    @GetMapping("/view/{articleNo}")
    public Board view(@PathVariable("articleNo") int articleNo, @AuthenticationPrincipal User user) {
        //logger.debug("view articleNo : {}", articleNo);
        return boardService.getArticle(articleNo, user.getUser_id());
    }

    @ApiOperation(value = "좋아요를 클릭합니다.", response = String.class)
    @PutMapping("/like")
    public String clickLike(@RequestBody BoardLike boardLike, @AuthenticationPrincipal User user) {
        boardService.clickLike(boardLike, user.getUser_id());
        return "좋아요를 눌렀습니다.";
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
        boardService.deleteArticle(articleNo);
        return "삭제 완료";
    }
}
