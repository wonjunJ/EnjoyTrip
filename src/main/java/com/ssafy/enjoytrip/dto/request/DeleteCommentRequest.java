package com.ssafy.enjoytrip.dto.request;

import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DeleteCommentRequest {
    private int commentId;
    private int articleNo;
}
