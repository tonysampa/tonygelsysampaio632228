package com.example.musicapi.dto;

import java.time.Instant;

public class ApiError {
    private String message;
    private Instant timestamp;

    public ApiError(String message) {
        this.message = message;
        this.timestamp = Instant.now();
    }

    public String getMessage() {
        return message;
    }

    public Instant getTimestamp() {
        return timestamp;
    }
}
