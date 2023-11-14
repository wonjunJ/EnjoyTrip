package com.ssafy.enjoytrip.service;

import com.ssafy.enjoytrip.dto.TripDetail;
import com.ssafy.enjoytrip.dto.TripMember;
import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.dto.TripPlan;
import com.ssafy.enjoytrip.exception.user.UserNotQualifiedException;
import com.ssafy.enjoytrip.repository.TripPlanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
                .tripOrder(1)
                .latitude(tripPlan.getRepresentLatitude())
                .longitude(tripPlan.getRepresentLongitude())
                .location(tripPlan.getRepresentLocation())
                .tripPlanId(tripPlan.getTripPlanId())
                .build();

        tripPlanRepository.registerTripDetail(firstDetail);
        return tripPlan;
    }

    public List<TripPlan> getUsersPlan(User user){
        return tripPlanRepository.getUsersPlan(user);
    }

    @Transactional
    public TripDetail registerTripDetail(User user, TripDetail tripDetail){
        boolean notValidUser = tripPlanRepository.checkValidUser(checkUserMap(user, tripDetail)) == 0;

        if(notValidUser){
            throw new UserNotQualifiedException("해당 유저가 포함된 여행이 아닙니다.");
        }

        int lastTripDetailOrder = tripPlanRepository.getLastTripDetailOrder(tripDetail);
        tripDetail.setTripOrder(lastTripDetailOrder);

        tripPlanRepository.registerTripDetail(tripDetail);
        return tripDetail;
    }

    private Map<String, Object> checkUserMap(User user, TripDetail tripDetail){
        Map<String, Object> checkMap = new HashMap<>();
        checkMap.put("userId", user.getUser_id());
        checkMap.put("tripPlanId", tripDetail.getTripPlanId());
        return checkMap;
    }
}
