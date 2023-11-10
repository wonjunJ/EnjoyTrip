package com.ssafy.enjoytrip.repository;

import com.ssafy.enjoytrip.dto.HotPlace;
import com.ssafy.enjoytrip.dto.request.HotPlaceRegisterRequest;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface HotPlaceRepository {
    int registerHotPlace(HotPlace request);
}
