package com.ssafy.enjoytrip.controller;

import com.ssafy.enjoytrip.dto.TripDetail;
import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.dto.TripPlan;
import com.ssafy.enjoytrip.dto.request.ChangeDetailOrderRequest;
import com.ssafy.enjoytrip.dto.response.TripPlanTotalInfo;
import com.ssafy.enjoytrip.service.TripPlanService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import springfox.documentation.annotations.ApiIgnore;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/plan")
@RequiredArgsConstructor
@Api(value = "SSAFY" , tags = {"여행계획"})
public class TripPlanController {

    private final TripPlanService tripPlanService;

    @ApiOperation(value = "새로운 여행계획을 생성합니다.", response = TripPlan.class)
    @PostMapping("")
    public TripPlan makePlan(@ApiIgnore @AuthenticationPrincipal User user, @Valid @RequestBody TripPlan registerRequest){
        return tripPlanService.registerPlan(user, registerRequest);
    }

    @ApiOperation(value = "해당 유저의 여행계획을 가져옵니다.", response = List.class)
    @GetMapping("")
    public List<TripPlan> getUsersPlan(@ApiIgnore @AuthenticationPrincipal User user){
        return tripPlanService.getUsersPlan(user);
    }

    @ApiOperation(value = "지정된 여행계획의 상세정보를 가져옵니다.", response = TripPlanTotalInfo.class)
    @GetMapping("/info/{planId}")
    public TripPlanTotalInfo getPlanInfo(@ApiIgnore @AuthenticationPrincipal User user, @PathVariable Integer planId){
        return tripPlanService.getTripPlanInfo(user, planId);
    }

    @ApiOperation(value = "해당 여행 계획을 삭제합니다.", response = TripPlan.class)
    @DeleteMapping("")
    public TripPlan deletePlan(@ApiIgnore @AuthenticationPrincipal User user, @RequestBody TripPlan tripPlan){
        return tripPlanService.deleteTripPlan(user, tripPlan);
    }

    @ApiOperation(value = "여행 상세정보를 생성합니다.", response = TripDetail.class)
    @PostMapping("/detail")
    public TripDetail makeTripDetail(@ApiIgnore @AuthenticationPrincipal User user, @RequestBody TripDetail tripDetail){
        return tripPlanService.registerTripDetail(user, tripDetail);
    }

    @ApiOperation(value = "여행 상세정보의 순서를 바꿉니다.", response = List.class)
    @PatchMapping("/switch")
    public List<TripDetail> changeDetailOrder(@ApiIgnore @AuthenticationPrincipal User user, @RequestBody ChangeDetailOrderRequest request){
        return tripPlanService.changeDetailOrder(user, request);
    }

    @ApiOperation(value = "여행 상세정보를 삭제합니다.", response = List.class)
    @DeleteMapping("/detail")
    public List<TripDetail> deleteUserPlan(@ApiIgnore @AuthenticationPrincipal User user, @RequestBody TripDetail detail){
        return tripPlanService.deleteDetail(user, detail);
    }
}
