package com.ssafy.enjoytrip.controller;

import com.ssafy.enjoytrip.dto.Board;
import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.service.BoardService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
import springfox.documentation.annotations.ApiIgnore;

import java.io.IOException;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
@Api(value = "SSAFY" , tags = {"공지사항"})
public class NoticeController {
    private final BoardService boardService;

    @ApiOperation(value = "공지사항 글쓰기", response = String.class)
    @PostMapping("/write")
    public String writeNotice(@RequestBody Board boardDto,
                              @ApiIgnore @AuthenticationPrincipal User user) {
        boardDto.setUser_id(user.getUser_id());
        boardDto.setIs_notice(1);
        //System.out.println(user.getUser_id());
        MultipartFile[] files = new MultipartFile[0];
        boardService.writeArticle(boardDto, files);
        return "글 등록 완료";
    }

    @ApiOperation(value = "공지사항 글을 수정합니다.", response = String.class)
    @PutMapping("/modify")
    public String modify(@RequestBody Board boardDto, @ApiIgnore @AuthenticationPrincipal User user) {
        //logger.debug("modify boardDto : {}", boardDto);
        boardService.modifyArticle(boardDto);
        return "수정 완료";
    }

    @ApiOperation(value = "선택된 공지사항을 삭제합니다.", response = String.class)
    @DeleteMapping("/delete/{articleNo}")
    public String delete(@PathVariable("articleNo") int articleNo, @ApiIgnore @AuthenticationPrincipal User user) {
//		boardService.deleteArticle(articleNo, servletContext.getRealPath(UPLOAD_PATH));
        boardService.deleteArticle(articleNo);
        return "삭제 완료";
    }
}
