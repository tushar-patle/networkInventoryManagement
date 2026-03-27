package com.tushar.networkInventoryManagement.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptionHandler {
    // This class can be used to handle exceptions globally across the application
    // For example, you can add methods annotated with @ExceptionHandler to handle specific exceptions
    @ExceptionHandler(UserAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    @ResponseBody
    public ApiExceptionResponse handleUserAlreadyExistsException(UserAlreadyExistsException ex) {
        ApiExceptionResponse response = new ApiExceptionResponse();
        response.setTimestamp(LocalDateTime.now());
        response.setStatus(409); // HTTP status code for Conflict
        response.setMessage(ex.getMessage());
        response.setError("User Already Exists");
        return response;
    }

    @ExceptionHandler(UserNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ResponseBody
    public ApiExceptionResponse handleUserNotFoundException(UserNotFoundException ex) {
        ApiExceptionResponse response = new ApiExceptionResponse();
        response.setTimestamp(LocalDateTime.now());
        response.setStatus(409); // HTTP status code for Conflict
        response.setMessage(ex.getMessage());
        response.setError("User Already Exists");
        return response;
    }
}
