package com.ssafy.enjoytrip.controller;

import com.ssafy.enjoytrip.dto.TripDetail;
import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.dto.TripPlan;
import com.ssafy.enjoytrip.dto.request.ChangeDetailOrderRequest;
import com.ssafy.enjoytrip.dto.response.TripPlanTotalInfo;
import com.ssafy.enjoytrip.service.TripPlanService;
import io.swagger.annotations.Api;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/plan")
@RequiredArgsConstructor
@Api(value = "SSAFY" , tags = {"여행계획"})
public class TripPlanController {

    private final TripPlanService tripPlanService;

    @PostMapping("")
    public TripPlan makePlan(@AuthenticationPrincipal User user, @Valid @RequestBody TripPlan registerRequest){
        return tripPlanService.registerPlan(user, registerRequest);
    }

    @GetMapping("")
    public List<TripPlan> getUsersPlan(@AuthenticationPrincipal User user){
        return tripPlanService.getUsersPlan(user);
    }

    @GetMapping("/info/{planId}")
    public TripPlanTotalInfo getPlanInfo(@AuthenticationPrincipal User user, @PathVariable Integer planId){
        return tripPlanService.getTripPlanInfo(user, planId);
    }

    @DeleteMapping("")
    public TripPlan deletePlan(@AuthenticationPrincipal User user, @RequestBody TripPlan tripPlan){
        return tripPlanService.deleteTripPlan(user, tripPlan);
    }

    @PostMapping("/detail")
    public TripDetail makeTripDetail(@AuthenticationPrincipal User user, @RequestBody TripDetail tripDetail){
        return tripPlanService.registerTripDetail(user, tripDetail);
    }

    @PatchMapping("/switch")
    public List<TripDetail> changeDetailOrder(@AuthenticationPrincipal User user, @RequestBody ChangeDetailOrderRequest request){
        return tripPlanService.changeDetailOrder(user, request);
    }

    @DeleteMapping("/detail")
    public List<TripDetail> deleteUserPlan(@AuthenticationPrincipal User user, @RequestBody TripDetail detail){
        return tripPlanService.deleteDetail(user, detail);
    }
}
