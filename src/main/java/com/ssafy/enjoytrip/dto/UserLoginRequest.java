package com.ssafy.enjoytrip.dto;

import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserLoginRequest {
    private String userId;
    private String userPassword;
    private String saveId;
}
