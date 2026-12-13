package com.example.helpdeskbackend.entity;

import java.time.Instant;

public record ApiResponse<T>(
        boolean success,
        int status,
        String message,
        T data,
        Instant timestamp
) {

    public static <T> ApiResponse<T> success(
            int status,
            String message,
            T data) {

        return new ApiResponse<>(
                true,
                status,
                message,
                data,
                Instant.now()
        );
    }

    public static <T> ApiResponse<T> error(
            int status,
            String message) {

        return new ApiResponse<>(
                false,
                status,
                message,
                null,
                Instant.now()
        );
    }
}

