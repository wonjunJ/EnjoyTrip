package com.ssafy.enjoytrip.dto;

import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Comment {
    private int commentId;

    private String content;

    private String userId;

    private String articleNo;

    @Builder.Default
    private int commentLike = 0;
}
