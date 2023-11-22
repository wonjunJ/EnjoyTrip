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

}
