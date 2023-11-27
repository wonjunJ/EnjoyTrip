package com.ssafy.enjoytrip.controller;

import com.ssafy.enjoytrip.dto.TripPlan;
import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.dto.response.InvitationInfo;
import com.ssafy.enjoytrip.service.InvitationService;
import io.swagger.annotations.Api;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessageSendingOperations;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/invite")
@Api(value = "SSAFY" , tags = {"여행초대"})
public class InviteTripController {

    private final SimpMessageSendingOperations messageTemplate;
    private final InvitationService invitationService;

    private static final String INVITATION_URL = "/alarm/invite-to/";

    @GetMapping("/received")
    public List<InvitationInfo> getInvitationToMe(@AuthenticationPrincipal User user){
        return invitationService.getInvitationToUser(user);
    }

    @PostMapping("/post")
    public InvitationInfo makeInvitation(@AuthenticationPrincipal User user, @RequestBody InvitationInfo info){
        InvitationInfo result = invitationService.makeInvitation(user, info);

        messageTemplate.convertAndSend(INVITATION_URL + info.getToUserId(), invitationMessage(info));
        return result;
    }

    @PostMapping("/enroll/{tripPlanId}")
    public TripPlan enrollTripPlan(@AuthenticationPrincipal User user, @PathVariable Integer tripPlanId){
        return invitationService.enrollTripPlan(user, tripPlanId);
    }

    @PostMapping("/reject/{tripPlanId}")
    public void rejectTripPlan(@AuthenticationPrincipal User user, @PathVariable Integer tripPlanId){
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
