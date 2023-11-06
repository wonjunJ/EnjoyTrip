package com.ssafy.enjoytrip.dto;

import lombok.Builder;

@Builder
public class ErrorResponse {

    private String message;
    private String errorType;
    private String fieldName;


}
