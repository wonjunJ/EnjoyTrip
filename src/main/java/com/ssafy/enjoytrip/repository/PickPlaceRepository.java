package com.ssafy.enjoytrip.repository;

import com.ssafy.enjoytrip.dto.PickPlace;
import com.ssafy.enjoytrip.dto.request.ChangePickPlaceMemoRequest;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface PickPlaceRepository {
    int addPickPlace(PickPlace pickPlace);
    int connectUserAndPick(Map<String, Object> connectMap);

    int checkValidUser(Map<String, Object> checkMap);

    int checkExistPick(int placePickId);

    int deletePickPlace(int placePickId);

    int modifyPickPlaceMemo(ChangePickPlaceMemoRequest request);

    PickPlace getOnePickPlace(int pickPlaceId);

    List<PickPlace> getUsersPickPlace(String userId);
}
