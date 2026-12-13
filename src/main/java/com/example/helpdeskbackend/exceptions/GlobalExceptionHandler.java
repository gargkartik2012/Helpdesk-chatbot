package com.example.helpdeskbackend.exceptions;

import com.example.helpdeskbackend.entity.ApiResponse;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Resource not found
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleNotFound(
            ResourceNotFoundException ex) {

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.error(
                        404,
                        ex.getMessage()
                ));
    }

    // Invalid request parameters or enum values
    @ExceptionHandler({
            IllegalArgumentException.class,
            MethodArgumentTypeMismatchException.class
    })
    public ResponseEntity<ApiResponse<Void>> handleBadRequest(
            Exception ex) {

        return ResponseEntity
                .badRequest()
                .body(ApiResponse.error(
                        400,
                        "Invalid request: " + ex.getMessage()
                ));
    }

    // Unexpected errors
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleGeneralException(
            Exception ex) {

        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error(
                        500,
                        "An unexpected server error occurred"
                ));
    }
    @ExceptionHandler(
            org.springframework.http.converter.HttpMessageNotReadableException.class
    )
    public ResponseEntity<ApiResponse<Void>> handleInvalidJson(
            Exception ex) {

        return ResponseEntity.badRequest()
                .body(ApiResponse.error(
                        400,
                        "Invalid request body. Please check your JSON format and field values."
                ));
    }
}

