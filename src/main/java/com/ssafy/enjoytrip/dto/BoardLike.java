package com.ssafy.enjoytrip.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BoardLike {
    private int article_no;
    private String user_id;
    private int is_done; //0이면 좋아요가 아직 눌러지지 않았다, 1이면 이 게시글에 대한 좋아요가 이미 눌러졌다.
}
