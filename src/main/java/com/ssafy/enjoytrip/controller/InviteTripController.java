package com.ssafy.enjoytrip.controller;

import com.ssafy.enjoytrip.dto.TripPlan;
import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.dto.response.InvitationInfo;
import com.ssafy.enjoytrip.service.InvitationService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessageSendingOperations;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import springfox.documentation.annotations.ApiIgnore;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/invite")
@Api(value = "SSAFY" , tags = {"여행초대"})
public class InviteTripController {

    private final SimpMessageSendingOperations messageTemplate;
    private final InvitationService invitationService;

    private static final String INVITATION_URL = "/alarm/invite-to/";

    @ApiOperation(value = "자신에게 온 여행 초대 리스트를 확인합니다.", response = List.class)
    @GetMapping("/received")
    public List<InvitationInfo> getInvitationToMe(@ApiIgnore @AuthenticationPrincipal User user){
        return invitationService.getInvitationToUser(user);
    }

    @ApiOperation(value = "해당 유저를 여행에 초대합니다.", response = InvitationInfo.class)
    @PostMapping("/post")
    public InvitationInfo makeInvitation(@ApiIgnore @AuthenticationPrincipal User user, @RequestBody InvitationInfo info){
        InvitationInfo result = invitationService.makeInvitation(user, info);

        messageTemplate.convertAndSend(INVITATION_URL + info.getToUserId(), invitationMessage(info));
        return result;
    }

    @ApiOperation(value = "여행 초대를 수락합니다.", response = TripPlan.class)
    @PostMapping("/enroll/{tripPlanId}")
    public TripPlan enrollTripPlan(@ApiIgnore @AuthenticationPrincipal User user, @PathVariable Integer tripPlanId){
        return invitationService.enrollTripPlan(user, tripPlanId);
    }

    @ApiOperation(value = "여행 초대를 거절합니다.")
    @PostMapping("/reject/{tripPlanId}")
    public void rejectTripPlan(@ApiIgnore @AuthenticationPrincipal User user, @PathVariable Integer tripPlanId){
        invitationService.rejectTripPlan(user, tripPlanId);
    }

    private String invitationMessage(InvitationInfo info){
        return String.format("%s 님이 %s 을 '%s' 여행에 초대하셨습니다.",
                info.getFromUserId(), info.getToUserId(), info.getPlanTitle());
    }

    //    @MessageMapping("/alarm/invite-to/{userId}")
//    public void inviteTrip(@DestinationVariable("userId") String userId){
//
//    }

}
