package com.ssafy.enjoytrip.controller;

import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.dto.response.InvitationInfo;
import com.ssafy.enjoytrip.service.InvitationService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessageSendingOperations;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class InviteAlarmController {

    private final SimpMessageSendingOperations messagingTemplate;
    private final InvitationService invitationService;


    @GetMapping("/messages/received")
    public List<InvitationInfo> getInvitationToMe(@AuthenticationPrincipal User user){
        return invitationService.getInvitationToUser(user);
    }

    @MessageMapping("/alarm/invite-to/{userId}")
    public void inviteTrip(@DestinationVariable("userId") String userId){

    }
}
