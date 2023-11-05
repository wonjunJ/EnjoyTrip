package com.ssafy.enjoytrip.repository;

import com.ssafy.enjoytrip.dto.NewsInfo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface NewsRepository {
    int saveNews(NewsInfo newsList);
}
