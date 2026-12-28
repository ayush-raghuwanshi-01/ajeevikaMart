package com.mapit.sup.dto;

// Request body for Login-with-OTP flow (endpoint: POST /sendOtpForgotPassword).
public class LoginWithOtpRequestDto {



    private String mobile;
    private String userId;

    public LoginWithOtpRequestDto() {
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}