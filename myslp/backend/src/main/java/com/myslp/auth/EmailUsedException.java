package com.myslp.auth;

public class EmailUsedException extends RuntimeException {
    public EmailUsedException() {
        super("An account with this e-mail already exists.");
    }
}
