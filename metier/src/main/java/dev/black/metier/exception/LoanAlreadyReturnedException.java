package dev.black.metier.exception;

public class LoanAlreadyReturnedException extends BusinessException {
    public LoanAlreadyReturnedException(String message) { super(message); }
    public LoanAlreadyReturnedException(String message, Throwable cause) { super(message, cause); }
}
