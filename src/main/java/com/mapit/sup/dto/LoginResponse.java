// REPLACE ENTIRE FILE

package com.mapit.sup.dto;

public class LoginResponse {
	private String username;
	private Long userId;
	private String role; // comma-separated; chahe to List<String> kar sakte ho
	private String messageCode;
	private String status; // SUCCESS / FAIL
	private String demography; // domain specific string/JSON
	private String message;
	private String token;
	private Long expiresIn;
	/** Populated only in local/staging when login.2fa.fixed-otp-value is set. */
	private String otp;

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public Long getExpiresIn() {
		return expiresIn;
	}

	public void setExpiresIn(Long expiresIn) {
		this.expiresIn = expiresIn;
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

	public String getMessageCode() {
		return messageCode;
	}

	public void setMessageCode(String messageCode) {
		this.messageCode = messageCode;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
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
