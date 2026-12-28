package com.mapit.sup.bean;

import java.io.Serializable;

import jakarta.validation.constraints.NotEmpty;

//import org.hibernate.validator.constraints.NotEmpty;

public class ForgotPasswordBean implements Serializable {

	private static final long serialVersionUID = 1L;

//	@NotEmpty
//	private String emailId;
	
	@NotEmpty
	private String mobileNumber;
	private Long userId;
	
	private String captchaText;
	
	//@JsonProperty("number")
	private String otp;

	public String getOtp() {
		return otp;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public void setOtp(String otp) {
		this.otp = otp;
	}

	public String getCaptchaText() {
		return captchaText;
	}

	public void setCaptchaText(String captchaText) {
		this.captchaText = captchaText;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	@Override
	public String toString() {
		return "ForgotPasswordBean [mobileNumber=" + mobileNumber + ", captchaText=" + captchaText + "]";
	}

}
