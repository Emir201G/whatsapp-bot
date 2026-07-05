package com.app.whatsappbot.exception;

public class VerifyTokenException extends RuntimeException {
    public VerifyTokenException(String verifyToken) {
        super("Verify token is invalid: " + verifyToken);
    }
}
