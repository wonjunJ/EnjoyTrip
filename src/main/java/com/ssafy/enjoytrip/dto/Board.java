package com.ssafy.enjoytrip.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Board {
    private int article_no;
    private String user_id;
    private String user_name;
    private String subject;
    private String content;
    private int hit;
    private String register_time;
    private List<FileInfo> fileInfos;
}
