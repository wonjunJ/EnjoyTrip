package com.ssafy.enjoytrip.repository;

import com.ssafy.enjoytrip.dto.PickPlace;
import org.apache.ibatis.annotations.Mapper;

import java.util.Map;

@Mapper
public interface PickPlaceRepository {
    int addPickPlace(PickPlace pickPlace);
    int connectUserAndPick(Map<String, Object> connectMap);

    int checkValidUser(Map<String, Object> checkMap);

    int checkExistPick(int placePickId);

    int deletePickPlace(int placePickId);
}
