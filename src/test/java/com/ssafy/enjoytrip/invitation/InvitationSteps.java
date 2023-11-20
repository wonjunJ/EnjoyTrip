package com.ssafy.enjoytrip.invitation;

import com.ssafy.enjoytrip.dto.response.InvitationInfo;
import com.ssafy.enjoytrip.user.UserSteps;

/**
 * @author WhalesBob
 * @since 2023-11-20
 */
public class InvitationSteps {

    public static InvitationInfo 초대_생성(Integer planId){
        return InvitationInfo.builder()
                .toUserId(UserSteps.TARGET_USER_ID)
                .tripPlanId(planId)
                .build();

    }
}