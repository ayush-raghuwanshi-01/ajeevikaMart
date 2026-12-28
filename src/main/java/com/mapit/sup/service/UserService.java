package com.mapit.sup.service;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;

import com.mapit.sup.bean.ChangePasswordBean;
import com.mapit.sup.bean.UserBean;
import com.mapit.sup.dto.LoginWithOtpRequestDto;
import com.mapit.sup.entity.Users;
import com.mapit.sup.exception.SUPBusinessException;
import com.mapit.sup.trade.dto.DistrictActiveUserStats;

public interface UserService {

	Users findByUserName(String userName);

	Users findByUserNameOrMobileNo(String userName,String mobileNo);
	Users findByEmailId(String emaildId);
	
	void changePassword(ChangePasswordBean changePassword, String userName)
			throws SUPBusinessException;

	//void resetPassword(String username) throws SUPBusinessException;
	void resetPassword(String username, String otp) throws SUPBusinessException;

	String registerNewAccount(UserBean userBean, String verifyServiceUrl) throws SUPBusinessException;

	String verifyEmail(Long id, String verificationStr);


	Users findByEmailIdAndStatus(String emailId, String status);

	String registerExistingAccount(UserBean userBean, String verifyServiceUrl) throws SUPBusinessException;
	
	Users findByMobileNoAndStatus(String mobile, String status);
	Users findById(Long userName);
	
	Users addSeller(UserBean userBean) throws SUPBusinessException;

	Users addServiceProvider(UserBean userBean) throws SUPBusinessException;

	//**********************rakesh code*********************************
	  Long countTotalActiveUsers();
	 List<DistrictActiveUserStats> getDistrictContributionStats();
	//*******************************************************

	 boolean changePassword(Long userId, String oldPassword, String newPassword);
	 void resetPassword(Long userId, String mobileNumber, String otp)
		        throws SUPBusinessException;
	 
	 ResponseEntity<Map<String, Object>> getUsersByMobile(String mobile);
	 // Login-with-OTP send only (legacy path: /sendOtpForgotPassword). Does not change the password.
	 ResponseEntity<Map<String, Object>> sendOtpForLoginWithOtp(
	            LoginWithOtpRequestDto request);
	 // Forgot Password send only (legacy path: /generateOtpForLogin). Does not change the password.
	 ResponseEntity<Map<String, Object>> generateOtpForForgotPassword(Long userId);

	 // Saves the password the user typed after a forgot-password OTP. Does not use the OTP as the password.
	 void setPasswordFromForgotFlow(Long userId, String newPassword) throws SUPBusinessException;
}
