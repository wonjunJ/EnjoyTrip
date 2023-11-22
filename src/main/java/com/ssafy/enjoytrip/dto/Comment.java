package com.ssafy.enjoytrip.dto;

import lombok.*;

import java.util.Objects;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Comment {
    private int commentId;

    private String content;

    private String userId;

    private Integer articleNo;

    private String registerTime;

    @Builder.Default
    private int commentLike = 0;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Comment comment = (Comment) o;
        return commentId == comment.commentId && commentLike == comment.commentLike && Objects.equals(content, comment.content) && Objects.equals(userId, comment.userId) && Objects.equals(articleNo, comment.articleNo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(commentId, content, userId, articleNo, commentLike);
    }
}
