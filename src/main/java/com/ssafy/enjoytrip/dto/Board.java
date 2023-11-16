package com.ssafy.enjoytrip.dto;

import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "Board", description = "게시판에 대한 정보를 나타냅니다.")
public class Board {
    private int article_no;
    private String user_id;
    private String user_name;
    private String subject;
    private String content;
    private int hit;
    private String register_time;
    private List<FileInfo> fileInfos;
    private int is_notice; //0이면 자유게시판글, 1이면 공지사항글
    private int likes; //이 글의 좋아요 수
    private int isLike; //한 사용자에 대하여 이 글이 좋아요가 눌러졌나
}
