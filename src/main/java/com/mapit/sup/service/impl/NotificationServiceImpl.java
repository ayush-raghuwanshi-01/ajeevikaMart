package com.mapit.sup.service.impl;

import java.util.Date;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.mapit.sup.bean.EmailBean;
import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.bean.SMSBean;
import com.mapit.sup.bean.SchoolUniformOrderBean;
import com.mapit.sup.bean.UserDepartmentBean;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.entity.Notification;
import com.mapit.sup.entity.Users;
import com.mapit.sup.exception.SUPBusinessException;
import com.mapit.sup.repository.NotificationRepository;
import com.mapit.sup.service.NotificationService;
import com.mapit.sup.trade.enums.SmsEvent;
import com.mapit.sup.trade.service.SendSmsMessageNotifications;
import com.mapit.sup.util.SUPUtil;

@Service
public class NotificationServiceImpl implements NotificationService {

	private static final String USER_SMS_REGISTRATION = "user.sms.registration";
	private static final String USER_SMS_FORGOTPASSWORD = "user.sms.forgotpassword";

	private static final String USER_SMS_MOBILE_VERFICATION_OTP = "user.sms.mobileVerificationOtp";
	private static final String USER_DEPARTMENT_SMS_ACTIVATION = "user.department.sms.activation.message";

	private static final String USER_EMAILSUBJECT_REGISTRATION = "user.emailsubject.registration";
	private static final String USER_EMAILBODY_REGISTRATION = "user.emailbody.registration";

	private static final String USER_EMAILSUBJECT_VERIFICATION = "user.emailsubject.verification";
	private static final String USER_EMAILBODY_VERIFICATION = "user.emailbody.verification";

	private static final String USER_EMAILSUBJECT_ACTIVATION = "user.emailsubject.activation";
	private static final String USER_EMAILBODY_ACTIVATION = "user.emailbody.activation";

	private static final String USER_EMAILBODY_EMAIL_VERFICATION_OTP = "user.emailbody.emailVerificationOtp";
	private static final String USER_EMAILSUBJECT_EMAIL_VERFICATION_OTP = "user.emailsubject.emailVerificationOtp";

	private static final String SELLER_SMS_MOBILE_VERFICATION_OTP = "seller.sms.mobileVerificationOtp";
	
	private static final Logger logger = LoggerFactory.getLogger(NotificationServiceImpl.class);
	 


	@Value("${productionloginurl}")
	private String productionloginurl;

	@Autowired
	private EmailServiceImpl emailService;

	@Autowired
	private SMSServiceImpl smsService;

	@Autowired
	private SendSmsMessageNotifications sendSmsMessageNotifications;

	@Autowired
	private NotificationRepository notificationRepository;

	public EmailServiceImpl getEmailService() {
		return emailService;
	}

	public void setEmailService(EmailServiceImpl emailService) {
		this.emailService = emailService;
	}

	public SMSServiceImpl getSmsService() {
		return smsService;
	}

	public void setSmsService(SMSServiceImpl smsService) {
		this.smsService = smsService;
	}

	// sent after signup
	@Override
	public void sendRegistrationNotification(String emailId, String mobileNumber, String emailLink)
			throws SUPBusinessException {

		// String[] params = { userName, password };

		SMSBean smsBean = new SMSBean();

		smsBean.setMobileNumber(mobileNumber);

		// smsBean.setSmsText(MplwbUtil.getMessage(DMFConstants.NOTIFICATION_FILE,
		// USER_SMS_REGISTRATION, null));

		// getSmsService().sendSingleUnicodeSMS(smsBean);

		/*
		 * String[] paramsEmail = { emailLink };
		 * 
		 * EmailBean emailBean = new EmailBean(); emailBean.setRecipients(emailId);
		 * emailBean.setBody(SUPUtil.getMessage(Constants.NOTIFICATION_FILE,
		 * USER_EMAILBODY_REGISTRATION, paramsEmail));
		 * emailBean.setSubject(SUPUtil.getMessage(Constants.NOTIFICATION_FILE,
		 * USER_EMAILSUBJECT_REGISTRATION, null)); emailBean.setHTML(true);
		 * 
		 * getEmailService().sendEmailmessage(emailBean);
		 */
	}

	// sent after email verification
	@Override
	public void sendEmailVerificationNotification(String emailId, String mobileNumber) throws SUPBusinessException {

		// String[] params = { userName, password };

		SMSBean smsBean = new SMSBean();

		smsBean.setMobileNumber(mobileNumber);

		// smsBean.setSmsText(MplwbUtil.getMessage(DMFConstants.NOTIFICATION_FILE,
		// USER_SMS_VERIFICATION, null));

		// getSmsService().sendSingleUnicodeSMS(smsBean);

		// EmailBean emailBean = new EmailBean();
		// emailBean.setRecipients(emailId);
		// emailBean.setBody(SUPUtil.getMessage(Constants.NOTIFICATION_FILE,
		// USER_EMAILBODY_VERIFICATION, null));
		// emailBean.setSubject(SUPUtil.getMessage(Constants.NOTIFICATION_FILE,
		// USER_EMAILSUBJECT_VERIFICATION, null));
		// emailBean.setHTML(true);

		// getEmailService().sendEmailmessage(emailBean);
	}

	// sent after account activation
	@Override
	public void sendAccountActivationNotification(String emailId, String mobileNumber, String websiteLink,
			String userId) throws SUPBusinessException {

		// String[] params = { userName, password };

		SMSBean smsBean = new SMSBean();

		smsBean.setMobileNumber(mobileNumber);

		// smsBean.setSmsText(MplwbUtil.getMessage(DMFConstants.NOTIFICATION_FILE,
		// USER_SMS_ACTIVATION, null));

		// getSmsService().sendSingleUnicodeSMS(smsBean);

		/*
		 * String[] paramsEmail = { userId, websiteLink };
		 * 
		 * EmailBean emailBean = new EmailBean(); emailBean.setRecipients(emailId);
		 * emailBean.setBody(SUPUtil.getMessage(Constants.NOTIFICATION_FILE,
		 * USER_EMAILBODY_ACTIVATION, paramsEmail));
		 * emailBean.setSubject(SUPUtil.getMessage(Constants.NOTIFICATION_FILE,
		 * USER_EMAILSUBJECT_ACTIVATION, null)); emailBean.setHTML(true);
		 * 
		 * getEmailService().sendEmailmessage(emailBean);
		 */
	}

	@Override
	public void sendPasswordResetNotification(String emailId, String mobileNumber, String password, String userId)
			throws SUPBusinessException {

		/*
		 * Old SMSBean / notification.properties / hardcoded DLT id:
		 * smsBean.setSmsText(SUPUtil.getMessage(..., USER_SMS_FORGOTPASSWORD, params));
		 * smsBean.setTemplateid("1007229325536158415");
		 * getSmsService().sendSingleUnicodeSMS(smsBean);
		 */
		sendSmsMessageNotifications.sendSmsMessage(
				SmsEvent.LOGIN_OTP,
				"en",
				mobileNumber,
				List.of(userId != null ? userId : "", password != null ? password : ""));
	}

	@Override
	public void sendOtpNotificationEmail(String emailId, String otp) throws SUPBusinessException {

		String[] paramsEmail = { otp };

		EmailBean emailBean = new EmailBean();
		emailBean.setRecipients(emailId);
		emailBean.setBody(
				SUPUtil.getMessage(Constants.NOTIFICATION_FILE, USER_EMAILBODY_EMAIL_VERFICATION_OTP, paramsEmail));
		emailBean.setSubject(
				SUPUtil.getMessage(Constants.NOTIFICATION_FILE, USER_EMAILSUBJECT_EMAIL_VERFICATION_OTP, null));
		emailBean.setHTML(true);

		getEmailService().sendEmailmessage(emailBean);
	}

	/*
	 * @Override public void sendOtpNotificationMobileNo(String mobileNumber, String
	 * otp) throws SUPBusinessException {
	 * 
	 * String[] params = { otp };
	 * 
	 * SMSBean smsBean = new SMSBean();
	 * 
	 * smsBean.setMobileNumber(mobileNumber);
	 * 
	 * smsBean.setSmsText(SUPUtil.getMessage(Constants.NOTIFICATION_FILE,
	 * USER_SMS_MOBILE_VERFICATION_OTP, params));
	 * smsBean.setTemplateid("1007184447196416666");
	 * getSmsService().sendSingleUnicodeSMS(smsBean);
	 * 
	 * }
	 */
	
	

	@Override
	public void sendOtpNotificationMobileNo(String mobileNumber, String otp) throws SUPBusinessException {
		/*
		 * Old: SMSBean + USER_SMS_MOBILE_VERFICATION_OTP + templateid 1007184447196416666
		 */
		sendSmsMessageNotifications.sendSmsMessage(
				SmsEvent.OTP, "en", mobileNumber, List.of(otp != null ? otp : ""));
	}

	
	//***************success msg user registration**************************
	@Override
	public void sendSuccessSMSUserRegistration(String mobileNumber, String userName) {
		/*
		 * Old: wrongly used OTP properties template; now DB USER_REGISTRATION_SUCCESSFUL
		 */
		try {
			sendSmsMessageNotifications.sendSmsMessage(
					SmsEvent.USER_REGISTRATION_SUCCESSFUL,
					"en",
					mobileNumber,
					List.of(userName != null ? userName : ""));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	//**************************************************************************************
	
	//***************success msg succesful order placement **************************
		@Override
		public void sendSuccessSMSCustomerOrderConfirmation(String mobileNumber, String userName , String OrderId) {
			/*
			 * Old: wrongly used OTP template with only userName
			 */
			try {
				sendSmsMessageNotifications.sendSmsMessage(
						SmsEvent.ORDER_PLACED,
						"en",
						mobileNumber,
						List.of(
								userName != null ? userName : "",
								OrderId != null ? OrderId : ""));
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		//**************************************************************************************
//***************SMS msg  order cancellation **************************
		@Override
		public void sendSMSCustomerOrderFullCancellation(String mobileNumber, String userName , String OrderId) {
			/*
			 * Old: wrongly used OTP template with only userName
			 */
			try {
				sendSmsMessageNotifications.sendSmsMessage(
						SmsEvent.ORDER_CANCELLED,
						"en",
						mobileNumber,
						List.of(
								userName != null ? userName : "",
								OrderId != null ? OrderId : ""));
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
//**************************************************************************************
	
	
	@Override
	public void sendDepartmentUserRegistrationNotification(ProfileBean userProfileBean,
	                                                       Users user,
	                                                       UserDepartmentBean userDepartmentBean,
	                                                       String password) throws SUPBusinessException {
	    try {
	        if (user == null) return;

	        String mobileNo = user.getMobileNo();
	        String username = user.getUsername() == null ? "" : user.getUsername();

	        /*
	         * Old: hardcoded Hindi message + fake template ids
	         * (1007SHGDLTTEMPLATEID / 1007DEPTDLTTEMPLATEID / 1007WRHSDLTTEMPLATEID)
	         */
	        sendSmsMessageNotifications.sendSmsMessage(
	        		SmsEvent.USER_ONBOARDING,
	        		"en",
	        		mobileNo,
	        		List.of(username, password != null ? password : ""));
	    } catch (Exception ex) {
	    	logger.error("Failed to send user registration notification (dept/warehouse/shg): ", ex);
	    }
	}


	/*
	 * @Override public void sendDepartmentUserRegistrationNotification(ProfileBean
	 * userProfileBean, Users user, UserDepartmentBean userDepartmentEntity, String
	 * password) throws SUPBusinessException {
	 * 
	 * String Name = user.getName(); String MobileNo = user.getMobileNo(); String
	 * EmailId = user.getEmailId(); String[] params = { Name, password };
	 * 
	 * SMSBean smsBean = new SMSBean(); smsBean.setMobileNumber(MobileNo);
	 * 
	 * // ✅ Added null checks for warehouse users (no office info) DemographyBean
	 * parentDemography = null; String stateText = "";
	 * 
	 * if (userDepartmentEntity.getOffice() != null &&
	 * userDepartmentEntity.getOffice().getDemography() != null &&
	 * userDepartmentEntity.getOffice().getDemography().getDemoGraphyId() != null) {
	 * 
	 * parentDemography = CommonData.getInstance().demography
	 * .get(userDepartmentEntity.getOffice().getDemography().getDemoGraphyId());
	 * 
	 * if (parentDemography != null && parentDemography.getDemographyTypeBean() !=
	 * null) { Long typeId =
	 * parentDemography.getDemographyTypeBean().getDemograpgyTypeId();
	 * 
	 * if (typeId == 1) { stateText = " "; } else if (typeId == 3) { stateText =
	 * " जिला " + parentDemography.getDemoGraphyNameHindi(); } else if (typeId ==
	 * 13) { stateText = " विकासखंड " + parentDemography.getDemoGraphyNameHindi(); }
	 * } } else { // ✅ For Warehouse users (no office mapping) stateText =
	 * " गोदाम "; // optional text — adjust if not needed }
	 * 
	 * // ✅ Department type specific checks (kept same) if (userProfileBean != null
	 * && userProfileBean.getOffice() != null) { String subDeptCode =
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode();
	 * 
	 * if (subDeptCode.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) { // custom
	 * SRLM logic (if needed) } else if
	 * (subDeptCode.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) { // custom
	 * SULM logic } else if
	 * (subDeptCode.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) { // custom SED
	 * logic } }
	 * 
	 * // ✅ Message formation - handle warehouse and department users both String
	 * message; if (userProfileBean != null && userProfileBean.getOffice() != null)
	 * { message = "प्रति " + user.getName() + ", " +
	 * " गणवेश निर्माण कार्य आदेश हेतु आपको  " + stateText + " " +
	 * "   नोडल अधिकारी  नियुक्त किया गया है | आपका लॉगिन आईडी  " +
	 * user.getUsername() + "  है  | तथा पासवर्ड  " + password + "  है |" +
	 * getProductionloginurl() + " पर लॉगिन करे | - " +
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentNameEnglish();
	 * } else { message = "प्रति " + user.getName() + ", " +
	 * " गणवेश निर्माण हेतु Warehouse उपयोगकर्ता बनाया गया है | आपका लॉगिन आईडी  " +
	 * user.getUsername() + " है  | पासवर्ड  " + password + " है |" +
	 * getProductionloginurl() + " पर लॉगिन करें |"; }
	 * 
	 * smsBean.setSmsText(message); smsBean.setTemplateid("1007716907920929787");
	 * getSmsService().sendSingleUnicodeSMS(smsBean); }
	 */
	/*
	 * @Override public void sendDepartmentUserRegistrationNotification(ProfileBean
	 * userProfileBean, Users user, UserDepartmentBean userDepartmentEntity, String
	 * password) throws SUPBusinessException { String Name = user.getName(); String
	 * MobileNo = user.getMobileNo(); String EmailId = user.getEmailId(); String[]
	 * params = { Name, password };
	 * 
	 * SMSBean smsBean = new SMSBean();
	 * 
	 * smsBean.setMobileNumber(MobileNo);
	 * 
	 * DemographyBean parentDemography = CommonData.getInstance().demography
	 * .get(userDepartmentEntity.getOffice().getDemography().getDemoGraphyId());
	 * 
	 * String stateText = ""; if
	 * (parentDemography.getDemographyTypeBean().getDemograpgyTypeId() == 1) {
	 * stateText = " "; } else if
	 * (parentDemography.getDemographyTypeBean().getDemograpgyTypeId() == 3) {
	 * stateText = " जिला " + parentDemography.getDemoGraphyNameHindi(); } else if
	 * (parentDemography.getDemographyTypeBean().getDemograpgyTypeId() == 13) {
	 * stateText = " विकासखंड " + parentDemography.getDemoGraphyNameHindi(); }
	 * 
	 * if (userProfileBean != null && userProfileBean.getOffice() != null &&
	 * userProfileBean.getOffice()
	 * .getSubDepartment().getSubDepartmentCode().equalsIgnoreCase(Constants.
	 * DEPARTMENT_CODE_SRLM)) { } else if (userProfileBean != null &&
	 * userProfileBean.getOffice() != null && userProfileBean.getOffice()
	 * .getSubDepartment().getSubDepartmentCode().equalsIgnoreCase(Constants.
	 * DEPARTMENT_CODE_SULM)) { } else if (userProfileBean != null &&
	 * userProfileBean.getOffice() != null && userProfileBean.getOffice()
	 * .getSubDepartment().getSubDepartmentCode().equalsIgnoreCase(Constants.
	 * DEPARTMENT_CODE_SED)) { } String message = ""; if (userProfileBean != null) {
	 * message = "प्रति " + user.getName() + ", " +
	 * " गणवेश निर्माण कार्य आदेश हेतु आपको  " + stateText + " " +
	 * "   नोडल अधिकारी  नियुक्त गया है | आपका लॉगिन आईडी  " + user.getUsername() +
	 * "  है  | तथा पासवर्ड  " + password + "  है |" + getProductionloginurl() +
	 * " पर लॉगिन करे | - " +
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentNameEnglish();
	 * } else { message = "प्रति " + user.getName() + ", " +
	 * " गणवेश निर्माण कार्य आदेश हेतु आपको " + stateText + "" +
	 * "  नोडल अधिकारी  नियुक्त गया है | आपका लॉगिन आईडी " + user.getUsername() +
	 * " है  | तथा पासवर्ड " + password + " है |" + getProductionloginurl() +
	 * " पर लॉगिन करे | -" + " "; }
	 * 
	 * // smsBean.setSmsText(SUPUtil.getMessage(Constants.NOTIFICATION_FILE, //
	 * USER_DEPARTMENT_SMS_ACTIVATION, params)); smsBean.setSmsText(message);
	 * smsBean.setTemplateid("1007716907920929787");
	 * getSmsService().sendSingleUnicodeSMS(smsBean); }
	 */
	@Override
	public void sendAddWCDUserNotification(String mobileNumber, String message) throws SUPBusinessException {
		// TODO Auto-generated method stub
		SMSBean smsBean = new SMSBean();
		smsBean.setMobileNumber(mobileNumber);
		smsBean.setSmsText(message);
		smsBean.setTemplateid("1007458235854703976");
		/*
		 * मध्य प्रदेश महिला एवं वित्त विकास निगम द्वारा पूर्व में संचालित तेजस्विनी
		 * कार्यक्रम के अंतर्गत पंजीकृत स्व सहायता समूह को स्व सहायता पोर्टल पर नामांकित
		 * किया गया है! आपका समूह कोड - {VAR} हैं ! अगर आप गणवेश सिलाई हेतु अपने समूह की
		 * सहमती प्रदान करना चाहती हैं तो कृपया दी गयी लिंक |shgjivika.gov.in| पर अपने
		 * समूह कोड अथवा मोबाइल नंबर से पंजीयन करें|
		 */
		getSmsService().sendSingleUnicodeSMS(smsBean);
	}

	/*
	 * @Override public void sendCreateUniformOrderSMS(ProfileBean userProfileBean,
	 * SchoolUniformOrder order, SchoolMasterBean school, SrlmShgBean srlnShgBean,
	 * SulmShgBean sulmShgBean,WCDShgBean wcdShgBean, String linkOrderSMS) { try {
	 * 
	 * SMSBean smsBean = new SMSBean();
	 * 
	 * String msg = "";
	 * 
	 * प्रति {#var#}, आदेश क्रं {#var#}  दिनांक  {#var#} द्वारा आपको {#var#}, शाला
	 * कोड {#var#} संकुल केन्‍द्र  {#var#}, {#var#} के कुल {#var#} गणवेश निर्माण का
	 * कार्यादेश दिया जा रहा है। गणवेश निर्माण निर्धारित मानदंड अनुसार पूर्ण कर समय
	 * सीमा में संबंधित शाला के प्रधानाध्‍यापक {#var#} को प्रदाय किया जाना अनिवार्य
	 * है। गणवेश क्रय आदेश डाउनलोड हेतु क्लिक करे। {#var#} असुविधा होने पर हेल्प
	 * लाइन नंबर  {#var#} पर संपर्क करें ।";
	 * 
	 * if( userProfileBean.getOffice()!= null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode().
	 * equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) {
	 * smsBean.setMobileNumber(srlnShgBean.getNewMobileNo()); //String[] params =
	 * {bean.getSupplierName(),
	 * order.getOrderId(),MTUtil.convertDateToString(order.getOrderDate()),order.
	 * getPdQty().toString(),"7",bean.getLocalBodyBean().getLbNameH(),url,
	 * };String[] params = {bean.getSupplierName(),
	 * order.getOrderId(),MTUtil.convertDateToString(order.getOrderDate()),order.
	 * getPdQty().toString(),"7",bean.getLocalBodyBean().getLbNameH(),url, }; // msg
	 * = "प्रति  "+srlnShgBean.getShgGroupCode()+", आदेश  क्रं "+order.getOrderId()
	 * +" दिनांक "+
	 * SUPUtil.convertDateToString(order.getOrderDate())+" द्वारा आपको  "+
	 * school.getSchoolName()
	 * +",  शाला कोड "+school.getSchCode()+" संकुल केंद्र "+school.getJskName()+","+
	 * school.getLocation().getBlock().getDemoGraphyNameEnglish()+" के कुल "+order.
	 * getTotalOrderQty()
	 * +" गणवेश निर्माण का कार्यादेश दिया जा रहा है।  गणवेश निर्माण मानदंड अनुसार एवं निर्धारित समय सीमा में  किया जाना अनिवार्य है।  गणवेश सप्लाई सम्बन्धित  शाला को  शाला प्रबंध समिति,"
	 * +school.getAuthorizedMobile()
	 * +" को किया जाना है। इस सन्देश को क्रय आदेश के रूप में मान्य किया जाये।  गणवेश क्रय आदेश डाउनलोड हेतु क्लिक करे। "
	 * +linkOrderSMS +" असुविधा होने पर हेल्प लाइन नंबर "+Constants.
	 * uniform_helplineno+" पे कॉल करे। "; msg =
	 * "प्रति "+srlnShgBean.getShgGroupCode()+", आदेश क्रं "+order.getOrderId()
	 * +"  दिनांक  "+
	 * SUPUtil.convertDateToString(order.getOrderDate())+" द्वारा आपको "+
	 * school.getSchoolName()
	 * +", शाला कोड "+school.getSchCode()+" संकुल केन्‍द्र  "+school.getJskName()
	 * +", "+school.getLocation().getBlock().getDemoGraphyNameEnglish()+" के कुल "
	 * +order.getTotalOrderQty()
	 * +" गणवेश निर्माण का कार्यादेश दिया जा रहा है। गणवेश निर्माण निर्धारित मानदंड अनुसार पूर्ण कर समय सीमा में संबंधित शाला के प्रधानाध्‍यापक <(मोबा."
	 * +school.getAuthorizedMobile()
	 * +" )> को प्रदाय किया जाना अनिवार्य है। गणवेश क्रय आदेश डाउनलोड हेतु क्लिक करे। "
	 * +linkOrderSMS +" असुविधा होने पर हेल्प लाइन नंबर "+Constants.
	 * uniform_helplineno+" पर संपर्क करें ।"; }else if(
	 * userProfileBean.getOffice()!= null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode().
	 * equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) {
	 * smsBean.setMobileNumber(sulmShgBean.getNewMobileNo()); //String[] params =
	 * {bean.getSupplierName(),
	 * order.getOrderId(),MTUtil.convertDateToString(order.getOrderDate()),order.
	 * getPdQty().toString(),"7",bean.getLocalBodyBean().getLbNameH(),url, }; //msg
	 * = "प्रति "+sulmShgBean.getShgGroupCode()+", आदेश  क्रं "+order.getOrderId()
	 * +" दिनांक "+
	 * SUPUtil.convertDateToString(order.getOrderDate())+" द्वारा आपको  "+
	 * school.getSchoolName()
	 * +",  शाला कोड "+school.getSchCode()+" के कुल "+order.getTotalOrderQty()
	 * +" गणवेश निर्माण का कार्यादेश दिया जा रहा है।  गणवेश निर्माण मानदंड अनुसार एवं निर्धारित समय सीमा में  किया जाना अनिवार्य है।  गणवेश सप्लाई सम्बन्धित  शाला को  शाला प्रबंध समिति,"
	 * +school.getAuthorizedMobile()
	 * +" को किया जाना है। इस सन्देश को क्रय आदेश के रूप में मान्य किया जाये।  गणवेश क्रय आदेश डाउनलोड हेतु क्लिक करे। "
	 * +linkOrderSMS +" असुविधा होने पर हेल्प लाइन नंबर "+Constants.
	 * uniform_helplineno+" पे कॉल करे। "; msg =
	 * "प्रति "+sulmShgBean.getShgGroupCode()+", आदेश क्रं "+order.getOrderId()
	 * +"  दिनांक  "+
	 * SUPUtil.convertDateToString(order.getOrderDate())+" द्वारा आपको "+
	 * school.getSchoolName()
	 * +", शाला कोड "+school.getSchCode()+" संकुल केन्‍द्र  "+school.getJskName()
	 * +", "+school.getLocation().getLocalBody().getDemoGraphyNameEnglish()
	 * +" के कुल "+order.getTotalOrderQty()
	 * +" गणवेश निर्माण का कार्यादेश दिया जा रहा है। गणवेश निर्माण निर्धारित मानदंड अनुसार पूर्ण कर समय सीमा में संबंधित शाला के प्रधानाध्‍यापक <(मोबा."
	 * +school.getAuthorizedMobile()
	 * +" )> को प्रदाय किया जाना अनिवार्य है। गणवेश क्रय आदेश डाउनलोड हेतु क्लिक करे। "
	 * +linkOrderSMS +" असुविधा होने पर हेल्प लाइन नंबर  "+Constants.
	 * uniform_helplineno+" पर संपर्क करें ।"; }else if(
	 * userProfileBean.getOffice()!= null &&
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode().
	 * equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) {
	 * smsBean.setMobileNumber(wcdShgBean.getNewShgContactNo()); //String[] params =
	 * {bean.getSupplierName(),
	 * order.getOrderId(),MTUtil.convertDateToString(order.getOrderDate()),order.
	 * getPdQty().toString(),"7",bean.getLocalBodyBean().getLbNameH(),url, }; //msg
	 * = "प्रति "+sulmShgBean.getShgGroupCode()+", आदेश  क्रं "+order.getOrderId()
	 * +" दिनांक "+
	 * SUPUtil.convertDateToString(order.getOrderDate())+" द्वारा आपको  "+
	 * school.getSchoolName()
	 * +",  शाला कोड "+school.getSchCode()+" के कुल "+order.getTotalOrderQty()
	 * +" गणवेश निर्माण का कार्यादेश दिया जा रहा है।  गणवेश निर्माण मानदंड अनुसार एवं निर्धारित समय सीमा में  किया जाना अनिवार्य है।  गणवेश सप्लाई सम्बन्धित  शाला को  शाला प्रबंध समिति,"
	 * +school.getAuthorizedMobile()
	 * +" को किया जाना है। इस सन्देश को क्रय आदेश के रूप में मान्य किया जाये।  गणवेश क्रय आदेश डाउनलोड हेतु क्लिक करे। "
	 * +linkOrderSMS +" असुविधा होने पर हेल्प लाइन नंबर "+Constants.
	 * uniform_helplineno+" पे कॉल करे। "; msg =
	 * "प्रति "+wcdShgBean.getShgGroupCode()+", आदेश क्रं "+order.getOrderId()
	 * +"  दिनांक  "+
	 * SUPUtil.convertDateToString(order.getOrderDate())+" द्वारा आपको "+
	 * school.getSchoolName()
	 * +", शाला कोड "+school.getSchCode()+" संकुल केन्‍द्र  "+school.getJskName()
	 * +", "+school.getLocation().getLocalBody().getDemoGraphyNameEnglish()
	 * +" के कुल "+order.getTotalOrderQty()
	 * +" गणवेश निर्माण का कार्यादेश दिया जा रहा है। गणवेश निर्माण निर्धारित मानदंड अनुसार पूर्ण कर समय सीमा में संबंधित शाला के प्रधानाध्‍यापक <(मोबा."
	 * +school.getAuthorizedMobile()
	 * +" )> को प्रदाय किया जाना अनिवार्य है। गणवेश क्रय आदेश डाउनलोड हेतु क्लिक करे। "
	 * +linkOrderSMS +" असुविधा होने पर हेल्प लाइन नंबर  "+Constants.
	 * uniform_helplineno+" पर संपर्क करें ।"; }
	 * 
	 * smsBean.setSmsText(msg); smsBean.setTemplateid("1007482686030695736");
	 * getSmsService().sendSingleUnicodeSMS(smsBean); } catch (SUPBusinessException
	 * e) { // TODO Auto-generated catch block e.printStackTrace(); } }
	 */
	public String getProductionloginurl() {
		return productionloginurl;
	}

	public void setProductionloginurl(String productionloginurl) {
		this.productionloginurl = productionloginurl;
	}

	@Override
	public void sendOrderInitialPaymentSms(String mobileNo, String linkOrderSMS, String shgGroupCode, String orderId,
			String orderDate, String schName, Long schCode, String jskName, Long totalQty, String schoolAuthMobNo,
			String location, SchoolUniformOrderBean order) {
		try {

			SMSBean smsBean = new SMSBean();
			String msg = "";

			Long maleStudent = order.getBoyStudentCount();
			Long FemateStudent = order.getGirlStudentCount();
			smsBean.setMobileNumber(mobileNo);

			msg = "प्रति " + shgGroupCode + ", आदेश क्रं " + orderId + " दिनांक " + orderDate + " द्वारा आपको  "
					+ schName + ",  शाला कोड " + schCode + " संकुल केन्‍द्र " + jskName + ", " + location + " के कुल  "
					+ totalQty + " गणवेश निर्माण ( " + maleStudent + "छात्र एवं " + FemateStudent
					+ " छात्रा) का कार्यादेश दिया जा रहा है। गणवेश निर्माण निर्धारित मानदंड अनुसार पूर्ण कर अग्रिम राशि प्राप्त होने के दिन से ३ माह से पहले संबंधित शाला के प्रधानाध्‍यापक  (मोबा."
					+ schoolAuthMobNo + " ) को प्रदाय किया जाना अनिवार्य है। गणवेश क्रय आदेश डाउनलोड   हेतु क्लिक करे। "
					+ linkOrderSMS;
			smsBean.setSmsText(msg);
			smsBean.setTemplateid("1007135669758415415");

			getSmsService().sendSingleUnicodeSMS(smsBean);

		} catch (SUPBusinessException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void genrateSellerOtp(String mobileNumber, String otp) throws SUPBusinessException {
		String[] params = { otp };
		String message = SUPUtil.getMessage(Constants.NOTIFICATION_FILE, SELLER_SMS_MOBILE_VERFICATION_OTP, params);

		SMSBean smsBean = new SMSBean();
		smsBean.setMobileNumber(mobileNumber);
		smsBean.setSmsText(message);
		smsBean.setTemplateid("1007229325536158415");

		Notification notification = new Notification();
		notification.setMessage(message);
		notification.setTemplateId("1007229325536158415");
		notification.setMobileNo(mobileNumber);
		notification.setScheduleDate(new Date());
		notification.setType("SMS");
		notification.setSendDate(new Date());

		try {
			getSmsService().sendSingleUnicodeSMS(smsBean);
			notification.setStatus("Success");
		} catch (Exception e) {
			notification.setStatus("Fail");
		}
		notificationRepository.save(notification);
	} 

	@Override
	public void sendUnicodePurchaseRequirementSMS(String mobileNo, String text, String templateId) {
		try {
			SMSBean smsBean = new SMSBean();
			smsBean.setSmsText(text);
			smsBean.setTemplateid(templateId);
			smsBean.setMobileNumber(mobileNo);
			getSmsService().sendSingleUnicodeSMS(smsBean);
		} catch (SUPBusinessException e) {
			e.printStackTrace();
		}
	}

}
