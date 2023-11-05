package com.ssafy.enjoytrip.controller;

import com.ssafy.enjoytrip.dto.NewsInfo;
import com.ssafy.enjoytrip.service.NewsCrawlService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author WhalesBob
 * @since 2023-11-05
 */
@RestController
@RequiredArgsConstructor
@Api(value = "SSAFY", tags = {"TOUR_NEWS_CRAWLING"})
public class TourNewsCrawlingController {

    private final NewsCrawlService crawlService;

    @ApiOperation(value = "입력받은 키워드로 네이버 뉴스를 크롤링하여 DB 에 저장합니다.", response = List.class)
    @GetMapping("/news/crawl")
    public List<NewsInfo> getNewsInfo(@RequestParam String keyword){
        return crawlService.newsCrawling(keyword);
    }
}