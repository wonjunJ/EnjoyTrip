package com.ssafy.enjoytrip.dto.response;

import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserInfoResponse {
    private String userId;
    private String userName;
    private String emailId;
    private String emailDomain;
    private boolean isAdmin;
    private String joinDate;

}
