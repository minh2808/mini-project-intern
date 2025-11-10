package com.mini.exception;

public class IdInvalidExceptionHandler extends RuntimeException {
    public IdInvalidExceptionHandler(String message) {
        super(message);
    }
}
