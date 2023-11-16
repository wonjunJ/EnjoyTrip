package com.ssafy.enjoytrip.repository;

import com.ssafy.enjoytrip.dto.TripDetail;
import com.ssafy.enjoytrip.dto.TripMember;
import com.ssafy.enjoytrip.dto.TripPlan;
import com.ssafy.enjoytrip.dto.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Mapper
public interface TripPlanRepository {
    int registerTourPlan(TripPlan request);
    int connectTourMember(TripMember tripInfo);

    List<TripPlan> getUsersPlan(User user);

    int deleteTripPlan(int tripPlanId);

    int checkValidUser(Map<String, Object> checkMap);

    int getLastTripDetailOrder(TripDetail detail);

    int registerTripDetail(TripDetail detail);

    List<TripDetail> getTripDetail(int tripPlanId);

    int switchTwoDetailOrder(Map<String, Integer> twoDetailIdMap);
    List<TripDetail> getTripDetailList(Map<String, Integer> twoDetailIdMap);

    int deleteTripDetail(int tripDetailId);

    int initReorderTripDetail();
    int reorderTripDetail(int tripPlanId);
}
