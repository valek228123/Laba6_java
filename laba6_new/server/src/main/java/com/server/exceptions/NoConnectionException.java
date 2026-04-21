package com.server.exceptions;

public class NoConnectionException extends RuntimeException {
    public NoConnectionException(String message) {
        super(message);
    }

    public NoConnectionException(String message, Throwable cause) {
        super(message, cause);
    }
}
