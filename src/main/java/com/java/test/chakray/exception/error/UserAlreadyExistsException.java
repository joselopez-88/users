package com.java.test.chakray.exception.error;

public class UserAlreadyExistsException extends RuntimeException {
private static final String message = "User already registered with given tax id %s";    
    public UserAlreadyExistsException(String taxId) {
        super(String.format(message, taxId));
    }

}
