package com.ssafy.enjoytrip.controller;

import com.ssafy.enjoytrip.dto.Comment;
import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.dto.response.CommentResponse;
import com.ssafy.enjoytrip.service.CommentService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import springfox.documentation.annotations.ApiIgnore;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/comment")
@Api(value = "SSAFY" , tags = {"댓글"})
public class CommentController {

    private final CommentService commentService;

    @GetMapping("/{articleNo}")
    @ApiOperation(value = "원하는 글의 댓글을 가져옵니다.", response = List.class)
    public List<CommentResponse> getComment(@PathVariable Integer articleNo){
        return commentService.getComment(articleNo);
    }

    @ApiOperation(value = "글에 댓글을 등록합니다.", response = Comment.class)
    @PostMapping("")
    public Comment registComment(@ApiIgnore @AuthenticationPrincipal User user, @RequestBody Comment comment){
        return commentService.registComment(user, comment);
    }

    @ApiOperation(value = "댓글을 업데이트합니다.", response = String.class)
    @PatchMapping("")
    public Comment updateComment(@ApiIgnore @AuthenticationPrincipal User user, @RequestBody Comment comment){
        return commentService.updateComment(user, comment);
    }

    @ApiOperation(value = "댓글을 삭제합니다.", response = String.class)
    @DeleteMapping("/{commentId}")
    public Comment deleteComment(@ApiIgnore @AuthenticationPrincipal User user, @PathVariable Integer commentId){
        return commentService.deleteComment(user, commentId);
    }

}
