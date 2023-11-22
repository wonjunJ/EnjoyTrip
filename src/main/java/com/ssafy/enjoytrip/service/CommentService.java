package com.ssafy.enjoytrip.service;

import com.ssafy.enjoytrip.dto.Comment;
import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.dto.request.DeleteCommentRequest;
import com.ssafy.enjoytrip.dto.response.CommentResponse;
import com.ssafy.enjoytrip.exception.comment.CommentNotFoundException;
import com.ssafy.enjoytrip.exception.user.UserNotQualifiedException;
import com.ssafy.enjoytrip.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;

    public List<CommentResponse> getComment(Integer articleNumber){
        return commentRepository.getCommentOfArticle(articleNumber);
    }

    public Comment registComment(User user, Comment comment) {
        comment.setUserId(user.getUser_id());
        commentRepository.registerComment(comment);

        return comment;
    }

    public Comment updateComment(User user, Comment comment) {
        checkExistComment(comment.getCommentId());
        checkValidUser(user, comment.getCommentId());

        commentRepository.updateComment(comment);
        return commentRepository.getOneComment(comment.getCommentId());
    }

    public Comment deleteComment(User user, DeleteCommentRequest request) {
        checkExistComment(request.getCommentId());
        checkValidUser(user, request.getCommentId());

        Comment targetComment = commentRepository.getOneComment(request.getCommentId());
        commentRepository.deleteComment(targetComment);
        targetComment.setCommentId(0);
        return targetComment;
    }

    public void checkValidUser(User user, Integer commentId){
        boolean notValid = commentRepository.checkValidUser(infoMap(user, commentId)) == 0;

        if(notValid){
            throw new UserNotQualifiedException("해당 댓글을 작성한 사람이 아닙니다.");
        }
    }

    public void checkExistComment(Integer commentId){
        boolean notExist = commentRepository.existComment(commentId) == 0;

        if(notExist){
            throw new CommentNotFoundException("해당 댓글은 존재하지 않습니다.");
        }
    }

    public Map<String, Object> infoMap(User user, Integer commentId){
        Map<String, Object> infoMap = new HashMap<>();
        infoMap.put("userId", user.getUser_id());
        infoMap.put("commentId", commentId);
        return infoMap;
    }


}
