package ru.nuthatch.desktop.platform.auth.exception;

public class InvalidGrantException extends RuntimeException {

    public InvalidGrantException(String message, Throwable cause) {
        super(message, cause);
    }
}
