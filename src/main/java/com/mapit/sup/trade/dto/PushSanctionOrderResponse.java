package com.mapit.sup.trade.dto;

public class PushSanctionOrderResponse {

    private boolean success;
    private Long sanctionOrderNumber;
    private String pushStatus;
    private String message;
    private String unipayResponse;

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

    public String getPushStatus() {
        return pushStatus;
    }

    public void setPushStatus(String pushStatus) {
        this.pushStatus = pushStatus;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getUnipayResponse() {
        return unipayResponse;
    }

    public void setUnipayResponse(String unipayResponse) {
        this.unipayResponse = unipayResponse;
    }
}
