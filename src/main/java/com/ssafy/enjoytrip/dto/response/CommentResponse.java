package com.ssafy.enjoytrip.dto.response;

import lombok.*;

import java.util.Objects;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CommentResponse {
    private int commentId;
    private int articleNo;
    private String username;
    private String content;
    private String registerTime;
    private int commentLike;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CommentResponse that = (CommentResponse) o;
        return commentId == that.commentId && articleNo == that.articleNo && commentLike == that.commentLike && Objects.equals(username, that.username) && Objects.equals(content, that.content) && Objects.equals(registerTime, that.registerTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(commentId, articleNo, username, content, registerTime, commentLike);
    }
}
