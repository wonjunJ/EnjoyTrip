package com.ssafy.enjoytrip.repository;

import com.ssafy.enjoytrip.dto.Comment;
import com.ssafy.enjoytrip.dto.response.CommentResponse;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface CommentRepository {
    List<CommentResponse> getCommentOfArticle(int articleNumber);

    Comment getOneComment(int commentId);

    int registerComment(Comment comment);

    int updateComment(Comment comment);

    int deleteComment(Comment comment);

    int checkValidUser(Map<String, Object> checkMap);

    int existComment(int commentId);
}
