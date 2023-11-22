package com.ssafy.enjoytrip.user;

import com.ssafy.enjoytrip.dto.User;
import com.ssafy.enjoytrip.dto.request.UserLoginRequest;

public class UserSteps {

    public static final String USER_ID = "ssafy";
    public static final String TARGET_USER_ID = "ssafytest";
    private static final String USER_NAME = "싸피생";

    private static final String TARGET_USER_NAME = "상대방";
    private static final String USER_PASSWORD = "ssafy";
    private static final String EMAIL_ID = "ssafy";

    private static final String TARGET_EMAIL_ID = "ssafytest";
    private static final String EMAIL_DOMAIN = "ssafy.com";

    public static final String HEADER_AUTH = "Authorization";

    public static final String INVALID_TOKEN = "asdfsdfsdkjflsdjfklsdf";

    public static User 회원가입_정보(){
        return User.builder()
                .user_id(USER_ID)
                .user_name(USER_NAME)
                .user_password(USER_PASSWORD)
                .email_id(EMAIL_ID)
                .email_domain(EMAIL_DOMAIN)
                .build();
    }

    public static User 회원가입_상대방_정보(){
        return User.builder()
                .user_id(TARGET_USER_ID)
                .user_name(TARGET_USER_NAME)
                .user_password(USER_PASSWORD)
                .email_id(TARGET_EMAIL_ID)
                .email_domain(EMAIL_DOMAIN)
                .build();
    }

    public static UserLoginRequest 로그인_요청정보_생성(){
        return UserLoginRequest.builder()
                .userId(USER_ID)
                .userPassword(USER_PASSWORD)
                .saveId("OK")
                .build();
    }

    public static UserLoginRequest 로그인_상대방_요청생성(){
        return UserLoginRequest.builder()
                .userId(TARGET_USER_ID)
                .userPassword(USER_PASSWORD)
                .saveId("OK")
                .build();
    }
}
