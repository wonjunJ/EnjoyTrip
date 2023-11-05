package com.ssafy.enjoytrip.dto;

import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * @author WhalesBob
 * @since 2023-11-05
 */

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(value = "NewsInfo", description = "네이버 뉴스에 대한 정보를 나타냅니다.")
public class NewsInfo {

    private int newsInfoId;
    private String title;
    private String originallink;
    private String link;
    private String description;
    private String pubDate;
}