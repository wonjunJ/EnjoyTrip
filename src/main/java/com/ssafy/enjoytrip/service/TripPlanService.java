package com.ssafy.enjoytrip.service;

import com.ssafy.enjoytrip.dto.TripMember;
import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.dto.TripPlan;
import com.ssafy.enjoytrip.repository.TripPlanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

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
}
