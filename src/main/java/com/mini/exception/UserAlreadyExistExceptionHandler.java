package com.mini.exception;

public class UserAlreadyExistExceptionHandler extends Exception{
    public UserAlreadyExistExceptionHandler(String message) {
        super(message);
    }
}
