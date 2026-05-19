package com.ordonez.taskmanager.exception;

import java.time.Instant;

public class TaskErrorResponse {

    private int statusCode;
    private String message;
    private Instant timestamp;

    public TaskErrorResponse() {}

    public TaskErrorResponse(int statusCode, String message, Instant timestamp) {
        this.statusCode = statusCode;
        this.message = message;
        this.timestamp = timestamp;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public String getMessage() {
        return message;
    }

    public Instant getTimestamp() {
        return timestamp;
    }
}
