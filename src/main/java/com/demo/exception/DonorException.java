package com.demo.exception;

public class DonorException extends Exception {
    private static final long serialVersionUID = 1L;

    public DonorException(String message) {
        super(message);
    }

    public DonorException(String message, Throwable cause) {
        super(message, cause);
    }
}