package com.guru.jobportal.Exceptions.CustomExceptions;

import com.guru.jobportal.Model.ErrorResponseModel.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserAlreadyExistException.class)
    public ResponseEntity<ErrorResponse> handleUserAlreadyExistException(UserAlreadyExistException userAlreadyExistException, WebRequest webRequest) {
        ErrorResponse error= ErrorResponse.builder()
                .errMessage(userAlreadyExistException.getMessage())
                .errorCode("User  Already Exist:: HTTP Status")
                .timestamp(LocalDateTime.now())
                .errorDetails(webRequest.getDescription(false))
                .build();
        return new ResponseEntity<>(error, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(NoUserFoundException.class)
    public ResponseEntity<ErrorResponse> handleNoUserFoundException(NoUserFoundException noUserFoundException, WebRequest webRequest) {
        ErrorResponse error= ErrorResponse.builder()
                .errMessage(noUserFoundException.getMessage())
                .errorCode("No user Found")
                .timestamp(LocalDateTime.now())
                .errorDetails(webRequest.getDescription(false))
                .build();
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }
}
