package com.ssafy.enjoytrip.exception.user;

public class UserIdNotFoundException extends RuntimeException{
    public UserIdNotFoundException(String msg){
        super(msg);
    }
}
