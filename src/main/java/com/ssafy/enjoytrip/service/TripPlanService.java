package com.ssafy.enjoytrip.service;

import com.ssafy.enjoytrip.dto.*;
import com.ssafy.enjoytrip.dto.request.ChangeDetailOrderRequest;
import com.ssafy.enjoytrip.dto.response.TripPlanTotalInfo;
import com.ssafy.enjoytrip.exception.tripInfo.TripPlanNotFoundException;
import com.ssafy.enjoytrip.exception.user.UserNotQualifiedException;
import com.ssafy.enjoytrip.repository.TripPlanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class TripPlanService {

    private final TripPlanRepository tripPlanRepository;

    @Transactional
    public TripPlan registerPlan(User user, TripPlan tripPlan) {
        tripPlanRepository.registerTourPlan(tripPlan);

        TripMember memberConnectInfo = TripMember.builder()
                .tripPlanId(tripPlan.getTripPlanId())
                .userId(user.getUser_id())
                .build();

        tripPlanRepository.connectTourMember(memberConnectInfo);

        TripDetail firstDetail = TripDetail.builder()
                .tripOrder(0)
                .latitude(tripPlan.getRepresentLatitude())
                .longitude(tripPlan.getRepresentLongitude())
                .location(tripPlan.getRepresentLocation())
                .tripPlanId(tripPlan.getTripPlanId())
                .build();

        tripPlanRepository.registerTripDetail(firstDetail);
        return tripPlan;
    }

    public TripPlanTotalInfo getTripPlanInfo(User user, Integer planId){
        checkTripExists(planId);
        checkValidUser(user, planId);
        List<TripPlanInfo> tripInfoList = tripPlanRepository.getTripInfoList(planId);
        return makePlanTotalInfo(tripInfoList);
    }

    public List<TripPlan> getUsersPlan(User user){
        return tripPlanRepository.getUsersPlan(user);
    }

    public TripPlan deleteTripPlan(User user, TripPlan tripPlan){
        checkTripExists(tripPlan.getTripPlanId());
        checkValidUser(user, tripPlan.getTripPlanId());

        tripPlanRepository.deleteTripPlan(tripPlan.getTripPlanId());
        tripPlan.setTripPlanId(0);
        return tripPlan;
    }

    @Transactional
    public TripDetail registerTripDetail(User user, TripDetail tripDetail){
        checkValidUser(user, tripDetail.getTripPlanId());

        int lastTripDetailOrder = tripPlanRepository.getLastTripDetailOrder(tripDetail);
        tripDetail.setTripOrder(lastTripDetailOrder);

        tripPlanRepository.registerTripDetail(tripDetail);
        return tripDetail;
    }

    public List<TripDetail> changeDetailOrder(User user, ChangeDetailOrderRequest request){
        checkValidUser(user, request.getTripPlanId());

        Map<String, Integer> changeMap = changeOrderMap(request.getTripDetailIdA(), request.getTripDetailIdB());
        tripPlanRepository.switchTwoDetailOrder(changeMap);
        return tripPlanRepository.getChangedTripDetailList(changeMap);
    }

    @Transactional
    public List<TripDetail> deleteDetail(User user, TripDetail tripDetail){
        checkValidUser(user, tripDetail.getTripPlanId());

        tripPlanRepository.deleteTripDetail(tripDetail.getTripDetailId());
        return reorderTripDetail(tripDetail.getTripPlanId());
    }

    private List<TripDetail> reorderTripDetail(Integer tripPlanId){
        tripPlanRepository.initReorderTripDetail();
        tripPlanRepository.reorderTripDetail(tripPlanId);
        return tripPlanRepository.getTripDetail(tripPlanId);
    }

    private Map<String, Integer> changeOrderMap(Integer firstDetailId, Integer secondDetailId){
        Map<String, Integer> changeMap = new HashMap<>();
        changeMap.put("firstDetailId", firstDetailId);
        changeMap.put("secondDetailId", secondDetailId);
        return changeMap;
    }

    private Map<String, Object> checkUserMap(User user, Integer tripPlanId){
        Map<String, Object> checkMap = new HashMap<>();
        checkMap.put("userId", user.getUser_id());
        checkMap.put("tripPlanId", tripPlanId);
        return checkMap;
    }

    private void checkTripExists(Integer tripPlanId){
        boolean notExistPlan = tripPlanRepository.checkPlanExist(tripPlanId) == 0;
        if(notExistPlan){
            throw new TripPlanNotFoundException("해당 플랜이 존재하지 않습니다.");
        }
    }

    private void checkValidUser(User user, Integer tripPlanId){
        boolean notValidUser = tripPlanRepository.checkValidUser(checkUserMap(user, tripPlanId)) == 0;

        if(notValidUser){
            throw new UserNotQualifiedException("해당 유저가 포함된 여행이 아닙니다.");
        }
    }

    private TripPlanTotalInfo makePlanTotalInfo(List<TripPlanInfo> infoList){
        List<TripDetail> detailList = new ArrayList<>();
        for(TripPlanInfo info : infoList){
            TripDetail detail = TripDetail.builder()
                    .tripDetailId(info.getTripDetailId())
                    .tripOrder(info.getTripOrder())
                    .latitude(info.getLatitude())
                    .longitude(info.getLongitude())
                    .location(info.getLocation())
                    .tripPlanId(info.getTripPlanId())
                    .build();

            detailList.add(detail);
        }
        TripPlanInfo firstInfo = infoList.get(0);

        return TripPlanTotalInfo.builder()
                .tripPlanId(firstInfo.getTripPlanId())
                .planTitle(firstInfo.getPlanTitle())
                .content(firstInfo.getContent())
                .tripDetailList(detailList)
                .build();

    }
}
