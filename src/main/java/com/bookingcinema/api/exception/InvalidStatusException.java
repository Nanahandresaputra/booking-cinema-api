package com.bookingcinema.api.exception;

public class InvalidStatusException extends RuntimeException {
    public InvalidStatusException() {
    }

    public InvalidStatusException(String message) {
        super(message);
    }
}
