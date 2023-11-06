package com.ssafy.enjoytrip.handler;

import com.ssafy.enjoytrip.dto.ErrorResponse;

import java.util.Arrays;
import java.util.List;

public class ExceptionHandlerTool {
    public static List<ErrorResponse> makeErrorResponse(Exception e, String fieldName){
        return Arrays.asList(ErrorResponse.builder()
                .message(e.getMessage())
                .errorType(e.getClass().getSimpleName())
                .fieldName(fieldName)
                .build());
    }
}
