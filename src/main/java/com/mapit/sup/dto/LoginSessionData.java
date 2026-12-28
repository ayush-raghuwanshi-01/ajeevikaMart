package com.mapit.sup.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Inner {@code data} of login / 2FA responses.
 * Outer wrapper is {@code {status, message, data}}.
 */
public class LoginSessionData {

	private String loginStep;
	private String username;
	private Long userId;
	private String role;
	private String token;
	private String demography;
	private String expiryTime;

	/** Only when login.2fa.fixed-otp-value is set (local/staging). */
	@JsonInclude(JsonInclude.Include.NON_NULL)
	private String otp;

	public String getExpiryTime() {
		return expiryTime;
	}

	public void setExpiryTime(String expiryTime) {
		this.expiryTime = expiryTime;
	}

	public String getLoginStep() {
		return loginStep;
	}

	public void setLoginStep(String loginStep) {
		this.loginStep = loginStep;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public String getDemography() {
		return demography;
	}

	public void setDemography(String demography) {
		this.demography = demography;
	}

	public String getOtp() {
		return otp;
	}

	public void setOtp(String otp) {
		this.otp = otp;
	}
}
