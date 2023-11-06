package com.ssafy.enjoytrip.handler;

import com.ssafy.enjoytrip.dto.ErrorResponse;
import com.ssafy.enjoytrip.exception.user.DuplicateUserIdException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

import static com.ssafy.enjoytrip.handler.ExceptionHandlerTool.makeErrorResponse;

@RestControllerAdvice
public class UserExceptionHandler {

    @ExceptionHandler(DuplicateUserIdException.class)
    @ResponseStatus(HttpStatus.IM_USED)
    public List<ErrorResponse> duplicateUserIdExceptionHandler(DuplicateUserIdException e){
        return makeErrorResponse(e, "userid");
    }
}
