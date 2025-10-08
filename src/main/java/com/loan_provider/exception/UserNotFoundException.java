package com.loan_provider.exception;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String userNotRegistered) {
        super(userNotRegistered);
    }
}
