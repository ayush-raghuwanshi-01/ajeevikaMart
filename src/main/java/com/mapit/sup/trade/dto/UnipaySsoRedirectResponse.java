package com.mapit.sup.trade.dto;

import java.time.LocalDateTime;

public class UnipaySsoRedirectResponse {

    private boolean success;
    private Long sanctionOrderNumber;
    private String redirectUrl;
    private LocalDateTime tokenExpiresAt;
    private String message;

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public Long getSanctionOrderNumber() {
        return sanctionOrderNumber;
    }

    public void setSanctionOrderNumber(Long sanctionOrderNumber) {
        this.sanctionOrderNumber = sanctionOrderNumber;
    }

    public String getRedirectUrl() {
        return redirectUrl;
    }

    public void setRedirectUrl(String redirectUrl) {
        this.redirectUrl = redirectUrl;
    }

    public LocalDateTime getTokenExpiresAt() {
        return tokenExpiresAt;
    }

    public void setTokenExpiresAt(LocalDateTime tokenExpiresAt) {
        this.tokenExpiresAt = tokenExpiresAt;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
