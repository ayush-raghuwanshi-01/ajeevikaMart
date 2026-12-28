package com.mapit.sup.service;


import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.bean.SchoolUniformOrderBean;
import com.mapit.sup.bean.UserDepartmentBean;
import com.mapit.sup.entity.Users;
import com.mapit.sup.exception.SUPBusinessException;

public interface NotificationService {

	void sendRegistrationNotification(String emailId, String mobileNumber, String verificationRandomString)
			throws SUPBusinessException;

	void sendEmailVerificationNotification(String emailId, String mobileNumber) throws SUPBusinessException;

	void sendAccountActivationNotification(String emailId, String mobileNumber, String websiteLink, String userId)
			throws SUPBusinessException;

	void sendPasswordResetNotification(String emailId, String mobileNumber, String password, String userId)
			throws SUPBusinessException;
	
	
	public void sendOtpNotificationEmail(String emailId, String otp) throws SUPBusinessException;
	public void sendOtpNotificationMobileNo(String mobileNumber, String otp) throws SUPBusinessException;

	void sendDepartmentUserRegistrationNotification(ProfileBean userProfileBean,Users userAdd,UserDepartmentBean userDepartmentEntity,String password) throws SUPBusinessException;
	
	/*
	 * void sendCreateUniformOrderSMS(ProfileBean userProfileBean,
	 * SchoolUniformOrder order, SchoolMasterBean smb, SrlmShgBean
	 * bucketSrlnShgBean, SulmShgBean bucketSulnShgBean,WCDShgBean bucketWCDShgBean,
	 * String linkOrderSMS);
	 */
	void sendAddWCDUserNotification(String shgContactNo, String message)throws SUPBusinessException;	
	void sendOrderInitialPaymentSms(String mobileNo,String linkOrderSMS, String shgGroupCode,String orderId,String orderDate,String schName,Long schCode,String jskName,Long totalQty,String schoolAuthMobNo,String location,SchoolUniformOrderBean order)throws SUPBusinessException;	
	
	void genrateSellerOtp(String mobileNumber, String otp) throws SUPBusinessException;
	
	void sendUnicodePurchaseRequirementSMS(String mobileNo,String text,String templateId);
	//***************************sms*****************************************************************
	public void sendSuccessSMSUserRegistration(String mobileNumber, String userName);
	
	public void sendSuccessSMSCustomerOrderConfirmation(String mobileNumber, String userName , String OrderId);
	public void sendSMSCustomerOrderFullCancellation(String mobileNo, String userName, String orderId);
	
}


