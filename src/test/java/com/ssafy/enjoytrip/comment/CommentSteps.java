package com.ssafy.enjoytrip.comment;

import com.ssafy.enjoytrip.dto.Comment;
import com.ssafy.enjoytrip.dto.request.DeleteCommentRequest;

public class CommentSteps {

    static final String content = "테스트 댓글";

    static final String modifiedContent = "바꾸는 테스트 댓글";

    public static Comment 댓글_작성_정보_생성(int boardId){
        return Comment.builder()
                .content(content)
                .articleNo(boardId)
                .build();
    }

    public static Comment 댓글_수정_정보_생성(int commentId, int boardId){
        return Comment.builder()
                .commentId(commentId)
                .articleNo(boardId)
                .content(modifiedContent)
                .build();
    }

    public static DeleteCommentRequest 댓글_삭제_정보_생성(int commentId, int boardId){
        return DeleteCommentRequest.builder()
                .commentId(commentId)
                .articleNo(boardId)
                .build();
    }
}
