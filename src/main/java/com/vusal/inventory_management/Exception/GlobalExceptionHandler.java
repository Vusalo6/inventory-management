package com.vusal.inventory_management.Exception;

import org.aspectj.weaver.ast.Not;
import records.ExceptionData;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    private ResponseEntity<ExceptionData> resourceNotFound(ResourceNotFoundException m) {
        ExceptionData exceptionData = new ExceptionData(404,m.getMessage(), LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exceptionData);

    }

}
