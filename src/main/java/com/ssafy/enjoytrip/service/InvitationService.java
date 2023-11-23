package com.ssafy.enjoytrip.service;

import com.ssafy.enjoytrip.dto.TripMember;
import com.ssafy.enjoytrip.dto.TripPlan;
import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.dto.response.InvitationInfo;
import com.ssafy.enjoytrip.exception.tripInfo.TripPlanNotFoundException;
import com.ssafy.enjoytrip.exception.user.UserNotQualifiedException;
import com.ssafy.enjoytrip.repository.InviteRepository;
import com.ssafy.enjoytrip.repository.TripPlanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class InvitationService {

    private final InviteRepository inviteRepository;
    private final TripPlanRepository tripPlanRepository;

    public List<InvitationInfo> getInvitationToUser(User user){
        return inviteRepository.getInvitationToMe(user);
    }

    public List<InvitationInfo> getInvitationFromUser(User user){
        return inviteRepository.getInvitationFromMe(user);
    }

    public InvitationInfo makeInvitation(User user, InvitationInfo info){
        checkTripExists(info.getTripPlanId());
        checkValidUser(user, info.getTripPlanId());

        TripPlan tripPlan = tripPlanRepository.findTripPlanById(info.getTripPlanId());
        info.setPlanTitle(tripPlan.getPlanTitle());

        info.setFromUserId(user.getUser_id());
        inviteRepository.makeInvitation(info);
        return info;
    }

    private Map<String, Object> checkUserMap(User user, Integer tripPlanId){
        Map<String, Object> checkMap = new HashMap<>();
        checkMap.put("userId", user.getUser_id());
        checkMap.put("tripPlanId", tripPlanId);
        return checkMap;
    }

    @Transactional
    public TripPlan enrollTripPlan(User user, Integer tripPlanId) {
        checkTripExists(tripPlanId);
        checkInvitationExist(user, tripPlanId);

        TripMember newMember = TripMember.builder()
                                .tripPlanId(tripPlanId)
                                .userId(user.getUser_id())
                                .build();

        inviteRepository.deleteInvitation(invitationMap(user, tripPlanId));
        tripPlanRepository.connectTourMember(newMember);
        return tripPlanRepository.findTripPlanById(tripPlanId);
    }

    @Transactional
    public void rejectTripPlan(User user, Integer tripPlanId){
        checkTripExists(tripPlanId);
        checkInvitationExist(user, tripPlanId);

        inviteRepository.deleteInvitation(invitationMap(user, tripPlanId));
    }

    private void checkTripExists(Integer tripPlanId){
        boolean notExistPlan = tripPlanRepository.checkPlanExist(tripPlanId) == 0;
        if(notExistPlan){
            throw new TripPlanNotFoundException("해당 플랜이 존재하지 않습니다.");
        }
    }
    private void checkInvitationExist(User user, Integer tripPlanId){
        boolean invitationExist = inviteRepository.checkInvitation(invitationMap(user, tripPlanId)) > 0;
        if(!invitationExist){
            throw new UserNotQualifiedException("해당 여행 계획에 초대받지 않은 유저입니다.");
        }
    }
    private void checkValidUser(User user, Integer tripPlanId){
        boolean notValidUser = tripPlanRepository.checkValidUser(checkUserMap(user, tripPlanId)) == 0;

        if(notValidUser){
            throw new UserNotQualifiedException("해당 유저가 포함된 여행이 아닙니다.");
        }
    }

    private Map<String, Object> invitationMap(User user, Integer tripPlanId){
        Map<String, Object> checkMap = new HashMap<>();
        checkMap.put("userId", user.getUser_id());
        checkMap.put("tripPlanId", tripPlanId);
        return checkMap;
    }
}
