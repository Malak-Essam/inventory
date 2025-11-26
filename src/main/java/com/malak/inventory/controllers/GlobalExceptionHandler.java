package com.malak.inventory.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import com.malak.inventory.dtos.ApiError;
import com.malak.inventory.exception.ResourceNotFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {
	// Handle your custom exceptions
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiError> handleNotFound(
            ResourceNotFoundException ex, WebRequest req) {

        ApiError err = new ApiError(
            HttpStatus.NOT_FOUND.value(),
            "Resource Not Found",
            ex.getMessage(),
            req.getDescription(false)
        );

        return new ResponseEntity<>(err, HttpStatus.NOT_FOUND);
    }
}
