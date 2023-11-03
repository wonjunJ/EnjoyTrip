package com.ssafy.enjoytrip.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class User {
    private String user_id;
    private String user_name;
    private String user_password;
    private String email_id;
    private String email_domain;
    private String join_date;
    private boolean is_admin;
}
