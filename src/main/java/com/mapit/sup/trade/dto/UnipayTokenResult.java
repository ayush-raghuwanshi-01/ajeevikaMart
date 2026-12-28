package com.mapit.sup.trade.dto;

import java.time.LocalDateTime;

public class UnipayTokenResult {

    private String token;
    private LocalDateTime expiresAt;
    private String message;

    public UnipayTokenResult() {
    }

    public UnipayTokenResult(String token, LocalDateTime expiresAt, String message) {
        this.token = token;
        this.expiresAt = expiresAt;
        this.message = message;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(LocalDateTime expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
