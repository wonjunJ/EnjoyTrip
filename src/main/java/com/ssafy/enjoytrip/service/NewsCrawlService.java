package com.ssafy.enjoytrip.service;

import com.ssafy.enjoytrip.dto.NewsInfo;
import com.ssafy.enjoytrip.repository.NewsRepository;
import com.ssafy.enjoytrip.type.urlBuilder.NewsCrawlingUrlBuilder;
import com.ssafy.enjoytrip.utils.ApiInfoGetter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

/**
 * @author WhalesBob
 * @since 2023-11-05
 */
@Service
@RequiredArgsConstructor
public class NewsCrawlService {

    private final NewsCrawlingUrlBuilder urlBuilder;
    private final ApiInfoGetter apiInfoGetter;
    private final NewsRepository newsRepository;

    @Transactional
    public List<NewsInfo> newsCrawling(String keyword){
        String apiUrl = urlBuilder.naverCrawlUrl(keyword);
        Map<String, String> headerInfo = urlBuilder.getHeaderInfo();

        List<NewsInfo> newsInfoList = apiInfoGetter.getDtoListFromJSON(apiUrl, headerInfo, new NewsInfo(), null, "items");

        for(NewsInfo news : newsInfoList){
            newsRepository.saveNews(news);
        }

        return newsInfoList;
    }
}