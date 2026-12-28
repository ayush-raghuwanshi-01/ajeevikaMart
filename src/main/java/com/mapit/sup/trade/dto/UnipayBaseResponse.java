package com.mapit.sup.trade.dto;

public class UnipayBaseResponse {

    private Integer statusCode;
    private String portalKey;
    private String responseType;
    private Boolean isSuccess;
    private String message;
    private String responseValue;

    public Integer getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
    }

    public String getPortalKey() {
        return portalKey;
    }

    public void setPortalKey(String portalKey) {
        this.portalKey = portalKey;
    }

    public String getResponseType() {
        return responseType;
    }

    public void setResponseType(String responseType) {
        this.responseType = responseType;
    }

    public Boolean getIsSuccess() {
        return isSuccess;
    }

    public void setIsSuccess(Boolean success) {
        isSuccess = success;
    }

    public String getMessage() {
        return message;
    }

    public String getResponseValue() {
        return responseValue;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setResponseValue(String responseValue) {
        this.responseValue = responseValue;
    }
}
