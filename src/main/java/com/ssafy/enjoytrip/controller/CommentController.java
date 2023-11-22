package com.ssafy.enjoytrip.controller;

import com.ssafy.enjoytrip.dto.Comment;
import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.dto.request.DeleteCommentRequest;
import com.ssafy.enjoytrip.dto.response.CommentResponse;
import com.ssafy.enjoytrip.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/comment")
public class CommentController {

    private final CommentService commentService;

    @GetMapping("")
    public List<CommentResponse> getComment(@RequestParam int articleNo){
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

    @DeleteMapping("")
    public Comment deleteComment(@AuthenticationPrincipal User user, @RequestBody DeleteCommentRequest request){
        return commentService.deleteComment(user, request);
    }

}
