package com.ssafy.enjoytrip.handler;

import com.ssafy.enjoytrip.dto.ErrorResponse;
import com.ssafy.enjoytrip.exception.pickPlace.PickPlaceNotFoundException;
import com.ssafy.enjoytrip.exception.tripInfo.TripPlanNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

import static com.ssafy.enjoytrip.handler.ExceptionHandlerTool.makeErrorResponse;

@RestControllerAdvice
public class PickPlaceExceptionHandler {

    @ExceptionHandler(PickPlaceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public List<ErrorResponse> pickPlaceNotFoundExceptionHandler(PickPlaceNotFoundException e){
        return makeErrorResponse(e, "pickPlaceId");
    }

}
