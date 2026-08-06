package com.utch.cvapi.exception;

import java.time.LocalDateTime;
import java.util.List;

public class ApiError {

    private int status;
    private String error;
    private String message;
    private LocalDateTime timestamp;
    private List<String> detalles;

    public ApiError() {
    }

    public ApiError(int status, String error, String message, LocalDateTime timestamp, List<String> detalles) {
        this.status = status;
        this.error = error;
        this.message = message;
        this.timestamp = timestamp;
        this.detalles = detalles;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public List<String> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<String> detalles) {
        this.detalles = detalles;
    }
}
