package com.primetrade.app.exception;

import java.time.LocalDateTime;
import java.util.Map;

public class ErrorResponse {
    private int status;
    private String error;
    private Map<String, String> details;
    private LocalDateTime timestamp;

    public ErrorResponse() {}
    public ErrorResponse(int status, String error, Map<String, String> details, LocalDateTime timestamp) {
        this.status = status; this.error = error;
        this.details = details; this.timestamp = timestamp;
    }

    public int getStatus() { return status; }
    public String getError() { return error; }
    public Map<String, String> getDetails() { return details; }
    public LocalDateTime getTimestamp() { return timestamp; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private int status; private String error;
        private Map<String, String> details; private LocalDateTime timestamp;
        public Builder status(int s) { this.status = s; return this; }
        public Builder error(String e) { this.error = e; return this; }
        public Builder details(Map<String, String> d) { this.details = d; return this; }
        public Builder timestamp(LocalDateTime t) { this.timestamp = t; return this; }
        public ErrorResponse build() { return new ErrorResponse(status, error, details, timestamp); }
    }
}