package com.ssafy.enjoytrip.service;

import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.dto.response.InvitationInfo;
import com.ssafy.enjoytrip.repository.InviteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InvitationService {

    private final InviteRepository inviteRepository;

    public List<InvitationInfo> getInvitationToUser(User user){
        return inviteRepository.getInvitationToMe(user);
    }

    public List<InvitationInfo> getInvitationFromUser(User user){
        return inviteRepository.getInvitationFromMe(user);
    }

}
