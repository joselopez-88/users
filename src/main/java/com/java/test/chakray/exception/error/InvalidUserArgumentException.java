package com.java.test.chakray.exception.error;

public class InvalidUserArgumentException extends IllegalArgumentException {

    public static final String message = "The provided user argument %s with the given value %s is invalid.";
    public InvalidUserArgumentException(String argument, String value) {
        super(String.format(message, argument,value));
    }

}
