package com.ssafy.enjoytrip.type.urlBuilder;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * @author WhalesBob
 * @since 2023-11-05
 */

@Component
@PropertySource("api.properties")
@Getter
public class NewsCrawlingUrlBuilder {

    @Value("${api.naver.news.crawling.url}")
    private String naverApiUrl;

    @Value("${api.naver.news.crawling.id}")
    private String naverApiId;

    @Value("${api.naver.news.crawling.secret}")
    private String naverApiSecretKey;

    private final StringBuilder builder;
    private Map<String, String> headerMap;

    public NewsCrawlingUrlBuilder(){
        builder = new StringBuilder();
    }

    public Map<String, String> getHeaderInfo(){
        checkHeaderMap();
        return headerMap;
    }

    public String naverCrawlUrl(String keyword){
        return naverApiUrl + "?query=" + keyword;
    }

    private void checkHeaderMap(){
        if(headerMap == null || headerMap.isEmpty()){
            headerMap = new HashMap<>();
            headerMap.put("X-Naver-Client-Id", naverApiId);
            headerMap.put("X-Naver-Client-Secret", naverApiSecretKey);
        }
    }
}