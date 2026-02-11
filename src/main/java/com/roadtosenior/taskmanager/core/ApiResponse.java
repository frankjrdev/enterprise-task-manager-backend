package com.roadtosenior.taskmanager.core;

import java.time.Instant;

public record ApiResponse <T>(
        boolean success,
        T data,
        String message,
        Instant timestamp
){
    // Factory method for success response with data
    public static <T> ApiResponse<T> ok(T data) {
        return new ApiResponse<>(true, data, null, Instant.now());
    }

    // Factory method for success response without data
    public static ApiResponse<Void> ok() {
        return new ApiResponse<>(true, null, null, Instant.now());
    }

    // Factory method for error response
    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>(false, null, message, Instant.now());
    }

}
