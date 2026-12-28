package com.mapit.sup.trade.exception;

public class RetryPaymentException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public RetryPaymentException(String message) {
        super(message);
    }
}
