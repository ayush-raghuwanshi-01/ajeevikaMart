package com.mapit.sup.trade.exception;

public class UnipayIntegrationException extends RuntimeException {

    public UnipayIntegrationException(String message) {
        super(message);
    }

    public UnipayIntegrationException(String message, Throwable cause) {
        super(message, cause);
    }
}