package com.mapit.sup.service.impl;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.StringUtils;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.mapit.sup.bean.DemographyBean;
import com.mapit.sup.bean.DemographyTypeBean;
import com.mapit.sup.bean.DepartmentBean;
import com.mapit.sup.bean.IndexData;
import com.mapit.sup.bean.OfficeBean;
import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.bean.RoleBean;
import com.mapit.sup.bean.SRLMBankDetailsBean;
import com.mapit.sup.bean.SchoolSessionMasterMshikshaBean;
import com.mapit.sup.bean.ShgBean;
import com.mapit.sup.bean.SrlmShgBean;
import com.mapit.sup.bean.SubDepartmentBean;
import com.mapit.sup.bean.UserDepartmentBean;
import com.mapit.sup.bean.WcdBankBean;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.custom.CommonData;
import com.mapit.sup.dao.CommonDAO;
import com.mapit.sup.dao.SchoolMasterDAO;
import com.mapit.sup.entity.DraftOrderCount;
/*import com.mapit.sup.entity.InitiateDraftOrderFile;
import com.mapit.sup.entity.MstColor; */
import com.mapit.sup.entity.OrderCount;
import com.mapit.sup.entity.OtpGeneration;
import com.mapit.sup.entity.Role;
/*import com.mapit.sup.entity.SBIFileMaster;
*/import com.mapit.sup.entity.SRLMBankDetails;
/*import com.mapit.sup.entity.SULMBankBranchDetails;*/
/*import com.mapit.sup.entity.SULMBankMaster;*/
import com.mapit.sup.entity.SchoolSessionMasterConfig;
import com.mapit.sup.entity.SrlmSHG;
/*import com.mapit.sup.entity.UniformSizeMaster;*/
import com.mapit.sup.entity.UserDepartment;
import com.mapit.sup.entity.UsernameCount;
import com.mapit.sup.entity.Users;
import com.mapit.sup.entity.WcdBank;
import com.mapit.sup.exception.SUPBusinessException;
import com.mapit.sup.json.DemoGraphyJson;
import com.mapit.sup.repository.DemographyRepository;
import com.mapit.sup.repository.DesignationRepository;
import com.mapit.sup.repository.DraftOrderCountRepository;
/*import com.mapit.sup.repository.InitiateDraftOrderFileRepository;
import com.mapit.sup.repository.MstColorRepository; */
import com.mapit.sup.repository.OfficeRepository;
import com.mapit.sup.repository.OrderCountRepository;
import com.mapit.sup.repository.OtpGenerationRepository;
import com.mapit.sup.repository.RoleRepository;
/*import com.mapit.sup.repository.SBIFileMasterRepository;
*/import com.mapit.sup.repository.SRLMBankDetailsRepository;
import com.mapit.sup.repository.SchoolSessionMasterConfigRepository;
import com.mapit.sup.repository.SrlmSHGRepository;
/*import com.mapit.sup.repository.UniformSizeMasterRepository;*/
import com.mapit.sup.repository.UserDepartmentRepository;
import com.mapit.sup.repository.UserRepository;
import com.mapit.sup.repository.UsernameCountRepository;
import com.mapit.sup.repository.WcdBankRepository;
import com.mapit.sup.service.CommonService;
import com.mapit.sup.service.ConvertService;
import com.mapit.sup.service.DashBordService;
import com.mapit.sup.service.DemographyService;
import com.mapit.sup.service.DemographyTypeService;
import com.mapit.sup.service.DepartmentService;
import com.mapit.sup.service.NotificationService;
import com.mapit.sup.service.SubDepartmentService;
import com.mapit.sup.service.UserService;
import com.mapit.sup.trade.bean.ActivityCategoryBean;
import com.mapit.sup.trade.bean.ActivityListBean;
import com.mapit.sup.trade.bean.ActivitySubCategorybean;
import com.mapit.sup.trade.bean.CustomerBean;
import com.mapit.sup.trade.entity.ActivityCategory;
import com.mapit.sup.trade.entity.ActivityListEntity;
import com.mapit.sup.trade.entity.ActivitySubCategory;
import com.mapit.sup.trade.entity.ProductSupplierMapping;
import com.mapit.sup.trade.enums.SmsEvent;
import com.mapit.sup.trade.enums.WhatsappEvent;
import com.mapit.sup.trade.repository.ActivityCategoryRepository;
import com.mapit.sup.trade.repository.ActivityListRepository;
import com.mapit.sup.trade.repository.ActivitySubCategoryRepository;
import com.mapit.sup.trade.repository.CategoryRepository;
import com.mapit.sup.trade.repository.CustomerRepository;
import com.mapit.sup.trade.repository.SellerRepository;
import com.mapit.sup.trade.repository.SupplierProductMappingRepository;
import com.mapit.sup.trade.service.ReportService;
import com.mapit.sup.trade.service.SendSmsMessageNotifications;
import com.mapit.sup.trade.service.SendWhatsappMessageNotifications;
import com.mapit.sup.util.CertificateUtil;
import com.mapit.sup.util.LoggedInUserDetailsUtill;
import com.mapit.sup.util.SHAHashingUtil;
import com.mapit.sup.util.SUPUtil;
import com.mapit.sup.util.StringToPdfConvertor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class CommonServiceImpl implements CommonService {

	public static final Logger logger = LoggerFactory.getLogger(CommonServiceImpl.class);
	@Autowired
	DemographyService demographyService;
	@Autowired
	OrderCountRepository orderCountRepository;
	@Autowired
	DraftOrderCountRepository draftOrderCountRepository;
	
	@Autowired
	@Lazy
	DemographyTypeService demographyTypeService;
	
	@Autowired
	SRLMBankDetailsRepository srlmBankDetailsRepository;
	/*
	 * @Autowired MstColorRepository mstColorRepository;
	 */
	@Autowired
	ConvertService convertService;
	
	@Autowired
	private SendWhatsappMessageNotifications sendWhatsappMessageNotifications;

	@Autowired
	private SendSmsMessageNotifications sendSmsMessageNotifications;

	/*
	 * @Autowired SchoolUniformColorRepository schoolUniformColorRepository;
	 */
	/*
	 * @Autowired SchoolUniformOrderRepository schoolUniformOrderRepository;
	 */

	/*
	 * @Autowired SBIFileMasterRepository sbiFileMasterRepository;
	 */
	@Autowired
	UserRepository userRepository;
	@Autowired
	UserDepartmentRepository userDepartmentRepository;
	@Autowired
	OtpGenerationRepository otpGenerationRepository;

	@Autowired
	DepartmentService departmentService;
	@Autowired
	DemographyRepository demographyRepository;
	@Autowired
	private UserService userService;
	
	@Autowired
	RoleRepository roleRepository;

	/*
	 * @Autowired UniformSizeMasterRepository uniformSizeMasterRepository;
	 */

	@Autowired
	SubDepartmentService subDepartmentService;
	@Autowired
	NotificationService notificationService;

	@Autowired
	DesignationRepository designationRepository;

	/*
	 * @Autowired SULMMasterBankRepository sulmBankMasterRepository;
	 */

	@Autowired
	WcdBankRepository wcdBankRepository;
	@Autowired
	OfficeRepository officeRepository;

	/*
	 * @Autowired SulmShgRepository sulmShgRepository;
	 */
	/*
	 * @Autowired WchSHGRepository wchSHGRepository;
	 */
	@Autowired
	SrlmSHGRepository srlmShgRepository;

	@Autowired
	CommonDAO commonDAO;

	@Autowired
	SchoolMasterDAO schoolMasterDAO;

	@Autowired
	UsernameCountRepository usernameCountRepository;

	/*
	 * @Autowired SULMMasterBankRepository sulmMasterBankRepository;
	 */
	/*
	 * @Autowired SULMBankDetailsRepository sulmBankDetailsRepository;
	 */
	@Autowired
	SchoolSessionMasterConfigRepository schoolSessionMasterConfigRepository;

	/*
	 * @Autowired SchoolSessionDetailConfigRepository
	 * schoolSessionDetailConfigRepository;
	 */

	@Autowired
	@Lazy
	DashBordService dashBordService;

	@Autowired
	ReportService reportService;

	@Autowired
	private CustomerRepository customerRepository;

	@Autowired
	private SellerRepository sellerRepository;
	
	@Autowired
	private ModelMapper modelMapper;

	@Autowired
	private SupplierProductMappingRepository supplierProductMappingRepository;

	@Autowired
	CategoryRepository categoryRepository;
	@Autowired
	ActivityCategoryRepository activityCategoryRepository;
	@Autowired
	ActivitySubCategoryRepository activitySubCategoryRepository;
	@Autowired
	ActivityListRepository activityListRepository;
	 
	/*
	 * @Autowired InitiateDraftOrderFileRepository initiateDraftOrderFileRepository;
	 */

	@Value("${sms.staging.flag}")
	private String smsStagingFlag;

	@Value("${document.upload.productImages}")
	private String productImagePath;

	@Value("${document.upload.categoryImages}")
	private String categoryImagePath;

	@Value("${document.upload.productImagesNA}")
	private String productImagePathNA;

	@Value("${document.declaration.root}")
	private String documentsDeclarationPath;

	@Value("${document.signeddeclaration.root}")
	private String documentsSignedDeclarationPath;

	@Value("${document.draft.order.root}")
	private String documentDraftOrderPath;

	@Override
	public void updateDemography() {

		try {
			List<DemographyBean> listDemographyBean = demographyService.getAllDemography();
			CommonData.getInstance().listDemographyBean = listDemographyBean;
			for (DemographyBean db : listDemographyBean) {
				CommonData.getInstance().demography.put(db.getDemoGraphyId(), db);
//				CommonData.getInstance().listDemographyBean.add(db);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public ProfileBean getLoggedInUserDetails(User sessionUser, HttpServletRequest request) {

		ProfileBean profileData = LoggedInUserDetailsUtill.getLoggedInUserSession(request);
		// String certificate =
		// "MIIFdjCCBF6gAwIBAgIEAPV6iDANBgkqhkiG9w0BAQsFADCBjjELMAkGA1UEBhMCSU4xKjAoBgNVBAoTIWVNdWRocmEgQ29uc3VtZXIgU2VydmljZXMgTGltaXRlZDEdMBsGA1UECxMUQ2VydGlmeWluZyBBdXRob3JpdHkxNDAyBgNVBAMTK2UtTXVkaHJhIFN1YiBDQSBmb3IgQ2xhc3MgMiBJbmRpdmlkdWFsIDIwMTQwHhcNMTgxMjI3MTAwMzAyWhcNMjAxMjI2MTAwMzAyWjCBqjELMAkGA1UEBhMCSU4xETAPBgNVBAoTCFBlcnNvbmFsMQ8wDQYDVQQREwY0NDAwMTgxFDASBgNVBAgTC01BSEFSQVNIVFJBMUkwRwYDVQQFE0A1MWExYWNiMzY0MDhjOWIzNTE1NDBhMzM1Y2Y2MzEyNzBiMzBhOTdhZjM3MTQ4MDZhMmViOWQ4MGYyODM1MTdhMRYwFAYDVQQDEw1JTVRJWUFaIEFITUVEMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAuvefMcoKnfSNNqa8RUBUslt6u+m8fJldDCy6QJmReOPF8Vs8j/m7IHq0SSRPnEcGzZ6mAsfbKfTrH0o8EGd1ZSoa/+o4FGtS7F2ZuX+RUUBOzU+0evQZBK16rHMk79f/XBdd13APuq8U9YqLV5GFWa1SiSvZeopUON5hxY3O2ldZsCNb1nCDpb5lb/y1yNNm1sBy9vzM0hqgkK/uJPtRDUtjCkB9+T394mMLS9tx9FoHBBYdxohNhh61WXZOYdxumTI1l/vJkI+NeFNFmmr1cOVSMFwtYVg436uyoNU+knma+mEhRi9fhHnM+5QXSxiErvEB5Z2lO9w6rBcaxNgqmQIDAQABo4IBvDCCAbgwEwYDVR0jBAwwCoAITmimet9xVtwwHQYDVR0OBBYEFGoU5SqunWWfSpMvB8c1DI1bRF9mMA4GA1UdDwEB/wQEAwIGwDAdBgNVHSUEFjAUBggrBgEFBQcDBAYIKwYBBQUHAwIwgYwGA1UdIASBhDCBgTAtBgZggmRkAgIwIzAhBggrBgEFBQcCAjAVGhNDbGFzcyAyIENlcnRpZmljYXRlMFAGB2CCZGQBCAIwRTBDBggrBgEFBQcCARY3aHR0cDovL3d3dy5lLW11ZGhyYS5jb20vcmVwb3NpdG9yeS9jcHMvZS1NdWRocmFfQ1BTLnBkZjB7BggrBgEFBQcBAQRvMG0wJAYIKwYBBQUHMAGGGGh0dHA6Ly9vY3NwLmUtbXVkaHJhLmNvbTBFBggrBgEFBQcwAoY5aHR0cDovL3d3dy5lLW11ZGhyYS5jb20vcmVwb3NpdG9yeS9jYWNlcnRzL0MySVNDQTIwMTQuY3J0MEcGA1UdHwRAMD4wPKA6oDiGNmh0dHA6Ly93d3cuZS1tdWRocmEuY29tL3JlcG9zaXRvcnkvY3Jscy9DMklTQ0EyMDE0LmNybDANBgkqhkiG9w0BAQsFAAOCAQEAjjk+Oi8TKmL9aFasoqJZfkrOI8JPjlV2ywY38dHe63ELBF1Vk5a0hRRGwSLs7401Dxy2RrSlldKUHwcVA4kqGmv1VsLntan4RFJCxqu2AmsoCPNkHJqw7s6jKI4HVDo7yGl+Rdf4RHbyhQ2H5c2+POHHK+QWhkfhfs3vR3AQ7wQFnUiW+iB2stz/Cf765yKHbvUlgLQ3MEOkcDujBAXa7r0kAwCI8LBJKntUTolF0prrmJ2qwB5LA4gW4b6KxAOKJfQ4ZT6qfNWg5c6CeJWxBEoe9OlO625UhLiIt/g+ET6fwXY40QQ1pHADkS7VWn28y71XY9QB+u3+LIjU5oQoyQ==";
		// ProfileBean profileData =null;

		if (null == profileData) {
			profileData = new ProfileBean();
			String username = sessionUser.getUsername();
			String roleName = sessionUser.getAuthorities().toString();
			Users user = userRepository.findByUsernameAndStatus(username, Constants.STATUS_ACTIVE);
			//if (roleName.contains(Constants.ROLE_DEPARTMENT) || roleName.contains(Constants.ROLE_WAREHOUSE)) {
			if (roleName.contains(Constants.ROLE_DEPARTMENT) || roleName.contains(Constants.ROLE_WAREHOUSE)|| roleName.contains(Constants.ROLE_RURALMART)){
				UserDepartment userDepartmentEntity = userDepartmentRepository.findByUserId(user.getId());
				if (userDepartmentEntity != null) {
					UserDepartmentBean userDepartmentBean = convertService
							.convertUserDepartmentEntityToBean(userDepartmentEntity);
					profileData.setUserDepartment(userDepartmentBean);
					profileData.setOffice(userDepartmentBean.getOffice());
					profileData.setDesignation(userDepartmentBean.getDesignation());
					profileData.setDeclaration(userDepartmentBean.getDeclaration());
					if (profileData.getOffice().getSubDepartment().getSubDepartmentCode()
							.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)
							|| profileData.getOffice().getSubDepartment().getSubDepartmentCode()
									.equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) {
						profileData.setIsUrban(Constants.N);
					} else if (profileData.getOffice().getSubDepartment().getSubDepartmentCode()
							.equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) {
						profileData.setIsUrban(Constants.Y);
					}

				}
			} else if (roleName.contains(Constants.ROLE_CUSTOMER)) {
				profileData.setCustomerBean(modelMapper.map(customerRepository.findByUsers(user), CustomerBean.class));
			
			} else if (roleName.contains(Constants.ROLE_SHG)) { //TODO - to be tested
				
				//profileData.setShgBean(modelMapper.map(sellerRepository.findByShgGroupCode(user), ShgBean.class));
				/*String clean = username.trim().replaceFirst("^!", "");
			    String number = clean.replaceAll("\\D", "");  
			    
			    profileData.setShgBean(modelMapper.map(sellerRepository.findByShgGroupCode(number), ShgBean.class));
			    logger.info(number);*/
				 String clean = username.trim().replaceFirst("^!", "");
				    String number = clean.replaceAll("\\D", "");

				    SrlmSHG shgEntity = sellerRepository.findByShgGroupCode(number);

				    ModelMapper localMapper = new ModelMapper();

				    localMapper.typeMap(SrlmSHG.class, SrlmShgBean.class)
				        .addMappings(mapper -> {
				            mapper.skip(SrlmShgBean::setGroupFormationDate);
				        });

				    SrlmShgBean srlmBean = localMapper.map(shgEntity, SrlmShgBean.class);

				    ShgBean shgBean = new ShgBean();
				    shgBean.setSrlm(srlmBean);

				    profileData.setShgBean(shgBean);
				
			}
			
			profileData.setUser(convertService.userEntityToBean(user));
//			LoggedInUserDetailsUtill.setLoggedInUserSession(request, profileData);
		}
		return profileData;
	}

	@Override
	public IndexData fechIndexData() {
		IndexData indexdata = new IndexData();
		String columnNames = "srlm_total_shg,sulm_total_shg,wcd_total_shg";
		String sqlStatement = "SELECT COALESCE(SUM(srlm_total_shg), 0) AS srlm_total_shg,COALESCE(SUM(sulm_total_shg), 0) AS sulm_total_shg,COALESCE(SUM(wcd_total_shg), 0) AS wcd_total_shg FROM report_general_counts WHERE 1 ";
		List<Map<String, String>> rcData = commonDAO.getTableDataBySqlAndColumnNames(sqlStatement, columnNames);

		Map<String, String> returnMapObj = rcData.get(0);
		if (returnMapObj.containsKey("srlm_total_shg")) {
			indexdata.setSrlmRegisteredSHG(Long.parseLong(returnMapObj.get("srlm_total_shg")));
		}
		if (returnMapObj.containsKey("sulm_total_shg")) {
			indexdata.setSulmRegisteredSHG(Long.parseLong(returnMapObj.get("sulm_total_shg")));
		}
		if (returnMapObj.containsKey("wcd_total_shg")) {
			indexdata.setWcdRegisteredSHG(Long.parseLong(returnMapObj.get("wcd_total_shg")));
		}
		return indexdata;
	}

	@Override
	public String editProfile(ProfileBean profileBean, String userName, String roleName) {
		System.out.println(profileBean.toString());
		Users user = userRepository.findByUsernameAndStatus(userName, Constants.STATUS_ACTIVE);
		if (!profileBean.getUser().getMobileNo().equalsIgnoreCase(user.getMobileNo())) {
			Users userExits = userService.findByUserNameOrMobileNo(profileBean.getUser().getMobileNo(),
					profileBean.getUser().getMobileNo());
			if (userExits != null) {
				return "Mobile No. already exists";
			}
		}

		if (roleName.contains(Constants.ROLE_DEPARTMENT) || roleName.contains(Constants.ROLE_WAREHOUSE)) {
			UserDepartment userDepartmentEntity = userDepartmentRepository.findByUserId(user.getId());
			if (userDepartmentEntity != null) {
				// toDo Department Field Update
				userDepartmentEntity.setDesignation(profileBean.getDesignation());
				userDepartmentEntity.setCertificate(profileBean.getUserDepartment().getCertificate());
				userDepartmentRepository.save(userDepartmentEntity);
			}
		}

		user.setName(profileBean.getUser().getName());
		user.setMobileNo(profileBean.getUser().getMobileNo());

		if (profileBean.getUser().getEmailId() != null)
			user.setEmailId(profileBean.getUser().getEmailId());
		userRepository.save(user);

	
        
        // 🔹 WhatsApp notification
        String mobileNo = user.getMobileNo();
        String name = user.getName();

        logger.info(
            "sendWhatsappMessage CALLED | event={} | mobile={} | vars={}",
            WhatsappEvent.Change_Profile,
            mobileNo,
            Arrays.asList(name)
        );

        sendWhatsappMessageNotifications.sendWhatsappMessage(
            WhatsappEvent.Change_Profile,
            "en",
            mobileNo,
            Arrays.asList(name)
        );

        sendSmsMessageNotifications.sendSmsMessage(
            SmsEvent.CHANGE_PROFILE,
            "en",
            mobileNo,
            Arrays.asList(name != null ? name : "")
        );
		
		return null;
	}

	@Override
	public void updateDemographyType() {
		try {
			List<DemographyTypeBean> listDemographyBeanType = demographyTypeService.getAllDemographyType();
			CommonData.getInstance().listDemographyTypeBean = listDemographyBeanType;
			for (DemographyTypeBean db : listDemographyBeanType) {
				CommonData.getInstance().demographyType.put(db.getDemograpgyTypeId(), db);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<DemographyBean> getDemography() {
		return CommonData.getInstance().listDemographyBean;
	}

	@Override
	public Integer getOtpBySHGCode(String mobileNo) {
		Integer otp = null;
		OtpGeneration otpGeneration = otpGenerationRepository.findByEmailIdMobileNo(mobileNo);
		if (null != otpGeneration) {
			otp = otpGeneration.getOtp();
		}
		return otp;
	}

	@Override
	public String validateMobileOtp(String mobileNo, String otp) {
		if (mobileNo == null || mobileNo.trim().isEmpty() || otp == null || otp.trim().isEmpty()) {
			return "OTP not generated for this mobile number.";
		}
		OtpGeneration otpFromDb = otpGenerationRepository.findByEmailIdMobileNo(mobileNo.trim());
		if (otpFromDb == null || otpFromDb.getOtp() == null || otpFromDb.getCreatedDate() == null) {
			return "OTP not generated for this mobile number.";
		}
		long diffMinutes = (new Date().getTime() - otpFromDb.getCreatedDate().getTime()) / (1000 * 60);
		if (diffMinutes > Constants.OTP_EXPIRY_MINUTES) {
			return "OTP has expired. Please generate a new one.";
		}
		if (!otpFromDb.getOtp().toString().equals(otp.trim())) {
			return "Invalid OTP. Please check and try again.";
		}
		return null;
	}

	/*
	 * @Override public void generateAndSendOTPMobile(String mobileNo) throws
	 * SUPBusinessException {
	 * 
	 * // String randomPassword = RandomStringUtils.randomAlphanumeric(6); char[] ch
	 * = { '1', '2', '3', '4', '5', '6', '7', '8', '9' }; String otp =
	 * RandomStringUtils.random(6, 0, ch.length, false, false, ch);
	 * 
	 * String testFlag = smsStagingFlag;
	 * 
	 * if (StringUtils.isNotBlank(testFlag) && StringUtils.equals(testFlag,
	 * Constants.TRUE.toString())) { saveOrUpdateOtp(mobileNo, 111); } else {
	 * saveOrUpdateOtp(mobileNo, Integer.parseInt(otp)); }
	 * 
	 * new Thread(() -> { try {
	 * notificationService.sendOtpNotificationMobileNo(mobileNo, otp); } catch
	 * (Exception e) {
	 * 
	 * } }).start(); // return null; }
	 */
	
	@Override
	public void generateAndSendOTPMobile(String mobileNo) throws SUPBusinessException {
		generateAndSendOTPMobile(mobileNo, SmsEvent.OTP);
	}

	@Override
	public void generateAndSendOTPMobile(String mobileNo, SmsEvent event) throws SUPBusinessException {

	    char[] ch = { '1','2','3','4','5','6','7','8','9' };
	    String otp = RandomStringUtils.random(6, 0, ch.length, false, false, ch);

	    String testFlag = smsStagingFlag;
	    final String otpToSend;

	    if (StringUtils.isNotBlank(testFlag) && StringUtils.equals(testFlag, Constants.TRUE.toString())) {
	        saveOrUpdateOtp(mobileNo, 111);
	        otpToSend = "111";
	    } else {
	        saveOrUpdateOtp(mobileNo, Integer.parseInt(otp));
	        otpToSend = otp;
	    }

	    SmsEvent smsEvent = event != null ? event : SmsEvent.OTP;
	    try {
	        sendSmsMessageNotifications.sendSmsMessage(
	                smsEvent, "en", mobileNo, List.of(otpToSend));
	    } catch (Exception e) {
	    }
	}

	//*************************sendotp and return otp*********************************
	@Override
	public String generateAndSendOTPMobileNumber(String mobileNo) throws SUPBusinessException {
		return generateAndSendOTPMobileNumber(mobileNo, SmsEvent.OTP);
	}

	@Override
	public String generateAndSendOTPMobileNumber(String mobileNo, SmsEvent event) throws SUPBusinessException {

	    char[] ch = { '1','2','3','4','5','6','7','8','9' };
	    String otp = RandomStringUtils.random(4, 0, ch.length, false, false, ch);

	    String testFlag = smsStagingFlag;
	    final String otpToSend;

	    if (StringUtils.isNotBlank(testFlag) 
	            && StringUtils.equals(testFlag, Constants.TRUE.toString())) {
	        saveOrUpdateOtp(mobileNo, 1804);
	        otpToSend = "1804";
	    } else {
	        saveOrUpdateOtp(mobileNo, Integer.parseInt(otp));
	        otpToSend = otp;
	    }

//	    SmsEvent smsEvent = event != null ? event : SmsEvent.OTP;
	    SmsEvent smsEvent = event != null ? event : SmsEvent.LOGIN_OTP;// login with otp 
	    
	    try {
	        sendSmsMessageNotifications.sendSmsMessage(
	                smsEvent, "en", mobileNo, List.of(otpToSend));
	    } catch (Exception e) {
	        // log error
	    }

	    return otpToSend;
	}

	
	//*********************user registration success sms*******************************
	@Override
	public void customerRegistrationSuccessSMS(String mobileNo, String userName) {

			try {
				sendSmsMessageNotifications.sendSmsMessage(
						SmsEvent.USER_REGISTRATION_SUCCESSFUL, "en", mobileNo, List.of(userName));
			} catch (Exception e) {

			}
		
	}
//*********************************************************************************
	//*********************Order confirmation success SMS*******************************
		@Override
		public void customerOrderConfirmationSuccessSMS(String mobileNo, String userName, String orderId) {

				try {
					sendSmsMessageNotifications.sendSmsMessage(
							SmsEvent.ORDER_PLACED, "en", mobileNo, List.of(userName, orderId));
				} catch (Exception e) {

				}
			
		}
	//*********************************************************************************	
//*********************Order confirmation success SMS*******************************
		@Override
		public void customerOrderFullCancellationSMS(String mobileNo, String userName, String orderId) {

				try {
					sendSmsMessageNotifications.sendSmsMessage(
							SmsEvent.ORDER_CANCELLED, "en", mobileNo, List.of(userName, orderId));
				} catch (Exception e) {

				}
					
		}
	//*********************************************************************************	

	public void saveOrUpdateOtp(String emailIdOrMobileNo, Integer otp) {
		if (emailIdOrMobileNo == null || emailIdOrMobileNo.trim().isEmpty() || otp == null) {
			return;
		}
		// Atomic upsert so two overlapping Send OTP calls cannot hit the PK duplicate.
		otpGenerationRepository.upsertOtp(emailIdOrMobileNo.trim(), otp, new Date());
	}

	@Override
	public void updateCache() {
		updateDemographyType();
//		updateUniformSize();
		updateDemography();
		updateDepartmentBean();
		updateSubDepartmentBean();
//		updateMstOrderStatus();
//		updateIntermediatePaymentStatus();
//		updateMstFileStatus();
//		updateMstCerificateSignStatus();
//		updateMstUniformColor(null); //
//		updatePrimaryMstUniformColor();
	}

	@Override
	public void updateDepartmentBean() {
		try {
			List<DepartmentBean> listDepartmentBean = departmentService.getAllDpartment();
			CommonData.getInstance().listDepartmentBean = listDepartmentBean;
			for (DepartmentBean db : listDepartmentBean) {
				CommonData.getInstance().departmentBean.put(db.getDepartmentId(), db);
				// CommonData.getInstance().listDepartmentBean.add(db);
			}
			System.out.println("All Department Size" + CommonData.getInstance().departmentBean.size());
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Override
	public void updateSubDepartmentBean() {
		try {
			List<SubDepartmentBean> listSubDepartmentBean = subDepartmentService.getAllSubDpartment();
			CommonData.getInstance().listSubDepartmentBean = listSubDepartmentBean;
			for (SubDepartmentBean db : listSubDepartmentBean) {
				CommonData.getInstance().subDepartmentBean.put(db.getDepartment().getDepartmentId(), db);

			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	/*
	 * @Override public void updateDesignationBean() { List<Designation>
	 * listDesignation = designationRepository.findAll(); for (Designation
	 * designation : listDesignation) {
	 * CommonData.getInstance().designationBean.put(designation.getDesignationId(),
	 * convertService.designationEntityToBean(designation));
	 * CommonData.getInstance().listDesignationBean.add(convertService.
	 * designationEntityToBean(designation)); }
	 *
	 * }
	 */// @Override
//	public List<String> fetchBanks() {
//
//		try {
//			List<String> list = bankRepository.findDistinctBankNames();
//
//			return list;
//		} catch (Exception e) {
//			logger.error("An exception occurred inside fetchBanks method", e);
//			return null;
//		}
//	}
//
//	@Override
//	public List<BankBean> fetchBankIFSCCODE() {
//		// TODO Auto-generated method stub
//		return null;
//	}

	@Override
	public List<OfficeBean> getofficeByDemographyAndDepartment(Long demoGraphyId, Long subDepartmentId) {
		List<OfficeBean> beanList = new ArrayList<>();
		beanList = commonDAO.getOfficeByDemographyAndSunDepartment(demoGraphyId, subDepartmentId);
		return beanList;
	}

	/*
	 * 
	 * @Override public SRLMBankDetailsBean fetchIfscByBranch(Long id) {
	 * 
	 * try {
	 * 
	 * SRLMBankDetails entity =
	 * srlmBankDetailsRepository.findByBranchCode(id.toString());
	 * SRLMBankDetailsBean bean=new SRLMBankDetailsBean();
	 * 
	 * bean.setIfscCode(entity.getIfscCode()); return bean;
	 * 
	 * 
	 * 
	 * } catch (Exception e) { logger.error("An exception occurred.", e); return
	 * null; } }
	 */

	@Override
	public List<SRLMBankDetailsBean> fetchSRLMBank() {
		try {

			List<SRLMBankDetails> list = srlmBankDetailsRepository.findAll();
			Set<String> bankCode = new HashSet<>();
			List<SRLMBankDetails> distinctBankCode = list.stream().filter(e -> bankCode.add(e.getBankCode()))
					.collect(Collectors.toList());

			List<SRLMBankDetailsBean> bankList = new ArrayList<>();
			for (SRLMBankDetails bank : distinctBankCode) {
				bankList.add(convertService.convertBankEntityToBean(bank));
			}
//			List<SRLMBankDetailsBean> branchList = new ArrayList<>();
//			for(SRLMBankDetails branch : list){
//				branchList.add(convertService.convertBankEntityToBean(branch));
//			}
			// bean.setBankList(bankList);
			// bean.setBranchList(branchList);
			return bankList;
		} catch (Exception e) {
			logger.error("An exception occurred.", e);
			return null;
		}
	}

	/*
	 * @Override public String updateRequestData(String process) { //
	 * List<UserDepartment> entityList= userDepartmentRepository.findAll();
	 * 
	 * try { if (process.equalsIgnoreCase("dashboard")) {
	 * dashBordService.generateMatrixReport(1L); reportService.MpMartMatrixReport();
	 * } else if (process.equalsIgnoreCase("smstest")) {
	 * 
	 * // notificationService.sendPasswordResetNotification(emailId, mobileNumber,
	 * // password, userId);
	 * 
	 * // notificationService.sendPasswordResetNotification("", "9818006242", //
	 * "shailendra", "pawar"); }
	 * 
	 * 
	 * List<Office> entityList= officeRepository.findAll(); for (Office entity :
	 * entityList) { LocationBean location =
	 * SUPUtil.getLocationParentDemography(entity.getDemographyId());
	 * 
	 * if(location.getState()!=null) {
	 * entity.setStateDemographyId(location.getState().getDemoGraphyId()); }
	 * 
	 * if(location.getDistrict()!=null ) {
	 * entity.setDistrictDemographyId(location.getDistrict().getDemoGraphyId()); }
	 * if(location.getBlock()!=null ) {
	 * entity.setBlockDemographyId(location.getBlock().getDemoGraphyId()); }
	 * if(location.getLocalBody()!=null ) {
	 * entity.setLocalbodyDemographyId(location.getLocalBody().getDemoGraphyId()); }
	 * if(location.getEducationBlock()!=null ) {
	 * entity.setEducationblockDemographyId(location.getEducationBlock().
	 * getDemoGraphyId()); } officeRepository.save(entity); }
	 * 
	 *//********************** Resset Password **********************************/

	/*
	 * List<Users> userEntity = null;// userRepository.getUsersPasssowrdSet(); if
	 * (userEntity != null) for (Users entity : userEntity) {
	 * 
	 * 
	 * ProfileBean userProfileBean =null; String password =
	 * entity.getVerificationRandomString(); UserDepartment userDepartmentEntity =
	 * userDepartmentRepository.findByUserId(entity.getId());
	 * 
	 * if (userDepartmentEntity != null && entity.getMobileNo()!=null) {
	 * UserDepartmentBean userDepartmentBean =
	 * convertService.convertUserDepartmentEntityToBean(userDepartmentEntity);
	 * notificationService.sendDepartmentUserRegistrationNotification(
	 * userProfileBean,entity,userDepartmentBean, password); }
	 * 
	 * 
	 * String password1 = SHAHashingUtil.generatePassword(); PasswordEncoder
	 * passwordEncoder = new BCryptPasswordEncoder(); String encodedPassword =
	 * passwordEncoder.encode(SHAHashingUtil.encryptPassword(password1));
	 * entity.setPassword(encodedPassword);
	 * entity.setVerificationRandomString(password1); entity =
	 * userRepository.save(entity);
	 * 
	 * }
	 * 
	 */
	/*
	 * @Override public void updateUniformSize() { List<UniformSizeMaster>
	 * uniformSizeMaster = uniformSizeMasterRepository.findAll(); for(
	 * UniformSizeMaster uniformSize:uniformSizeMaster) {
	 * CommonData.getInstance().uniformSizeMaster.put(uniformSize.getId(),
	 * convertService.convertUniformSizeMasterDetailsEntityToBean(uniformSize));
	 * 
	 * }
	 * 
	 * }
	 */

	/*
	 * @Override public OrderDetailsTestBean fetchOrderDetails(OrderDetailsTestBean
	 * bean) { if(bean.getTrackBy().equals("orderid")) {
	 * System.out.println("searched by orderby"); }
	 * if(bean.getTrackBy().equals("shgcode")) {
	 * System.out.println("searched by shgCode"); }
	 * if(bean.getTrackBy().equals("mobileno")) {
	 * System.out.println("searched by MobileNo"); } return bean; }
	 */
	@Override
	public String fetchOrderCode(Long sessionId) {

		try {
			Optional<OrderCount> o = orderCountRepository.findById(1L);
			OrderCount orderCount = null;
			String sessionName = null;
			if (sessionId != null) {
				Optional<SchoolSessionMasterConfig> schSsnMstConfig = schoolSessionMasterConfigRepository.findById(sessionId);

				if (schSsnMstConfig.isPresent() && StringUtils.isNotBlank(schSsnMstConfig.get().getName())) {
					sessionName = schSsnMstConfig.get().getName();
				}
			} else {
				return null;
			}

			if (o.isPresent()) {
				orderCount = new OrderCount(1L, 1L);
				orderCount = orderCountRepository.save(orderCount);
				long count = orderCount.getLastCount() + 1;
				orderCount.setLastCount(count);
				orderCountRepository.save(orderCount);
				return sessionName + "-" + count;
			}
			
			// String finanCialyear = SUPUtil.getFinancialYear();
			// return finanCialyear+"-"+count;
		

		} catch (Exception e) {
			// TODO: handle exception
		}
		return null;
	}

	@Override
	public String fetchDraftOrderCode(Long sessionId) {

		try {
			Optional<DraftOrderCount> o = draftOrderCountRepository.findById(1L);
			String sessionName = null;
			if (sessionId != null) {
				Optional<SchoolSessionMasterConfig> schSsnMstConfig = schoolSessionMasterConfigRepository.findById(sessionId);

				if (schSsnMstConfig.isPresent() && StringUtils.isNotBlank(schSsnMstConfig.get().getName())) {
					sessionName = schSsnMstConfig.get().getName();
				}
			}

			// String finanCialyear = SUPUtil.getFinancialYear();
			// return finanCialyear+"-"+count;
			if (sessionName != null) {
				if (o.isEmpty()) {
					DraftOrderCount orderCount = new DraftOrderCount(1L, 1L);
					orderCount = draftOrderCountRepository.save(orderCount);
					long count = orderCount.getLastCount() + 1;
					orderCount.setLastCount(count);
					draftOrderCountRepository.save(orderCount);
					return "Draft-" + sessionName + "-" + count;
				}
				
			} else {
				return null;
			}

		} catch (Exception e) {
			// TODO: handle exception
		}
		return null;
	}

/*	@Override
	public String fetchUserNameCount() {
		try {
			Optional<UsernameCount> o = usernameCountRepository.findById(1L);
			UsernameCount usernameC = new UsernameCount();
			
			List<UsernameCount> usernameCount =  o.isPresent() ? (List<UsernameCount>) o.get() : null;
			logger.info("user count", usernameCount);
			
			if (usernameCount == null || usernameCount.size() == 0) {
				usernameC.setId(1L);
				usernameC.setLastCount(1L);
				usernameC = usernameCountRepository.save(usernameC);
			} else {
				usernameC = usernameCount.get(0);
			}

			long count = usernameC.getLastCount() + 1;
			usernameC.setLastCount(count);
			usernameC = usernameCountRepository.save(usernameC);
			logger.info("username", usernameC);
			String finanCialyear = SUPUtil.getFinancialYear();
			logger.info("username", "" + usernameC.getLastCount());
			return "" + usernameC.getLastCount();

		} catch (Exception e) {
			// TODO: handle exception
		}
		return null;
	}*/
	
	@Override
	public String fetchUserNameCount() {
	    try {
	       
	        UsernameCount usernameC = usernameCountRepository.findById(1L)
	                .orElseGet(() -> {
	                    UsernameCount newCount = new UsernameCount();
	                    newCount.setId(1L);
	                    newCount.setLastCount(1L);
	                    return usernameCountRepository.save(newCount);
	                });

	        long count = usernameC.getLastCount() + 1;
	        usernameC.setLastCount(count);
	        usernameC = usernameCountRepository.save(usernameC);

	        logger.info("username count: {}", usernameC.getLastCount());
	        return "" + usernameC.getLastCount();

	    } catch (Exception e) {
	        logger.error("Error fetching username count", e); 
	    }
	    return null;
	}

	/*
	 * @Override public void updateIntermediatePaymentStatus() { try {
	 * 
	 * Map<Long,String> listIntermediatePaymentStatus =
	 * commonDAO.getIntermediatePaymentStatus();
	 * CommonData.getInstance().mstIntermediatePaymentStatus=
	 * listIntermediatePaymentStatus; } catch (Exception e) { e.printStackTrace(); }
	 * }
	 */

	/*
	 * @Override public void updateMstOrderStatus() { try {
	 * 
	 * Map<Long,String> listMstOrderStatus = commonDAO.getMstOrderStatus();
	 * CommonData.getInstance().mstOrderStatus=listMstOrderStatus; } catch
	 * (Exception e) { e.printStackTrace(); } }
	 */
	/*
	 * @Override public void updateMstUniformColor( String id) { try {
	 * 
	 * Map<Long,String> listMstUniformColor = commonDAO.getMstUniformColor(id);
	 * CommonData.getInstance().mstUnifromColor=listMstUniformColor; } catch
	 * (Exception e) { e.printStackTrace(); } }
	 */
//	@Override
//	public void updatePrimaryMstUniformColor() {
//		try {
//
//			Map<Long,String> listMstUniformColor = commonDAO.getMstPrimaryUniformColor();
//			CommonData.getInstance().mstPrimaryUnifromColor=listMstUniformColor;
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}

	@Override
	public Map<Long, String> getMstOrderList() {
		return CommonData.getInstance().mstOrderStatus;
	}

	/*
	 * @Override public List<MstColorBean> fetchUniformColor(String id) { //return
	 * CommonData.getInstance().mstUnifromColor;
	 * 
	 * try { //SRLMBankDetails bankCode1 =
	 * srlmBankDetailsRepository.findOne(bankCode); List<MstColor> list =
	 * mstColorRepository.findByType(Long.parseLong(id));
	 * 
	 * List<MstColorBean> beanList = new ArrayList<>(); for (MstColor type : list) {
	 * beanList.add(convertMstColorEntityToBean(type)); } return beanList; } catch
	 * (Exception e) { logger.error("An exception occurred.", e); return null; } }
	 */
	/*
	 * @Override public MstColorBean fetchUniformImageDesc(String id) { //return
	 * CommonData.getInstance().mstUnifromColor; MstColorBean bean = new
	 * MstColorBean(); try { //SRLMBankDetails bankCode1 =
	 * srlmBankDetailsRepository.findOne(bankCode); if(null != id &&
	 * NumberUtils.isNumber(id)) { MstColor list =
	 * mstColorRepository.findById(Long.parseLong(id));
	 * bean.setDescription(list.getDescription()); bean.setImage(list.getImage()); }
	 * } catch (Exception e) { logger.error("An exception occurred.", e); return
	 * null; } return bean; }
	 */
//	@Override
//	public Map<Long, String> fetchPrimaryUniformColor() {
//		return CommonData.getInstance().mstPrimaryUnifromColor;
//	}
	/*
	 * @Override public List<SULMBankMasterBean> fetchBanks() { try {
	 * List<SULMBankMaster> list =
	 * sulmBankMasterRepository.findByOrderByBankNameAsc();
	 * 
	 * List<SULMBankMasterBean> beanList = new ArrayList<>(); for (SULMBankMaster
	 * bank : list) { beanList.add(convertBankEntityToBean(bank)); } return
	 * beanList; } catch (Exception e) { logger.error("An exception occurred.", e);
	 * return null; } }
	 */

	@Override
	public List<String> fetchWcdBanks() {
		try {

			List<String> list = wcdBankRepository.findDistinctBankNames();

//			List<SRLMBankDetailsBean> branchList = new ArrayList<>();
//			for(SRLMBankDetails branch : list){
//				branchList.add(convertService.convertBankEntityToBean(branch));
//			}
			// bean.setBankList(bankList);
			// bean.setBranchList(branchList);
			return list;
		} catch (Exception e) {
			logger.error("An exception occurred.", e);
			return null;
		}
	}
	
	@Override
	public List<String> fetchBranchesByIfsc(String ifsc) {

	    try {

	        if (ifsc == null || ifsc.trim().isEmpty()) {
	            return new ArrayList<>();
	        }

	        return wcdBankRepository.findBranchNamesByIfsc(ifsc.trim().toUpperCase());

	    } catch (Exception e) {

	        logger.error("An exception occurred while fetching branch by IFSC.", e);

	        return new ArrayList<>();
	    }
	}

	@Override
	public DemoGraphyJson getDemoGraphyByTypeId(Long DemographyTypeId, DemographyBean demographyBean) {

		DemoGraphyJson json = new DemoGraphyJson();
		Long nextLevel = DemographyTypeId;
		DemographyTypeBean demographyTypeBean = CommonData.getInstance().demographyType.get(DemographyTypeId);
		Long typeId = demographyTypeBean.getDemograpgyTypeId();

		List<DemographyBean> resultGetTypeWiseList = CommonData.getInstance().listDemographyBean.stream()
				.filter(line -> (typeId == line.getDemoGraphyTypeId())).collect(Collectors.toList());

		// List<DemographyBean> result =resultGetTypeWiseList.stream()
		// .filter(line -> (true==SUPUtil.isDemographyChild(3l,line)
		// )).collect(Collectors.toList());

		json = new DemoGraphyJson();
		json.setStatus(true);
		json.setMessage("Data fetch successful");
		json.setAaData(resultGetTypeWiseList);
		json.setDemographyTypeBean(demographyTypeBean);

		return json;
	}

	@Override
	public DemoGraphyJson getLocalBodyByTypeIdDistrict(Long DemographyTypeId, DemographyBean demographyBean,
			Long districtId) {

		DemoGraphyJson json = new DemoGraphyJson();
		Long nextLevel = DemographyTypeId;
		DemographyTypeBean demographyTypeBean = CommonData.getInstance().demographyType.get(DemographyTypeId);
		Long typeId = demographyTypeBean.getDemograpgyTypeId();

		List<DemographyBean> resultGetTypeWiseList = CommonData.getInstance().listDemographyBean.stream()
				.filter(line -> (typeId == line.getDemoGraphyTypeId())).collect(Collectors.toList());

		List<DemographyBean> result = resultGetTypeWiseList.stream()
				.filter(line -> (true == SUPUtil.isDemographyChild(districtId, line))).collect(Collectors.toList());

		json = new DemoGraphyJson();
		json.setAaData(result);
		json.setDemographyTypeBean(demographyTypeBean);

		return json;
	}

	@Override
	public DemoGraphyJson getBlockByTypeIdDistrict(Long DemographyTypeId, DemographyBean demographyBean,
			Long districtId) {

		DemoGraphyJson json = new DemoGraphyJson();
		Long nextLevel = DemographyTypeId;
		DemographyTypeBean demographyTypeBean = CommonData.getInstance().demographyType.get(DemographyTypeId);
		Long typeId = demographyTypeBean.getDemograpgyTypeId();

		List<DemographyBean> resultGetTypeWiseList = CommonData.getInstance().listDemographyBean.stream()
				.filter(line -> (typeId == line.getDemoGraphyTypeId())).collect(Collectors.toList());

		List<DemographyBean> result = resultGetTypeWiseList.stream()
				.filter(line -> (true == SUPUtil.isDemographyChild(districtId, line))).collect(Collectors.toList());

		json = new DemoGraphyJson();
		json.setAaData(result);
		json.setDemographyTypeBean(demographyTypeBean);

		return json;
	}

	@Override
	public DemoGraphyJson getPanchayatByTypeIdBlock(Long DemographyTypeId, DemographyBean demographyBean,
			Long blockId) {

		DemoGraphyJson json = new DemoGraphyJson();
		Long nextLevel = DemographyTypeId;
		DemographyTypeBean demographyTypeBean = CommonData.getInstance().demographyType.get(DemographyTypeId);
		Long typeId = demographyTypeBean.getDemograpgyTypeId();

		List<DemographyBean> resultGetTypeWiseList = CommonData.getInstance().listDemographyBean.stream()
				.filter(line -> (typeId == line.getDemoGraphyTypeId())).collect(Collectors.toList());
		List<DemographyBean> result = new ArrayList<>();
//		     for(DemographyBean list : resultGetTypeWiseList ) {
//		    	 list.getParentDemoGraphyTypeId();
//		    	 if(true==SUPUtil.isDemographyChild(blockId,list)) {
//		    	 if(list.getParentDemoGraphyTypeId()==blockId) {
//		    		 result.add(list);
//		    	 }
//		    	 }
//		     }

		try {
			result = resultGetTypeWiseList.stream().filter(line -> (true == SUPUtil.isDemographyChild(blockId, line)))
					.collect(Collectors.toList());

		} catch (Exception e) {
			e.printStackTrace();
		}

		json = new DemoGraphyJson();
		json.setAaData(result);
		json.setDemographyTypeBean(demographyTypeBean);

		return json;
	}

	@Override
	public DemoGraphyJson getVillageByTypeIdPanchayat(Long DemographyTypeId, DemographyBean demographyBean,
			Long panchayatId) {

		DemoGraphyJson json = new DemoGraphyJson();
		Long nextLevel = DemographyTypeId;
		DemographyTypeBean demographyTypeBean = CommonData.getInstance().demographyType.get(DemographyTypeId);
		Long typeId = demographyTypeBean.getDemograpgyTypeId();

		List<DemographyBean> resultGetTypeWiseList = CommonData.getInstance().listDemographyBean.stream()
				.filter(line -> (typeId == line.getDemoGraphyTypeId())).collect(Collectors.toList());

		List<DemographyBean> result = resultGetTypeWiseList.stream()
				.filter(line -> (true == SUPUtil.isDemographyChild(panchayatId, line))).collect(Collectors.toList());

		json = new DemoGraphyJson();
		json.setAaData(result);
		json.setDemographyTypeBean(demographyTypeBean);

		return json;
	}

	/*
	 * private SULMBankMasterBean convertBankEntityToBean(SULMBankMaster entity) {
	 * 
	 * SULMBankMasterBean bean = new SULMBankMasterBean(); if (entity != null) {
	 * bean.setBankCode(entity.getBankCode());
	 * bean.setBankName(entity.getBankName()); } return bean; }
	 */
	private WcdBankBean convertWcdBankEntityToBean(WcdBank entity) {

		WcdBankBean bean = new WcdBankBean();
		if (entity != null) {
			bean.setBANK(entity.getBank());
			bean.setBRANCH(entity.getBRANCH());
			bean.setIFSC(entity.getIfsc());
		}
		return bean;
	}

	/*
	 * @Override public List<SULMBankBranchDetailsBean> fetchBranchByBank(Long
	 * bankCode) {
	 * 
	 * try { SULMBankMaster bankCode1 = sulmMasterBankRepository.findOne(bankCode);
	 * List<SULMBankBranchDetails> list =
	 * sulmBankDetailsRepository.findBySULMBankMasterOrderByBranchNameAsc(bankCode1)
	 * ;
	 * 
	 * List<SULMBankBranchDetailsBean> beanList = new ArrayList<>(); for
	 * (SULMBankBranchDetails branch : list) {
	 * beanList.add(convertBranchEntityToBean(branch)); } return beanList; } catch
	 * (Exception e) { logger.error("An exception occurred.", e); return null; } }
	 */
	@Override
	public List<SRLMBankDetailsBean> fetchSRLMBranchByBank(String bankCode) {

		try {
			// SRLMBankDetails bankCode1 = srlmBankDetailsRepository.findOne(bankCode);
			List<SRLMBankDetails> list = srlmBankDetailsRepository.findByBankCode(bankCode);

			List<SRLMBankDetailsBean> beanList = new ArrayList<>();
			for (SRLMBankDetails branch : list) {
				beanList.add(convertSRLMBranchEntityToBean(branch));
			}
			return beanList;
		} catch (Exception e) {
			logger.error("An exception occurred.", e);
			return null;
		}
	}

	@Override
	public List<WcdBankBean> fetchIfscByBank(String bankCode) {

		try {
			// SRLMBankDetails bankCode1 = srlmBankDetailsRepository.findOne(bankCode);
			List<WcdBank> list = wcdBankRepository.findByBank(bankCode);

			List<WcdBankBean> beanList = new ArrayList<>();
			for (WcdBank branch : list) {
				beanList.add(convertWcdBankEntityToBean(branch));
			}
			return beanList;
		} catch (Exception e) {
			logger.error("An exception occurred.", e);
			return null;
		}
	}

//	@Override
//	public List<SRLMBankDetailsBean> fetchBranchByBank(Long id) {
//
//		try {
//			List<SRLMBankDetails> list = srlmBankDetailsRepository.findByBankCode(id.toString());
//			List<SRLMBankDetailsBean> beanList = new ArrayList<>();
//			for (SRLMBankDetails branch : list) {
//				beanList.add(convertService.convertBankEntityToBean(branch));
//			}
//			return beanList;
//		} catch (Exception e) {
//			logger.error("An exception occurred.", e);
//			return null;
//		}
//	}
	/*
	 * private SULMBankBranchDetailsBean
	 * convertBranchEntityToBean(SULMBankBranchDetails entity) {
	 * 
	 * SULMBankBranchDetailsBean bean = new SULMBankBranchDetailsBean(); if (entity
	 * != null) { bean.setBranchCode(entity.getBranchCode());
	 * bean.setBranchName(entity.getBranchName()); //
	 * bean.setEnabled(entity.getEnabled()); } return bean; }
	 */
	private SRLMBankDetailsBean convertSRLMBranchEntityToBean(SRLMBankDetails entity) {

		SRLMBankDetailsBean bean = new SRLMBankDetailsBean();
		if (entity != null) {
			bean.setBranchCode(entity.getBranchCode());
			bean.setBranchName(entity.getBranchName());
			// bean.setEnabled(entity.getEnabled());
		}
		return bean;
	}

	/*
	 * private MstColorBean convertMstColorEntityToBean(MstColor entity) {
	 * 
	 * MstColorBean bean = new MstColorBean(); if (entity != null) {
	 * bean.setDescription(entity.getDescription()); bean.setId(entity.getId());
	 * bean.setName(entity.getName()); bean.setType(entity.getType()); } return
	 * bean; }
	 */
	/*
	 * @Override public SULMBankBranchDetailsBean fetchIfscByBranch(Long id) {
	 * 
	 * try {
	 * 
	 * SULMBankBranchDetails entity =
	 * sulmBankDetailsRepository.findByBranchCode(id); SULMBankBranchDetailsBean
	 * bean=new SULMBankBranchDetailsBean();
	 * 
	 * bean.setIfsc_Code(entity.getIfsc_Code()); return bean;
	 * 
	 * 
	 * 
	 * } catch (Exception e) { logger.error("An exception occurred.", e); return
	 * null; } }
	 */
	@Override
	public SRLMBankDetailsBean fetchSRLMIfscByBranch(String id) {

		try {

			SRLMBankDetails entity = srlmBankDetailsRepository.findByBranchCode(id);
			SRLMBankDetailsBean bean = new SRLMBankDetailsBean();

			bean.setIfscCode(entity.getIfscCode());
			return bean;

		} catch (Exception e) {
			logger.error("An exception occurred.", e);
			return null;
		}
	}

	@Override
	public Map<String, String> fetchBranchByIfscWcd(String id) {

		try {

			List<WcdBank> entity = wcdBankRepository.findByIfsc(id);
			Map<String, String> listBranch = new HashMap<String, String>();

			if (entity != null)
				for (WcdBank row : entity) {

					listBranch.put(row.getBRANCH(), row.getBRANCH());
				}

			return listBranch;

		} catch (Exception e) {
			logger.error("An exception occurred.", e);
			return null;
		}
	}

	@Override
	public Map<String, String> fetchBranchByIfscSRLM(String id) {

		try {

			List<SRLMBankDetails> entity = srlmBankDetailsRepository.findByIfscCode(id);
			Map<String, String> listBranch = new HashMap<String, String>();

			if (entity != null)
				for (SRLMBankDetails row : entity) {

					listBranch.put(row.getBranchCode(), row.getBranchName());
				}

			return listBranch;

		} catch (Exception e) {
			logger.error("An exception occurred.", e);
			return null;
		}
	}

	/*
	 * @Override public Map<Long,String> fetchBranchByIfscSULM(String id) {
	 * 
	 * try {
	 * 
	 * List<SULMBankBranchDetails> entity =
	 * sulmBankDetailsRepository.findByIfscCode(id); Map<Long,String> listBranch=
	 * new HashMap<Long, String>();
	 * 
	 * if(entity!=null) for (SULMBankBranchDetails row : entity) {
	 * 
	 * listBranch.put(row.getBranchCode(), row.getBranchName()); }
	 * 
	 * return listBranch; } catch (Exception e) {
	 * logger.error("An exception occurred.", e); return null; } }
	 */
	/*
	 * @Override public long isUserByEmailIdExists(String accNo) { long id = 0L;
	 * 
	 * SulmSHG users = sulmShgRepository.findByShgAccountNo(accNo); if (null !=
	 * users) { id = Long.parseLong(users.getShgAccountNo()); }
	 * 
	 * return id; }
	 */

	/*
	 * @Override public long isUserAccountNOExists(String accNo, String ifscNo) {
	 * long id = 0L; // long id2 = 0L; //String ifsc=ifscNo.substring(0, 4); WcdSHG
	 * users = wchSHGRepository.findByAccountNoAndIfscCode(accNo, ifscNo); if (null
	 * != users) { // CheckAccountNumberAndIfsc CheckAccountNumberAndIfsc=new //
	 * CheckAccountNumberAndIfsc(); id = Long.parseLong(users.getAccountNo());
	 * 
	 * }
	 * 
	 * return id; }
	 */

	/*
	 * @Override public long ismobileNoExists(String mbNo) { long id = 0L;
	 * 
	 * SulmSHG users = sulmShgRepository.findByNewShgContactNo(mbNo); if (null !=
	 * users) { id = Long.parseLong(users.getNewShgContactNo()); }
	 * 
	 * return id; }
	 */

	/*
	 * @Override public long ismobileNoExistsInWCD(String mbNo) { long id = 0L;
	 * 
	 * WcdSHG users = wchSHGRepository.findByShgContactNo(mbNo); if (null != users)
	 * { id = Long.parseLong(users.getShgContactNo()); }
	 * 
	 * return id; }
	 */
	@Override
	public long ismobileNoExistsSRLM(String mbNo) {
		long id = 0L;

		SrlmSHG users = srlmShgRepository.findByNewMobileNo(mbNo);
		if (null != users) {
			id = Long.parseLong(users.getNewMobileNo());
		}

		return id;
	}

	@Override
	public long isUserByEmailIdExistsSRLM(String accNo) {
		long id = 0L;

		SrlmSHG users = srlmShgRepository.findByBankAccountNo(accNo);
		if (null != users) {
			id = Long.parseLong(users.getBankAccountNo());
		}

		return id;
	}

	@Override
	public List<String> getIfscByBankName(String query, String bank) {

		return wcdBankRepository.findByIfscCode(query, bank);

	}

	@Override
	public List<String> getIfscByBankNameSRLM(String query, String bank) {

		return srlmBankDetailsRepository.findByIfscCodeSrlm(query, bank);

	}

	@Override
	public boolean checkIfscWithBank(String ifsc, String bankName) {
		if (StringUtils.isNotBlank(ifsc) && StringUtils.isNotBlank(bankName)) {

			Long count = new Long(0);

			count = wcdBankRepository.checkBankAndIfsc(ifsc, bankName);
			if (null != count && count > 0) {

				return true;

			} else {
				return false;
			}
		}
		return false;
	}

	@Override
	public Map<Long, String> getMstSBIFileStatus() {
		// Map<Long,String> listMstSBIFileStatus = commonDAO.getMstSBIFileStatus();
		return CommonData.getInstance().mstPaymentFileStatus;
	}

	/*
	 * @Override public String fetchFileNameByFileId(String columnName, Long fileId)
	 * { String fileName = Constants.VOID; List<Map<String, String>> data = null;
	 * try { if(null != fileId) { //fileName =
	 * commonDAO.getFileNameByFileId(fileId); String sqlStatement = "SELECT "+
	 * columnName +" FROM "+Constants.tbl_sbi_file_master+" WHERE id="+fileId+"";
	 * logger.
	 * info("Sql qUery to get file name inside fetchFileNameByFileId method>>>>"
	 * +sqlStatement); data =
	 * commonDAO.getTableDataBySqlAndColumnNames(sqlStatement,columnName); if(null
	 * != data && data.size() > 0) {
	 * 
	 * Map<String, String> dataMap = data.get(0); fileName =
	 * dataMap.get(Constants.COLUMN_NAME_FILE_NAME); } } } catch (Exception e) {
	 * e.printStackTrace(); } return fileName; }
	 * 
	 * 
	 */
	/*
	 * @Override public void updateMstFileStatus() { try { Map<Long,String>
	 * listMstSBIFileStatus = commonDAO.getMstSBIFileStatus();
	 * CommonData.getInstance().mstPaymentFileStatus=listMstSBIFileStatus; } catch
	 * (Exception e) { e.printStackTrace(); } }
	 */

//	@Override
//	public List<MstUniformColorBean> fetchUniformColor() {
//		try {
//			List<MasterUniformColor> list = mstUniformColorRepository.findAll();
//
//			List<MstUniformColorBean> beanList = new ArrayList<>();
//			for (MasterUniformColor state : list) {
//				beanList.add(convertUniformColorEntityToBean(state));
//			}
//			return beanList;
//		} catch (Exception e) {
//			logger.error("An exception occurred.", e);
//			return null;
//		}
//	}
	/*
	 * @Override
	 * 
	 * @Transactional(rollbackOn = Exception.class) public String
	 * addUniformColor(ProfileBean userProfileBean, SchoolUniformColorBean bean)
	 * throws SUPBusinessException { try {
	 * 
	 * //Users userExits =
	 * userService.findByUserNameOrMobileNo(userDepartmentBean.getUser().getMobileNo
	 * (),userDepartmentBean.getUser().getMobileNo());
	 * 
	 * //if (userExits != null) { // return "Mobile No. already exists"; //} else {
	 * 
	 * //SchoolUniformColor entity= new SchoolUniformColor(); Long educationBlock
	 * =null; DemographyBean parentDemography =
	 * CommonData.getInstance().demography.get(userProfileBean.getOffice().
	 * getDemography().getDemoGraphyId());
	 * 
	 * if (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode().
	 * equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED) &&
	 * parentDemography.getDemographyTypeBean().getDemograpgyTypeId()
	 * ==Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK ) { educationBlock =
	 * userProfileBean.getOffice().getLocation().getEducationBlock().getDemoGraphyId
	 * (); }else { try {
	 * educationBlock=bean.getLocation().getEducationBlock().getDemoGraphyId();
	 * }catch (Exception e) { educationBlock=null; } }
	 * 
	 * if(null==educationBlock) { return
	 * "There is some error while processing your request, plz try again later."; }
	 * SchoolUniformColor entity =
	 * schoolUniformColorRepository.findByEducationBlockDemographyIdAndColorType(
	 * educationBlock,bean.getColorType()); if (entity != null) { //return
	 * "Uniform Color and Pattern already selected for the given Educational Block";
	 * }else { entity= new SchoolUniformColor(); if(userProfileBean!=null &&
	 * userProfileBean.getOffice() !=null) { // DemographyBean parentDemography =
	 * CommonData.getInstance().demography.get(userProfileBean.getOffice().
	 * getDemography().getDemoGraphyId());
	 * 
	 * LocationBean location = SUPUtil.getLocationParentDemography(educationBlock);
	 * entity.setStateDemographyId((null!=location.getState())?location.getState().
	 * getDemoGraphyId():0);
	 * entity.setDistrictDemographyId((null!=location.getDistrict())?location.
	 * getDistrict().getDemoGraphyId():0);
	 * entity.setDistrictName((null!=location.getDistrict())?location.getDistrict().
	 * getDemoGraphyNameEnglish():"");
	 * entity.setBlockDemographyId((null!=location.getBlock())?location.getBlock().
	 * getDemoGraphyId():0);
	 * entity.setBlockName((null!=location.getBlock())?location.getBlock().
	 * getDemoGraphyNameEnglish():"");
	 * entity.setEducationBlockDemographyId((null!=location.getEducationBlock())?
	 * location.getEducationBlock().getDemoGraphyId():0);
	 * 
	 * } }
	 * 
	 * entity.setColorCode(bean.getColorCode()); MstColor mstColor =
	 * mstColorRepository.findById(bean.getColorCode());
	 * entity.setColorDesc(mstColor.getName());
	 * entity.setColorType(bean.getColorType());
	 * schoolUniformColorRepository.save(entity);
	 * 
	 * } catch (Exception e) { logger.error("An exception occurred.", e); throw new
	 * SUPBusinessException(e.getMessage()); } return null; }
	 */

	/*
	 * @Override public int getUniformColorRowCount(Pageable pageable, ProfileBean
	 * userProfileBean, Map<String, String> requestMap) { int rowCounts = 0; try {
	 * //fetch Search List //DemoGraphyJson json =
	 * demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,
	 * userProfileBean.getOffice().getDemography()); List<DemographyBean>
	 * DemographyBeanList = new ArrayList<DemographyBean>();//json.getAaData();
	 * rowCounts = commonDAO.getUniformColorRowCount(pageable, userProfileBean,
	 * DemographyBeanList,requestMap) ; }catch (Exception e) { e.printStackTrace();
	 * logger.error("Exception Occured while fetching getMyDepartmentUserRowCount "
	 * + e); } return rowCounts; }
	 */
	/*
	 * @Override public List<Map> getUniformColorRow(Pageable pageable,ProfileBean
	 * userProfileBean,Map<String, String> requestMap) { List<Map> beanList = new
	 * ArrayList<>(); try { //String roleName = user.getAuthorities().toString();
	 * //String userName = user.getUsername(); //ProfileBean userProfileBean =
	 * commonService.getLoggedInUserDetails(user);
	 * 
	 * //fetch Search List //DemoGraphyJson json =
	 * demographyService.getDemoGraphyNextLevel(
	 * userProfileBean.getOffice().getSubDepartment(),userProfileBean.getOffice().
	 * getDemography()); List<DemographyBean> DemographyBeanList = new
	 * ArrayList<DemographyBean>();//json.getAaData();
	 * 
	 * //int maxLimit = (pageable.getPageSize() * pageable.getPageNumber()) == 0 ?
	 * pageable.getPageSize(): (pageable.getPageSize() * pageable.getPageNumber());
	 * String orderBy = "" ; String order = " ASC " ;
	 * 
	 * Long index = (long) (pageable.getPageNumber() * pageable.getPageSize());
	 * 
	 * beanList = commonDAO.getUniformColorList(pageable, userProfileBean,
	 * DemographyBeanList,requestMap) ;
	 * 
	 * }catch (Exception e) { e.printStackTrace();
	 * logger.error("Exception Occured while fetching Merchant List " + e); } return
	 * beanList; }
	 */
	@Transactional
	@Override
	public String approveCertificate(Map<String, String> requestMap, ProfileBean userProfileBean) {

		String username = requestMap.get("username");
		// String approveRemark =requestMap.get("approveRemark");
		String decision = requestMap.get("decision");
		Users user = userRepository.findByUsernameAndStatus(username, Constants.STATUS_ACTIVE);

		try {
			if (user != null) {
				// update for SRLM
				UserDepartment UD = userDepartmentRepository.findByUserId(user.getId());
				// UD.approveCertificate(userProfileBean.getUser().getId());
				// Date today = new Date();
				UD.setApproveDate(new Date());
				UD.setApproveCertificate(decision);
				// shg.setApproveRemark(approveRemark);
				userDepartmentRepository.save(UD);
			}
		} catch (Exception e) {
			logger.error("Exception Occured Inside approveCertificate::::" + e);
			return Constants.DEFAULT_ERROR_RESPONSE;
		}
		return null;
	}

	@Transactional
	@Override
	public String activeInactiveStatus(Map<String, String> requestMap, ProfileBean userProfileBean) {

		String username = requestMap.get("username");
		String status = requestMap.get("status");
		// String approveRemark =requestMap.get("approveRemark");
		String decision = requestMap.get("decision");
		Users user = userRepository.findByUsername(username);

		try {
			if (user != null) {
				if (status.equals(Constants.STATUS_ACTIVE)) {
					user.setStatus(Constants.STATUS_INACTIVE);
				}
				if (status.equals(Constants.STATUS_INACTIVE)) {
					user.setStatus(Constants.STATUS_ACTIVE);
				}

				userRepository.save(user);
			}
		} catch (Exception e) {
			logger.error("Exception Occured Inside user status::::" + e);
			return Constants.DEFAULT_ERROR_RESPONSE;
		}
		return null;
	}

	@Override
	public Map<String, String> getUserDataFromCertificate(String userCertificate) {
		// ProfileBean profileData = new ProfileBean();
		Map<String, String> certificateMap = new LinkedHashMap<String, String>();
		if (StringUtils.isNotBlank(userCertificate)) {
			X509Certificate userCert = CertificateUtil.getX509Certificate(userCertificate);
			logger.info("Issuer Name : " + userCert.getIssuerX500Principal() + "SerialNumber : "
					+ userCert.getSerialNumber() + "Certificate subject: " + userCert.getSubjectDN()
					+ "Certificate issuer: " + userCert.getIssuerDN());
			certificateMap.put("Issuer Name",
					StringUtils.substringBefore(userCert.getIssuerX500Principal().getName(), ","));
			certificateMap.put("Certificate Subject",
					StringUtils.substringBefore(userCert.getSubjectDN().getName(), ","));
			certificateMap.put("Serial Number", userCert.getSerialNumber().toString());
			certificateMap.put("Certificate Issuer", userCert.getIssuerDN().getName());
		}
		return certificateMap;
	}

	/*
	 * @Override public void updateMstCerificateSignStatus() { try {
	 * Map<Long,String> listMstCerificateSignStatus =
	 * commonDAO.getMstCerificateSignStatus();
	 * CommonData.getInstance().MstCerificateSignStatus=listMstCerificateSignStatus;
	 * } catch (Exception e) { e.printStackTrace(); }
	 * 
	 * }
	 */

	/*
	 * @Override public SchoolUniformColorBean fetchPrimaryColor(Long
	 * educationBlockId) {
	 * 
	 * try { SchoolUniformColorBean bean = new SchoolUniformColorBean();
	 * if(educationBlockId!=null) { SchoolUniformColor
	 * uniformColorP=schoolUniformColorRepository.
	 * findByEducationBlockDemographyIdAndColorType(educationBlockId, 2l);
	 * if(uniformColorP!=null) { MstColor
	 * mstColorP=mstColorRepository.findById(uniformColorP.getColorCode());
	 * bean.setColorDesc(mstColorP.getDescription());
	 * bean.setColorType(mstColorP.getType()); bean.setImage(mstColorP.getImage());
	 * bean.setColorName(mstColorP.getName()); }
	 * 
	 * else { SchoolUniformColor uniformColorD=schoolUniformColorRepository.
	 * findByEducationBlockDemographyIdAndColorType(educationBlockId, 1l);
	 * if(uniformColorD!=null) { MstColor
	 * mstColorD=mstColorRepository.findById(uniformColorD.getColorCode());
	 * bean.setColorDesc(mstColorD.getDescription());
	 * bean.setColorType(mstColorD.getType()); bean.setImage(mstColorD.getImage());
	 * bean.setColorName(mstColorD.getName()); } } } return bean; } catch (Exception
	 * e) { logger.error("An exception occurred.", e); return null; } }
	 */
	/*
	 * @Override public SchoolUniformColorBean fetchSecondaryColor(Long
	 * educationBlockId) {
	 * 
	 * try { SchoolUniformColorBean bean = new SchoolUniformColorBean();
	 * if(educationBlockId!=null) { SchoolUniformColor
	 * uniformColorP=schoolUniformColorRepository.
	 * findByEducationBlockDemographyIdAndColorType(educationBlockId, 3l);
	 * if(uniformColorP!=null) { MstColor
	 * mstColorP=mstColorRepository.findById(uniformColorP.getColorCode());
	 * bean.setColorDesc(mstColorP.getDescription());
	 * bean.setColorType(mstColorP.getType()); bean.setImage(mstColorP.getImage());
	 * bean.setColorName(mstColorP.getName()); }
	 * 
	 * else { SchoolUniformColor uniformColorD=schoolUniformColorRepository.
	 * findByEducationBlockDemographyIdAndColorType(educationBlockId, 1l); MstColor
	 * mstColorD=mstColorRepository.findById(uniformColorD.getColorCode());
	 * bean.setColorDesc(mstColorD.getDescription());
	 * bean.setColorType(mstColorD.getType()); bean.setImage(mstColorD.getImage());
	 * bean.setColorName(mstColorD.getName());
	 * 
	 * } } return bean; } catch (Exception e) {
	 * logger.error("An exception occurred.", e); return null; } }
	 */
	@Override
	public long isUsermobileNoExists(String number) {
		long id = 0L;

		Users users = userRepository.findByMobileNo(number);
		if (null != users) {
			id = Long.parseLong(users.getMobileNo());
		}

		return id;
	}

	@Override
	public ProfileBean getuserProfile(Long id) {
		ProfileBean profileData = new ProfileBean();
		if (null != id) {
			Optional<Users> user = userRepository.findById(id);
			if (user.isPresent() && null != user.get().getId()) {
				profileData.setUser(convertService.userEntityToBean(user.get()));
				if (StringUtils.contains(Constants.ROLE_DEPARTMENT, profileData.getUser().getRole().getRoleName())) {
					UserDepartment userDepartmentEntity = userDepartmentRepository.findByUserId(user.get().getId());
					if (userDepartmentEntity != null) {
						UserDepartmentBean userDepartmentBean = convertService
								.convertUserDepartmentEntityToBean(userDepartmentEntity);
						profileData.setUserDepartment(userDepartmentBean);
						profileData.setOffice(userDepartmentBean.getOffice());
						profileData.setDesignation(userDepartmentBean.getDesignation());

					}
				}
			}
		}
		return profileData;
	}

	/*
	 * @Override public SBIFileMasterBean fetchFileMasterByFileId(Long fileId) {
	 * 
	 * // SBIFileMaster sbiFileMasterEntity =
	 * sbiFileMasterRepository.findSbFileMasterByFileId(fileId); SBIFileMasterBean
	 * sbiFileMasterBean =
	 * convertService.convertSBIFileMasterEntityToBean(sbiFileMasterEntity); return
	 * sbiFileMasterBean; }
	 */

	@Override
	public long isAccountNoExistsForSRLM(String shgCode, String accNo, String ifscCode) throws Exception {

		try {
			long id = 0L;

			SrlmSHG shg = srlmShgRepository.findByBankAccountNo(accNo);
			if (null != shg && null != shg.getShgGroupCode()) {

				if (StringUtils.equals(shg.getShgGroupCode(), shgCode)) {
					return id;
				} else {
					throw new Exception(
							"This Account Number Already Registered with SHG Group CODE-" + shg.getShgGroupCode());
					// return 1L;
				}

				// id = Long.parseLong (users.getBankAccountNo());
			}

			return id;
		} catch (NumberFormatException e) {
			return 1L;
		}
	};

	/*
	 * @Override public long isAccountNoExistsForWCD(String shgCode, String accNo,
	 * String ifscCode) {
	 * 
	 * try { long id = 0L;
	 * 
	 * WcdSHG shg = wchSHGRepository.findByAccountNo(accNo); if (null != shg && null
	 * != shg.getShgGroupCode()) {
	 * 
	 * if (StringUtils.equals(shg.getShgGroupCode(), shgCode)) { return id; } else {
	 * return 1L; }
	 * 
	 * // id = Long.parseLong (users.getBankAccountNo()); }
	 * 
	 * return id; } catch (NumberFormatException e) { return 1L; } }
	 */

	/********************* Multi Session Starts ***********************/

	
	/*
	 * @Override public List<SchoolSessionMasterConfigBean> fetchSessionDetails() {
	 * logger.info("Enter inside fetchSessionDetails method");
	 * List<SchoolSessionMasterConfigBean> beanList = new
	 * ArrayList<SchoolSessionMasterConfigBean>(); try { //
	 * List<SchoolSessionMasterConfig> entityList = //
	 * schoolSessionMasterConfigRepository.findByEnabledAndStatus(Constants.ENABLED,
	 * // Constants.STATUS_ACTIVE); List<SchoolSessionMasterConfig> entityList =
	 * schoolSessionMasterConfigRepository .findByStatus(Constants.STATUS_ACTIVE);
	 * if (null != entityList && entityList.size() > 0) { for
	 * (SchoolSessionMasterConfig entity : entityList) { if (null != entity && null
	 * != entity.getId()) {
	 * beanList.add(convertService.convertSchoolSessionMasterConfigEntityToBean(
	 * entity)); } } } } catch (Exception e) {
	 * logger.error("An exception occurred inside fetchSessionDetails method", e);
	 * return null; } return beanList; };
	 */

	// M shiksha mitra web service

	/*
	 * @Override public List<SchoolSessionMasterMshikshaBean>
	 * fetchSessionDetailsMsiksha() {
	 * logger.info("Enter inside fetchSessionDetails method");
	 * List<SchoolSessionMasterMshikshaBean> beanList = new
	 * ArrayList<SchoolSessionMasterMshikshaBean>(); try { //
	 * List<SchoolSessionMasterConfig> entityList = //
	 * schoolSessionMasterConfigRepository.findByEnabledAndStatus(Constants.ENABLED,
	 * // Constants.STATUS_ACTIVE); List<SchoolSessionMasterConfig> entityList =
	 * schoolSessionMasterConfigRepository .findByStatus(Constants.STATUS_ACTIVE);
	 * if (null != entityList && entityList.size() > 0) { for
	 * (SchoolSessionMasterConfig entity : entityList) { if (null != entity && null
	 * != entity.getId() && entity.getId() > 2) { SchoolSessionMasterMshikshaBean
	 * bean = new SchoolSessionMasterMshikshaBean(); bean.setId(entity.getId());
	 * bean.setName(entity.getName());
	 * 
	 * beanList.add(bean); } } } } catch (Exception e) {
	 * logger.error("An exception occurred inside fetchSessionDetails method", e);
	 * return null; } return beanList; };
	 */
	/********************* Multi Session Ends *************************/

	// For Seller
	@Override
	public Integer getOtpForSeller(CustomerBean sellerBean) throws SUPBusinessException {
		try {
//				Customer seller = sellerRepository.findByMobileNo(sellerBean.getMobileNo());
//				Long sellerId = seller != null ? seller.getId() : null;
//				seller = modelMapper.map(sellerBean, Customer.class);
//				seller.setId(sellerId);
//				sellerRepository.save(seller);

			char[] ch = { '1', '2', '3', '4', '5', '6', '7', '8', '9' };
			String otp = RandomStringUtils.random(6, 0, ch.length, false, false, ch);
			saveOrUpdateOtp(sellerBean.getMobileNo(), Integer.parseInt(otp));
			notificationService.genrateSellerOtp(sellerBean.getMobileNo(), otp);
			return 1;
		} catch (Exception e) {
			logger.error("Error in geneate Otp : {}", e);
			return 0;
		}
	}

	@Override
	public Integer resendOtpForSeller(CustomerBean sellerBean) throws SUPBusinessException {
		try {

			char[] ch = { '1', '2', '3', '4', '5', '6', '7', '8', '9' };
			String otp = RandomStringUtils.random(6, 0, ch.length, false, false, ch);
			saveOrUpdateOtp(sellerBean.getMobileNo(), Integer.parseInt(otp));
			notificationService.genrateSellerOtp(sellerBean.getMobileNo(), otp);
			return 1;
		} catch (Exception e) {
			logger.error("Error in geneate Otp : {}", e);
			return 0;
		}
	}

	@Override
	public String downloadImg(Long productSupplierId, String imageNo) {
		Optional<ProductSupplierMapping> o = supplierProductMappingRepository.findById(productSupplierId);
		String image = "";
		image = productImagePath + "/" + "noimage.jpg";
		ProductSupplierMapping supplierMapping = null;
		if(o.isPresent()) {
			supplierMapping = o.get();
			if (imageNo.equals("1")) {
				image = supplierMapping.getImage1();
			} else if (imageNo.equals("2")) {
				image = supplierMapping.getImage2();
			} else if (imageNo.equals("3")) {
				image = supplierMapping.getImage3();
			} else if (imageNo.equals("4")) {
				image = supplierMapping.getImage4();
			} else if (imageNo.equals("5")) {
				image = supplierMapping.getImage5();
			} else if (imageNo.equals("NA")) {
				image = supplierMapping.getNewArrivalImage();
			}
		}
		
		String fileWithFullPath = productImagePath + "/" + image;
		if (imageNo.equals("NA")) {
			fileWithFullPath = productImagePathNA + "/" + image;
		}
		return fileWithFullPath;
	}

	@Override
	public String downloadImg(Long categoryId) {
		return categoryImagePath + "/" + categoryRepository.findById(categoryId).get().getDefaultImage();
	}

	@Override
	public List<ActivityCategoryBean> fetchActivityCategories() {
		try {
			List<ActivityCategory> list = activityCategoryRepository.findAll();

			List<ActivityCategoryBean> beanList = new ArrayList<>();
			for (ActivityCategory state : list) {
				beanList.add(convertStateEntityToBean(state));
			}
			return beanList;
		} catch (Exception e) {
			logger.error("An exception occurred.", e);
			return null;
		}
	}

	private ActivityCategoryBean convertStateEntityToBean(ActivityCategory entity) {

		ActivityCategoryBean bean = new ActivityCategoryBean();
		if (entity != null) {
			bean.setId(entity.getId());
			bean.setCategoryName(entity.getCategoryName());
		}
		return bean;
	}

	@Override
	public List<ActivitySubCategorybean> fetchSubCategoryByCategory(Long categoryId) {

		try {
//			Optional<ActivityCategory> state = activityCategoryRepository.findById(categoryId);
			List<ActivitySubCategory> list = activitySubCategoryRepository.findByCategoryId(categoryId.toString());

			List<ActivitySubCategorybean> beanList = new ArrayList<>();
			for (ActivitySubCategory district : list) {
				beanList.add(convertDistrictEntityToBean(district));
			}
			return beanList;
		} catch (Exception e) {
			logger.error("An exception occurred.", e);
			return null;
		}
	}

	private ActivitySubCategorybean convertDistrictEntityToBean(ActivitySubCategory entity) {

		ActivitySubCategorybean bean = new ActivitySubCategorybean();
		if (entity != null) {
			bean.setId(entity.getId());
			bean.setSubCategoryName(entity.getSubCategoryName());
			bean.setCategoryId(entity.getCategoryId());
		}
		return bean;
	}

	@Override
	public List<ActivityListBean> fetchActivityBySubCategory(Long subCategoryId) {

		try {
//			Optional<ActivitySubCategory> subCat = activitySubCategoryRepository.findById(subCategoryId);
			List<ActivityListEntity> list = activityListRepository
					.findBySubCategoryIdAndStatus(subCategoryId.toString(), "Active");

			List<ActivityListBean> beanList = new ArrayList<>();
			for (ActivityListEntity district : list) {
				beanList.add(convertAcivityEntityToBean(district));
			}
			return beanList;
		} catch (Exception e) {
			logger.error("An exception occurred.", e);
			return null;
		}
	}

	private ActivityListBean convertAcivityEntityToBean(ActivityListEntity entity) {

		ActivityListBean bean = new ActivityListBean();
		if (entity != null) {
			bean.setId(entity.getId());
			bean.setActivityName(entity.getActivityName());
			bean.setSubCategoryId(entity.getSubCategoryId());
		}
		return bean;
	}

	@Override
	public String generateAndSendOTPMobile(Users userEntity) {
		return generateAndSendOTPMobile(userEntity, SmsEvent.OTP);
	}

	@Override
	public String generateAndSendOTPMobile(Users userEntity, SmsEvent event) {
		// String randomPassword = RandomStringUtils.randomAlphanumeric(6);
		char[] ch = { '1', '2', '3', '4', '5', '6', '7', '8', '9' };
		//String otp = RandomStringUtils.random(6, 0, ch.length, false, false, ch);
		String otp = "1804";
		String testFlag = smsStagingFlag;
		if (StringUtils.isNotBlank(testFlag) && StringUtils.equals(testFlag, Constants.TRUE.toString())) {
			otp = "111";
		}

		System.out.println("password is" + otp);
		if (userEntity != null) {
			// This line need to be changed to otp for proper functionality to work
			String password = otp;
			//String password = "1804"; //for testing
			PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

			String encodedPassword = "";
			try {
				encodedPassword = passwordEncoder.encode(SHAHashingUtil.encryptPassword(password));
			} catch (SUPBusinessException e) {
				
				e.printStackTrace();
			}
			userEntity.setPassword(encodedPassword);
			userEntity.setVerificationRandomString(password);
			userRepository.save(userEntity);

			SmsEvent smsEvent = event != null ? event : SmsEvent.OTP;
			try {
				sendSmsMessageNotifications.sendSmsMessage(
						smsEvent, "en", userEntity.getMobileNo(), List.of(otp));
			} catch (Exception e) {
				
				e.printStackTrace();
			}
		}

		saveOrUpdateOtp(userEntity.getMobileNo(), Integer.parseInt(otp));
        return otp;
	}
	
	//******************************************************************************
	
/*	@Override
	public void generateAndSendOTPMobile(Users userEntity) {
		// String randomPassword = RandomStringUtils.randomAlphanumeric(6);
		char[] ch = { '1', '2', '3', '4', '5', '6', '7', '8', '9' };
		//String otp = RandomStringUtils.random(6, 0, ch.length, false, false, ch);
		String otp = "1804";
		String testFlag = smsStagingFlag;
		if (StringUtils.isNotBlank(testFlag) && StringUtils.equals(testFlag, Constants.TRUE.toString())) {
			otp = "111";
		}

		System.out.println("password is" + otp);
		if (userEntity != null) {
			// This line need to be changed to otp for proper functionality to work
			String password = otp;
			//String password = "1804"; //for testing
			PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

			String encodedPassword = "";
			try {
				encodedPassword = passwordEncoder.encode(SHAHashingUtil.encryptPassword(password));
			} catch (SUPBusinessException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			userEntity.setPassword(encodedPassword);
			userEntity.setVerificationRandomString(password);
			userRepository.save(userEntity);

			try {
				notificationService.sendOtpNotificationMobileNo(userEntity.getMobileNo(), otp);
			} catch (SUPBusinessException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

		saveOrUpdateOtp(userEntity.getMobileNo(), Integer.parseInt(otp));

	}
	*/
	//******************************************************************************

	@Override
	public String saveDeclaration(ProfileBean profileBean, String userName, String roleName) {
		logger.info("-----------common service-saveDeclaration----------------");
		Users user = userRepository.findByUsernameAndStatus(userName, Constants.STATUS_ACTIVE);

		if (roleName.contains(Constants.ROLE_DEPARTMENT)) {
			UserDepartment userDepartmentEntity = userDepartmentRepository.findByUserId(user.getId());
			if (userDepartmentEntity != null) {
				// toDo Department Field Update
				if (profileBean.getOffice().getDemography().getDemoGraphyTypeId() == 13) {
					userDepartmentEntity.setDeclaration(profileBean.getUserDepartment().getDeclaration());
					userDepartmentRepository.save(userDepartmentEntity);
				}

				String response = null;
				try {
					response = generateDeclaration(profileBean, user.getId());
				} catch (Exception e) {
					logger.error("An exception occurred.", e);
					response = null;
				}
			}
		}
		return null;
	}

	@Override
	public String saveSinedDeclaration(ProfileBean profileBean, String userName, String roleName) {
		logger.info("-----------common service-saveDeclaration----------------");
		Users user = userRepository.findByUsernameAndStatus(userName, Constants.STATUS_ACTIVE);

		if (roleName.contains(Constants.ROLE_DEPARTMENT)) {
			UserDepartment userDepartmentEntity = userDepartmentRepository.findByUserId(user.getId());
			if (userDepartmentEntity != null) {
				// toDo Department Field Update
				userDepartmentEntity.setDeclaration(profileBean.getUserDepartment().getDeclaration());
				userDepartmentRepository.save(userDepartmentEntity);
			}
		}
		return null;
	}

	private String generateDeclaration(ProfileBean profileBean, long id) throws Exception {
		String response = null;
		try {
			String fileName = documentsDeclarationPath + "declaration_" + id + ".pdf";
			OutputStream file = new FileOutputStream(new File(fileName));
			String fontPath = "Kruti_Dev_010.ttf";
			if (profileBean.getOffice().getDemography().getDemoGraphyTypeId() == 3
					|| profileBean.getOffice().getDemography().getDemoGraphyTypeId() == 1) {
				StringToPdfConvertor.createKrutiDev(file, generateDeclarationHtmlDistrict(profileBean), fontPath);

				String imgString = SUPUtil.getPDFString(Files.readAllBytes(Paths.get(fileName)));
				UserDepartmentBean responseObject = profileBean.getUserDepartment();
				responseObject.setUnsignedBase64PDF(imgString);

				responseObject.setServerDateTime(SUPUtil.convertDateToString(new Date()));
				responseObject.setDocumentType("XML");
				responseObject.setReason("Uniform Stitching work order");
				responseObject.setSignatureName("Signature");
				responseObject.setLocation("Bhopal");

			}
			if (profileBean.getOffice().getDemography().getDemoGraphyTypeId() == 13) {
				String fileName1 = documentsSignedDeclarationPath + "declaration_" + id + ".pdf";
				OutputStream file1 = new FileOutputStream(new File(fileName1));
				StringToPdfConvertor.createKrutiDev(file1, generateDeclarationHtmlBlock(profileBean), fontPath);
			}

			file.close();
			response = fileName;
		} catch (Exception e) {
			logger.error("An exception occurred.", e);
			e.printStackTrace();
		}
		return response;
	}

	private String generateDeclarationHtmlBlock(ProfileBean profileBean) {
		Map<String, String> map = getUserDataFromCertificate(profileBean.getCertificate());
		String response = "";

		response += "<html>\n" + "<head>\n"
				+ "<meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\"/>\n"
				+ "<style type=\"text/css\">\n" + "            \n" + "			.hindi-heading{\n"
				+ "				font-family: \"Kruti Dev 010\";\n" + "				font-size: 20px;\n"
				+ "				font-weight:bold;\n" + "				font-style:normal;\n" + "				}\n"
				+ "			.hindi-data{\n" + "				font-family: \"Kruti Dev 010\";\n"
				+ "				font-size: 20px;\n" + "				}\n" + "			body{\n"
				+ "				font-family: arial, sans-serif;font-size: 16px;\n"
				+ "				font-style:normal;\n" + "				} \n" + "            table.detail-tbl{\n"
				+ "                border-collapse: collapse;      \n" + "            }\n"
				+ "            table.detail-tbl td.cn{\n" + "                text-align: center;\n" + "            }\n"
				+ "            table.detail-tbl th{\n" + "                text-align: center;\n" + "            }\n"
				+ "            table.detail-tbl th.rotate {\n" + "                /* FF3.5+ */\n"
				+ "                -moz-transform: rotate(-90.0deg);\n" + "                /* Opera 10.5 */\n"
				+ "                -o-transform: rotate(-90.0deg);\n" + "                /* Saf3.1+, Chrome */\n"
				+ "                -webkit-transform: rotate(-90.0deg);\n" + "                /* IE6,IE7 */\n"
				+ "                filter: progid: DXImageTransform.Microsoft.BasicImage(rotation=0.083);\n"
				+ "                /* IE8 */\n"
				+ "                -ms-filter: \"progid:DXImageTransform.Microsoft.BasicImage(rotation=0.083)\";\n"
				+ "                /* Standard */\n" + "                transform: rotate(-90.0deg);            }\n"
				+ "            @media print\n" + "            {\n" + "                table { page-break-after:auto }\n"
				+ "                tr    { page-break-inside:avoid; page-break-after:auto }\n"
				+ "                td    { page-break-inside:avoid; page-break-after:auto }\n"
				+ "                div    { page-break-inside:avoid; page-break-after:auto }\n"
				+ "                thead { display:table-header-group }\n"
				+ "                tfoot { display:table-footer-group }\n"
				+ "                body{padding: 0px; margin: 0px; } \n" + "            }\n"
				+ "            table.detail-tbl tr td table.inner-tbl{\n"
				+ "                border-collapse: collapse;                  \n" + "            }  \n"
				+ "            table.detail-tbl tr td.small{\n" + "            }\n"
				+ "            table.detail-tbl tr td table.inner-tbl th,table.detail-tbl tr td table.inner-tbl td,table.inner-tbl td,table.inner-tbl th{\n"
				+ "                padding: 5px;\n" + "                border: 1px solid black;\n" + "            }\n"
				+ "            table.inner-tbl h1.title{\n" + "                padding: 0px; margin: 0px;\n"
				+ "            }\n" + "			.left{\n" + "				text-align:left;\n" + "			}\n"
				+ "			.right{\n" + "				text-align:right;\n" + "			}\n"
				+ "			.my-center{\n" + "				text-align: center;\n" + "			}\n"
				+ "			.estAmount td { padding: 5px; }\n" + "			.bg-image-tbl { \n"
//	                + "				background: url(\"https://sankalp.mpcz.in/NSC/resources/img/watermark_mpmkvvcl.png\");\n"
				+ "				background-repeat:no-repeat;\n" + "    			background-position:center center;	\n"
				+ "				}\n" + "					\n" + "				\n" + "        </style>\n" + "</head>\n"
				+ "<body>\n";
		response += "<div style=\"padding: 1%;border: solid 1px #e3e2e2;\">\r\n"
				+ "<h3 align=\"center\" class=\"hindi-heading\" style=\"text-align: center;\"> 	l= 2020-21 </h3>\r\n"
				+ "<h3 align=\"center\" class=\"hindi-heading\" style=\"text-align: center;\"> 	x.kos'k forj.k çek.k i= </h3>\r\n"
				+ "<p  align=\"center\" style=\"padding: 5%;line-height: 40px;text-align: justify;\">\r\n"
				+ "<span class=\"hindi-heading\">l= 2020-21 es fodkl[kaM </span><strong>"
				+ profileBean.getOffice().getDemography().getDemoGraphyNameEnglish()
				+ "</strong><span class=\"hindi-heading\"> ftyk </span><strong>"
				+ profileBean.getOffice().getLocation().getDistrict().getDemoGraphyNameEnglish()
				+ "</strong><span class=\"hindi-heading\"> es jkT‍; xzkeh.k vkthfodk fe'ku/jkT‍; 'kgjh vkthfo‍dk fe'ku/efgyk ,oa cky‍ fodkl foHkkx ds varxZr </span><strong>"
				+ profileBean.getUserDepartment().getShgName()
				+ "</strong><span class=\"hindi-heading\"> L‍o lgk;rk lewg dks </span><strong>"
				+ profileBean.getUserDepartment().getNoOfSchools()
				+ "</strong><span class=\"hindi-heading\"> 'kkykvksa ds fy;s </span><strong>"
				+ profileBean.getUserDepartment().getNoOfUniform()
				+ "</strong><span class=\"hindi-heading\"> x.kos'k çnk; gsrq vkns'k tkjh fd;k x;k FkkA L‍o lgk;rk lewgks ds }kjk </span><strong>"
				+ profileBean.getUserDepartment().getAllotedSchools()
				+ "</strong><span class=\"hindi-heading\"> 'kkykvksa es </span><strong>"
				+ profileBean.getUserDepartment().getAllotedUniform()
				+ "</strong><span class=\"hindi-heading\"> x.kos'k ¼fu/kkZfjr ekinaM½ vuqlkj çnk; dh xbZ gSA </span>\r\n"
				+ "</p> \r\n" + "\r\n" + "\r\n" + "\r\n"
				+ "<p  align=\"center\" style=\"padding: 1% 5%;line-height: 40px;text-align: justify;\">\r\n"
				+ "<span class=\"hindi-heading\"> vuqeksfnr </span><br/>\r\n"
				+ "<span class=\"hindi-heading\"> ftyk ifj;kstuk leU‍o;d </span><br/>\r\n" + "</p> \r\n"
				+ "<p style=\"margin-left: 60%;padding: 1% 5%;line-height: 40px;text-align: justify;\">\r\n"
				+ "<span class=\"hindi-heading\">lR‍;kfir</span><strong></strong> <br/>\r\n"
				+ "<span class=\"hindi-heading\">uke </span><strong>- " + profileBean.getUser().getName()
				+ "</strong> <br/>\r\n" + "<span class=\"hindi-heading\">fodkl[kaM L‍=ksr leU‍o;d</span>\r\n" + "\r\n"
				+ "</p>\r\n" + "</div>";

		response += "</body>\n" + "</html>" + " ";
		// logger.info("----------------responseresponse---------------"+response);
		return response;
	}

	private String generateDeclarationHtmlDistrict(ProfileBean profileBean) {
		Map<String, String> map = getUserDataFromCertificate(profileBean.getCertificate());
		String response = "";

		response += "<html>\n" + "<head>\n"
				+ "<meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\"/>\n"
				+ "<style type=\"text/css\">\n" + "            \n" + "			.hindi-heading{\n"
				+ "				font-family: \"Kruti Dev 010\";\n" + "				font-size: 20px;\n"
				+ "				font-weight:bold;\n" + "				font-style:normal;\n" + "				}\n"
				+ "			.hindi-data{\n" + "				font-family: \"Kruti Dev 010\";\n"
				+ "				font-size: 20px;\n" + "				}\n" + "			body{\n"
				+ "				font-family: arial, sans-serif;font-size: 16px;\n"
				+ "				font-style:normal;\n" + "				} \n" + "            table.detail-tbl{\n"
				+ "                border-collapse: collapse;      \n" + "            }\n"
				+ "            table.detail-tbl td.cn{\n" + "                text-align: center;\n" + "            }\n"
				+ "            table.detail-tbl th{\n" + "                text-align: center;\n" + "            }\n"
				+ "            table.detail-tbl th.rotate {\n" + "                /* FF3.5+ */\n"
				+ "                -moz-transform: rotate(-90.0deg);\n" + "                /* Opera 10.5 */\n"
				+ "                -o-transform: rotate(-90.0deg);\n" + "                /* Saf3.1+, Chrome */\n"
				+ "                -webkit-transform: rotate(-90.0deg);\n" + "                /* IE6,IE7 */\n"
				+ "                filter: progid: DXImageTransform.Microsoft.BasicImage(rotation=0.083);\n"
				+ "                /* IE8 */\n"
				+ "                -ms-filter: \"progid:DXImageTransform.Microsoft.BasicImage(rotation=0.083)\";\n"
				+ "                /* Standard */\n" + "                transform: rotate(-90.0deg);            }\n"
				+ "            @media print\n" + "            {\n" + "                table { page-break-after:auto }\n"
				+ "                tr    { page-break-inside:avoid; page-break-after:auto }\n"
				+ "                td    { page-break-inside:avoid; page-break-after:auto }\n"
				+ "                div    { page-break-inside:avoid; page-break-after:auto }\n"
				+ "                thead { display:table-header-group }\n"
				+ "                tfoot { display:table-footer-group }\n"
				+ "                body{padding: 0px; margin: 0px; } \n" + "            }\n"
				+ "            table.detail-tbl tr td table.inner-tbl{\n"
				+ "                border-collapse: collapse;                  \n" + "            }  \n"
				+ "            table.detail-tbl tr td.small{\n" + "            }\n"
				+ "            table.detail-tbl tr td table.inner-tbl th,table.detail-tbl tr td table.inner-tbl td,table.inner-tbl td,table.inner-tbl th{\n"
				+ "                padding: 5px;\n" + "                border: 1px solid black;\n" + "            }\n"
				+ "            table.inner-tbl h1.title{\n" + "                padding: 0px; margin: 0px;\n"
				+ "            }\n" + "			.left{\n" + "				text-align:left;\n" + "			}\n"
				+ "			.right{\n" + "				text-align:right;\n" + "			}\n"
				+ "			.my-center{\n" + "				text-align: center;\n" + "			}\n"
				+ "			.estAmount td { padding: 5px; }\n" + "			.bg-image-tbl { \n"
//	                + "				background: url(\"https://sankalp.mpcz.in/NSC/resources/img/watermark_mpmkvvcl.png\");\n"
				+ "				background-repeat:no-repeat;\n" + "    			background-position:center center;	\n"
				+ "				}\n" + "					\n" + "				\n" + "        </style>\n" + "</head>\n"
				+ "<body>\n";
		response += "<div style=\"padding: 1%;border: solid 1px #e3e2e2;\">\r\n"
				+ "<h3 align=\"center\" class=\"hindi-heading\" style=\"text-align: center;\"> 	l= 2020-21 </h3>\r\n"
				+ "<h3 align=\"center\" class=\"hindi-heading\" style=\"text-align: center;\"> 	x.kos'k forj.k mi;ksfxrk çek.k i= </h3>\r\n"
				+ "<p  align=\"center\" style=\"padding: 5%;text-align: justify;\">\r\n"
				+ "<span class=\"hindi-heading\">l= 2020-21 es jkT‍; xzkeh.k vkthfodk fe'ku ds varxZr ftyk </span><strong>"
				+ profileBean.getOffice().getLocation().getDistrict().getDemoGraphyNameEnglish()
				+ "</strong><span class=\"hindi-heading\"> es </span><strong>"
				+ profileBean.getUserDepartment().getShgName()
				+ "</strong><span class=\"hindi-heading\"> L‍o lgk;rk lewgksa dks x.kos'k çnk; gsrq dqy </span><strong>"
				+ profileBean.getUserDepartment().getAllotedAmount()
				+ "</strong><span class=\"hindi-heading\"> jkf'k miyC‍/k djkbZ xbZ FkhA lacaf/kr L‍o lgk;rk lewg ds }kjk </span><strong>"
				+ profileBean.getUserDepartment().getUseAmount()
				+ "</strong><span class=\"hindi-heading\"> jkf'k dk mi;ksx dj fy;k x;k gSA  </span>\r\n" + "</p> \r\n"
				+ "\r\n" + "\r\n" + "\r\n" + "<p style=\"margin-left: 45%;padding: 1% 5%;text-align: left;\">\r\n"
				+ "<span class=\"hindi-heading\">çHkkjh vf/kdkjh </span><strong></strong> <br/>\r\n"
				+ "<span class=\"hindi-heading\">uke </span><strong>- " + profileBean.getUser().getName()
				+ "</strong> <br/>\r\n" + "<span class=\"hindi-heading\">in </span><strong>- "
				+ profileBean.getDesignation() + "</strong> <br/>\r\n"
				+ "<span class=\"hindi-heading\">jkT‍; xzkeh.k vkthfodk fe'ku ftyk </span><strong>- "
				+ profileBean.getOffice().getLocation().getDistrict().getDemoGraphyNameEnglish() + "</strong> \r\n"
				+ "\r\n" + "</p>\r\n" + "<p style=\"margin-left: 45%;padding: 3% 5% 1% 5%;text-align: justify;\">\r\n"
				+ "<span>Signature</span>\r\n" + "</p>\r\n" + "\r\n" + "</div>";

		response += "</body>\n" + "</html>" + " ";
		// logger.info("----------------responseresponse---------------"+response);
		return response;
	}

	@Override
	public String downloadDeclarationFile(Long id) {
		String image = null;
		Users user = userRepository.findByIdAndStatus(id, Constants.STATUS_ACTIVE);
		if (user != null) {
			image = documentsSignedDeclarationPath + "/" + "declaration_" + id + ".pdf";
		}
		return image;
	}

	@Override
	public List<SchoolSessionMasterMshikshaBean> fetchSessionDetailsMsiksha() {
		// TODO Auto-generated method stub
		return null;
	}
//*********************get all roles*******************

	@Override
    public List<RoleBean> fetchAllRoles() {
        List<Role> roles = roleRepository.findAllByOrderByRoleNameAsc();

        List<RoleBean> roleBeans = new ArrayList<>();
        for (Role r : roles) {
            roleBeans.add(new RoleBean(r.getRoleCode(), r.getRoleName()));
        }
        return roleBeans;
    }
//*****************************************************	 
 
	/*
	 * @Override public void updateCache() { // TODO Auto-generated method stub
	 * 
	 * }
	 */
	/*
	 * @Override public InitiateDraftOrderFileBean
	 * fetchInitiateDraftOrderFileByFileId(Long fileId) {
	 * 
	 * InitiateDraftOrderFile initiateDraftOrderFileEntity =
	 * initiateDraftOrderFileRepository.findByFileId(fileId);
	 * InitiateDraftOrderFileBean initiateDraftOrderFileBean =
	 * convertService.convertInitiateDraftOrderFileEntityToBean(
	 * initiateDraftOrderFileEntity); return initiateDraftOrderFileBean; }
	 * 
	 * @Override public String downloadDraftOrderFile(Long id) { String image =null;
	 * InitiateDraftOrderFile initiateDraftOrderFile =
	 * initiateDraftOrderFileRepository.findByFileId(id); if(initiateDraftOrderFile
	 * != null) { image= documentDraftOrderPath +
	 * initiateDraftOrderFile.getFile_name(); } return image; }
	 */

}
