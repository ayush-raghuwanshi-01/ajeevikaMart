package com.mapit.sup.trade.exception;

/**
 * Thrown when a product link (Flipkart / Amazon / Other store) is not acceptable.
 * Its message is written for the user and is returned as is, so the form can show the real reason.
 */
public class LinkValidationException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public LinkValidationException(String message) {
        super(message);
    }
}
