package com.ssafy.enjoytrip.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InvitationInfo {
    private int inviteId;
    private String fromUserId;
    private String toUserId;
    private int tripPlanId;
    private String planTitle;
}
