package com.mapit.sup.service;

import com.mapit.sup.entity.Login2faOtp;
import com.mapit.sup.entity.Users;

public interface Login2faService {

	/**
	 * Creates/updates 2FA OTP for username, sends SMS. Returns username.
	 */
	String createAndSendOtp(Users user) throws Exception;

	/**
	 * Verifies OTP for username. Marks used on success. Returns username.
	 */
	String verifyOtp(String username, String otp);

	/**
	 * Regenerates OTP for username and resends SMS.
	 */
	String resendOtp(String username) throws Exception;

	Login2faOtp findByUsername(String username);

	String getOtpForApiResponse();
}
