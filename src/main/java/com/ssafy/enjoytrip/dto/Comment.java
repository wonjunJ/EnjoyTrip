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

    private Integer articleNo;

    @Builder.Default
    private int commentLike = 0;
}
