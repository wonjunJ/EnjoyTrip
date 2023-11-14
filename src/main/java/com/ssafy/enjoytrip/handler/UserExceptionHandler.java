package com.ssafy.enjoytrip.handler;

import com.ssafy.enjoytrip.dto.ErrorResponse;
import com.ssafy.enjoytrip.exception.user.*;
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

    @ExceptionHandler(UserNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public List<ErrorResponse> userNotFoundExceptionHandler(UserNotFoundException e){
        return makeErrorResponse(e, "userid");
    }

    @ExceptionHandler(InvalidPasswordException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public List<ErrorResponse> invalidPasswordExceptionHandler(InvalidPasswordException e){
        return makeErrorResponse(e, "password");
    }

    @ExceptionHandler(UserIdNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public List<ErrorResponse> userIdNotFoundExceptionHandler(UserIdNotFoundException e){
        return makeErrorResponse(e, "userid");
    }

    @ExceptionHandler(UserNotQualifiedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public List<ErrorResponse> userNotQualifiedExceptionHandler(UserNotQualifiedException e){
        return makeErrorResponse(e, "userId");
    }
}
