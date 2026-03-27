package com.tushar.networkInventoryManagement.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApiExceptionResponse {
    private LocalDateTime timestamp;
    private int status;
    private String message;
    private String error;
    private String path;
}
