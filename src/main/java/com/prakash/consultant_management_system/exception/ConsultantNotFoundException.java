package com.prakash.consultant_management_system.exception;

public class ConsultantNotFoundException extends RuntimeException {
    public ConsultantNotFoundException(String message) {
        super(message);
    }

    public ConsultantNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
