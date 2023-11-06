package com.ssafy.enjoytrip.exception.user;

public class DuplicateUserIdException extends RuntimeException{
    public DuplicateUserIdException(String msg){
        super(msg);
    }
}
