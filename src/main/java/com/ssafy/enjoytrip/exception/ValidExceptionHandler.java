package com.ssafy.enjoytrip.exception;

import com.ssafy.enjoytrip.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
public class ValidExceptionHandler {

    @ExceptionHandler({MethodArgumentNotValidException.class, BindException.class})
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public List<ErrorResponse> processValidationError(BindException e) {
        List<ErrorResponse> errorResponseList = e.getBindingResult().getFieldErrors().stream()
                .map(fieldError -> {
                    ErrorResponse errorResponse = ErrorResponse.builder()
                            .message(fieldError.getDefaultMessage())
                            .errorType(fieldError.getCode())
                            .fieldName(fieldError.getField())
                            .build();
                    return errorResponse;
                })
                .collect(Collectors.toList());

        return errorResponseList;
    }
}
