package com.ssafy.enjoytrip.dto;

import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "User", description = "유저에 대한 정보를 나타냅니다.")
public class User {
    private String user_id;
    private String user_name;
    private String user_password;
    private String email_id;
    private String email_domain;
    private String join_date;
    private int is_admin;
}
