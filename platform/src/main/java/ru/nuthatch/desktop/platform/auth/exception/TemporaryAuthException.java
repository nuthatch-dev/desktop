package ru.nuthatch.desktop.platform.auth.exception;

public class TemporaryAuthException extends RuntimeException {

    public TemporaryAuthException(String message, Throwable cause) {
        super(message, cause);
    }
}
