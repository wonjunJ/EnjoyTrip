package com.ssafy.enjoytrip.controller;

import com.ssafy.enjoytrip.dto.Comment;
import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.dto.response.CommentResponse;
import com.ssafy.enjoytrip.service.CommentService;
import io.swagger.annotations.Api;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/comment")
@Api(value = "SSAFY" , tags = {"댓글"})
public class CommentController {

    private final CommentService commentService;

    @GetMapping("/{articleNo}")
    public List<CommentResponse> getComment(@PathVariable Integer articleNo){
        return commentService.getComment(articleNo);
    }

    @PostMapping("")
    public Comment registComment(@AuthenticationPrincipal User user, @RequestBody Comment comment){
        return commentService.registComment(user, comment);
    }

    @PatchMapping("")
    public Comment updateComment(@AuthenticationPrincipal User user, @RequestBody Comment comment){
        return commentService.updateComment(user, comment);
    }

    @DeleteMapping("/{commentId}")
    public Comment deleteComment(@AuthenticationPrincipal User user, @PathVariable Integer commentId){
        return commentService.deleteComment(user, commentId);
    }

}
