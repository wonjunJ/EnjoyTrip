package com.ssafy.enjoytrip.exception.user;

public class UserNotQualifiedException extends RuntimeException{
    public UserNotQualifiedException(String msg){
        super(msg);
    }
}
