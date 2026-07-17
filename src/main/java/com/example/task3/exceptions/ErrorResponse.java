package com.example.task3.exceptions;

import java.time.LocalDateTime;

public class ErrorResponse {
    private final LocalDateTime timestamp;
    private final String error;
    private final int status;
    public  ErrorResponse(LocalDateTime timestamp, String error, int status) {
        this.timestamp = timestamp;
        this.error = error;
        this.status = status;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getError() {
        return error;
    }

    public int getStatus() {
        return status;
    }
}
