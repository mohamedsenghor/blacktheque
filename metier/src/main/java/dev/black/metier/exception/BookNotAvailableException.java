package dev.black.metier.exception;

public class BookNotAvailableException extends BusinessException {
    public BookNotAvailableException(String message) { super(message); }
    public BookNotAvailableException(String message, Throwable cause) { super(message, cause); }
}
