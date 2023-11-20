package com.ssafy.enjoytrip.repository;

import com.ssafy.enjoytrip.dto.*;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface TripPlanRepository {
    int registerTourPlan(TripPlan request);
    int connectTourMember(TripMember tripInfo);

    int checkPlanExist(Integer tripPlanId);
    List<TripPlanInfo> getTripInfoList(Integer tripPlanId);

    List<TripPlan> getUsersPlan(User user);

    TripPlan findTripPlanById(int tripPlanId);

    int deleteTripPlan(Integer tripPlanId);

    int checkValidUser(Map<String, Object> checkMap);

    int getLastTripDetailOrder(TripDetail detail);

    int registerTripDetail(TripDetail detail);

    List<TripDetail> getTripDetail(Integer tripPlanId);

    int switchTwoDetailOrder(Map<String, Integer> twoDetailIdMap);
    List<TripDetail> getChangedTripDetailList(Map<String, Integer> twoDetailIdMap);

    List<TripDetail> getTripDetailList(Integer tripPlanId);

    int deleteTripDetail(Integer tripDetailId);

    int initReorderTripDetail();
    int reorderTripDetail(Integer tripPlanId);
}
