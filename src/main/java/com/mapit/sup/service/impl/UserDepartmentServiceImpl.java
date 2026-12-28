package com.mapit.sup.service.impl;

import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import jakarta.transaction.Transactional;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.mapit.sup.bean.DemographyBean;
import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.bean.UserDepartmentBean;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.dao.CommonDAO;
import com.mapit.sup.entity.Office;
import com.mapit.sup.entity.Role;
import com.mapit.sup.entity.UserDepartment;
import com.mapit.sup.entity.Users;
import com.mapit.sup.exception.SUPBusinessException;
import com.mapit.sup.repository.OfficeRepository;
import com.mapit.sup.repository.RoleRepository;
import com.mapit.sup.repository.SubDepartmentRepository;
import com.mapit.sup.repository.UserDepartmentRepository;
import com.mapit.sup.repository.UserRepository;
import com.mapit.sup.service.CommonService;
import com.mapit.sup.service.ConvertService;
import com.mapit.sup.service.DemographyService;
import com.mapit.sup.service.MobileSharingValidationService;
import com.mapit.sup.service.NotificationService;
import com.mapit.sup.service.OfficeService;
import com.mapit.sup.service.UserDepartmentService;
import com.mapit.sup.service.UserService;
import com.mapit.sup.trade.entity.Warehouse;
import com.mapit.sup.trade.enums.SmsEvent;
import com.mapit.sup.trade.repository.WarehouseRepository;
import com.mapit.sup.trade.service.SendSmsMessageNotifications;
import com.mapit.sup.util.CertificateUtil;
import com.mapit.sup.util.SHAHashingUtil;

@Service
public class UserDepartmentServiceImpl implements UserDepartmentService {

	public static final Logger logger = LoggerFactory.getLogger(UserDepartmentServiceImpl.class);

	@Autowired
	UserDepartmentRepository userDepartmentRepository;

	@Autowired
	WarehouseRepository warehouseRepository;

	@Autowired
	RoleRepository roleRepository;

	@Autowired
	UserRepository userRepository;

	@Autowired
	NotificationService notificationService;

	@Autowired
	private SendSmsMessageNotifications sendSmsMessageNotifications;

	@Autowired
	SubDepartmentRepository subDepartmentRepository;

	@Autowired
	OfficeService officeService;

	@Autowired
	OfficeRepository officeRepository;

	@Autowired
	private UserService userService;

	@Autowired
	CommonDAO commonDAO;

	@Autowired
	ConvertService convertService;

	@Autowired
	CommonService commonService;

	@Autowired
	DemographyService demographyService;
	@Autowired
	UserDepartmentRepository UserDepartmentRepository;

	@Autowired
	private MobileSharingValidationService mobileSharingValidationService;

	private String[] statusActiveVerification = new String[] { Constants.STATUS_ACTIVE };

	@Override
	public List<UserDepartmentBean> getMyDepartmentUser(Pageable pageable, ProfileBean userProfileBean,
			Map<String, String> requestMap) {
		List<UserDepartmentBean> beanList = new ArrayList<>();
		try {
			// String roleName = user.getAuthorities().toString();
			// String userName = user.getUsername();
			// ProfileBean userProfileBean = commonService.getLoggedInUserDetails(user);

			// fetch Search List
			// DemoGraphyJson json = demographyService.getDemoGraphyNextLevel(
			// userProfileBean.getOffice().getSubDepartment(),userProfileBean.getOffice().getDemography());
			List<DemographyBean> DemographyBeanList = new ArrayList<DemographyBean>();// json.getAaData();

			// int maxLimit = (pageable.getPageSize() * pageable.getPageNumber()) == 0 ?
			// pageable.getPageSize(): (pageable.getPageSize() * pageable.getPageNumber());
			String orderBy = "";
			String order = " ASC ";

			Long index = (long) (pageable.getPageNumber() * pageable.getPageSize());

			beanList = commonDAO.getUserDepartmentList(pageable, userProfileBean, DemographyBeanList, requestMap);

		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Exception Occured while fetching Merchant List " + e);
		}
		return beanList;
	}

	@Override
	@Transactional(rollbackOn = Exception.class)
	public String addDepartmentUser(ProfileBean userProfileBean, UserDepartmentBean userDepartmentBean)
			throws SUPBusinessException {
		try {
			// Basic null check
			if (userDepartmentBean == null || userDepartmentBean.getUser() == null) {
				return "Invalid request";
			}

			final String selectedType = (userDepartmentBean.getSelectedUserType() == null) ? "department"
					: userDepartmentBean.getSelectedUserType().trim().toLowerCase();

			// ==========================
			//  SHG specific validations
			// ==========================
			if ("shg".equals(selectedType)) {

				// SHG Group Code mandatory
				if (userDepartmentBean.getShgGroupCode() == null
						|| userDepartmentBean.getShgGroupCode().trim().isEmpty()) {
					return "SHG Group Code is required";
				}

				// SHG Name mandatory
				if (userDepartmentBean.getUser().getName() == null
						|| userDepartmentBean.getUser().getName().trim().isEmpty()) {
					return "SHG Name is required";
				}

				// SHG Mobile mandatory (OTP / SMS)
				if (userDepartmentBean.getUser().getMobileNo() == null
						|| userDepartmentBean.getUser().getMobileNo().trim().isEmpty()) {
					return "Mobile No. is required for SHG user";
				}
			}

			final String mobile = userDepartmentBean.getUser().getMobileNo();

			// Username base
			final String toCheckUsername = "shg".equals(selectedType)
					? "SHG" + userDepartmentBean.getShgGroupCode().trim()
					: mobile;

			Users userExits = null;

			// =====================================
			//  Duplicate check: SHG vs others
			// =====================================
			if ("shg".equals(selectedType)) {

				userExits = userRepository.findByUsername(toCheckUsername);
				if (userExits != null) {
					return "SHG Group Code already exists";
				}
			} else {

				if (mobile == null || mobile.trim().isEmpty()) {
					return "Mobile No. is required";
				}

				String targetRole = Constants.ROLE_DEPARTMENT;
				if ("warehouse".equals(selectedType)) {
					targetRole = Constants.ROLE_WAREHOUSE;
				} else if ("ruralmart".equals(selectedType)) {
					targetRole = Constants.ROLE_RURALMART;
				}

				String mobileError = mobileSharingValidationService.validateMobileForRole(mobile.trim(), targetRole);
				if (mobileError != null) {
					return mobileError;
				}

				// ********************* old mobile duplicate check (replaced by rule table) ******************************
				// userExits = userService.findByUserNameOrMobileNo(toCheckUsername, mobile);
				//
				// if (userExits != null) {
				// 	if ("warehouse".equals(selectedType)) {
				// 		return "Mobile No. already exists for Warehouse user";
				// 	} else if ("ruralmart".equals(selectedType)) {
				// 		return "Mobile No. already exists for RuralMart user";
				// 	} else {
				// 		return "Mobile No. already exists";
				// 	}
				// }
				// ************************************************************************
			}

			// =========================================================================
			//  NEW LOGIC: Active User Check per Office/Warehouse (Before saving User)
			// =========================================================================
			Long targetOfficeId = null;

			if ("warehouse".equals(selectedType)) {
				if (userDepartmentBean.getWarehouseId() == null || userDepartmentBean.getWarehouseId() == 0) {
					return "Warehouse ID is required";
				}
				Optional<Warehouse> w = warehouseRepository.findById(userDepartmentBean.getWarehouseId());
				if (w.isPresent() && w.get().getOffice() != null) {
					targetOfficeId = w.get().getOffice().getOfficeId();
				} else {
					return "Invalid Warehouse or Office details not found";
				}
			} 
			else if ("department".equals(selectedType)) {
				// Department/District/Block validation
				if (userDepartmentBean.getOffice() == null || userDepartmentBean.getOffice().getOfficeId() == null || userDepartmentBean.getOffice().getOfficeId() == 0) {
					return "Office is required for Department User";
				}
				targetOfficeId = userDepartmentBean.getOffice().getOfficeId();
			}

			Office departmentOffice = null;
			Long departmentDemoId = null;
			if ("department".equals(selectedType) && targetOfficeId != null) {
				departmentOffice = officeRepository.findByOfficeId(targetOfficeId);
				if (departmentOffice == null || departmentOffice.getDemographyId() == null) {
					return "Invalid Office or demography details not found";
				}
				departmentDemoId = departmentOffice.getDemographyId();
			}

			
			if (targetOfficeId != null) {
				boolean isUserActiveInOffice = userDepartmentRepository.existsActiveUserByOfficeId(targetOfficeId, Constants.STATUS_ACTIVE);
				
				if (isUserActiveInOffice) {
					if ("warehouse".equals(selectedType)) {
						return "An active user already exists for this Warehouse. Please deactivate the current user to add a new one.";
					} else {
						return "An active user already exists for this Office. Please deactivate the current user to add a new one.";
					}
				}
			}
			// =========================================================================

			// ==========================
			//  User entity mapping
			// ==========================
			Users userAdd = new Users();
			userAdd = convertService.userBeanToEntity(userAdd, userDepartmentBean.getUser());

			String generatedUsername;
			if ("shg".equals(selectedType)) {
				generatedUsername = "SHG" + userDepartmentBean.getShgGroupCode().trim();
			} else if ("warehouse".equals(selectedType)) {
				String uniqueCount = commonService.fetchUserNameCount();
				generatedUsername = "WR" + uniqueCount;
			}
			// **************rural mart user creation***************
			else if ("ruralmart".equals(selectedType)) {
				String uniqueCount = commonService.fetchUserNameCount();
				generatedUsername = "RM" + uniqueCount;
			}
			// *********************************************************
			else {
				String uniqueCount = commonService.fetchUserNameCount();
				String prefix = (userProfileBean != null && userProfileBean.getOffice() != null
						&& userProfileBean.getOffice().getSubDepartment() != null
						&& userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode() != null)
								? userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()
								: "DP";
				generatedUsername = prefix + uniqueCount;
			}
			userAdd.setUsername(generatedUsername);

			// ==========================
			// Password generation
			// ==========================
			String rawPassword = SHAHashingUtil.generatePassword();
			PasswordEncoder encoder = new BCryptPasswordEncoder();
			String encodedPassword = encoder.encode(SHAHashingUtil.encryptPassword(rawPassword));
			userAdd.setPassword(encodedPassword);
			userAdd.setVerificationRandomString(rawPassword);

			// ==========================
			// Roles mapping
			// ==========================
			Set<Role> roles = new HashSet<>();
			if ("shg".equals(selectedType)) {
				roles.add(roleRepository.findById(Constants.ROLE_SHG).get());
			} else if ("warehouse".equals(selectedType)) {
				roles.add(roleRepository.findById(Constants.ROLE_WAREHOUSE).get());
			}
			// *******************rural mart role mapping*********************
			else if ("ruralmart".equals(selectedType)) {
				roles.add(roleRepository.findById(Constants.ROLE_RURALMART).get());
			}

			// ***************************************************************
			else {
				roles.add(roleRepository.findById(Constants.ROLE_DEPARTMENT).get());
			}
			userAdd.setRoles(roles);

			if ("warehouse".equals(selectedType)) {
				// Login session demography comes from users.district — MP state id
				userAdd.setDistrict(String.valueOf(Constants.MADHYA_PRADESH_STATE_DEMOGRAPHY_ID));
			} else if ("department".equals(selectedType) && departmentDemoId != null) {
				// Login session demography = office demography (district or block id)
				userAdd.setDistrict(String.valueOf(departmentDemoId));
			}

			userAdd = userRepository.save(userAdd);

			// ==========================
			//  UserDepartment mapping
			// ==========================
			UserDepartment ud = new UserDepartment();
			ud.setUserId(userAdd.getId());
			ud = convertService.convertUserDepartmentBeanToEntity(ud, userDepartmentBean);

			ud.setApproveCertificate("N");
			ud.setSignStatus(1L);
			ud.setDeclaration(true);
			ud.setIsFinanceUser(0L);

			if (targetOfficeId != null) {
				ud.setOfficeId(targetOfficeId);
			}

			if ("department".equals(selectedType) && departmentDemoId != null) {
				ud.setDemographyId(departmentDemoId);
				Long subDeptId = userDepartmentBean.getOffice() != null
						? userDepartmentBean.getOffice().getSubDepartmentId()
						: null;
				if (subDeptId == null || subDeptId == 0L) {
					subDeptId = 2L;
				}
				ud.setSubDepartmentId(subDeptId);
			}

			ud = userDepartmentRepository.save(ud);

			UserDepartmentBean addedUserBean = convertService.convertUserDepartmentEntityToBean(ud);

			if ("shg".equals(selectedType)) {
				try {
					sendSmsMessageNotifications.sendSmsMessage(
							SmsEvent.SHG_REGISTRATION_APPROVED_LOGIN,
							"en",
							userAdd.getMobileNo(),
							List.of(
									userAdd.getUsername() != null ? userAdd.getUsername() : "",
									rawPassword != null ? rawPassword : ""));
				} catch (Exception smsEx) {
					logger.error("Failed to send SHG_REGISTRATION_APPROVED_LOGIN SMS for username={}",
							userAdd.getUsername(), smsEx);
				}
			} else {
				notificationService.sendDepartmentUserRegistrationNotification(userProfileBean, userAdd, addedUserBean,
						rawPassword);
			}

			return null;
		} catch (Exception e) {
			logger.error("Exception while creating user (dept/warehouse/shg): ", e);
			throw new SUPBusinessException(e.getMessage());
		}
	}
	/*
	 * @Override
	 * 
	 * @Transactional(rollbackOn = Exception.class) public String
	 * addDepartmentUser(ProfileBean userProfileBean, UserDepartmentBean
	 * userDepartmentBean) throws SUPBusinessException { try {
	 * 
	 * Users userExits =
	 * userService.findByUserNameOrMobileNo(userDepartmentBean.getUser().getMobileNo
	 * (),userDepartmentBean.getUser().getMobileNo());
	 * 
	 * if (userExits != null) { return "Mobile No. already exists"; } else { Users
	 * userAdd = new Users();
	 * 
	 * userAdd =
	 * convertService.userBeanToEntity(userAdd,userDepartmentBean.getUser()) ;
	 * //userAdd.setUsername(username); String uniqueCount =
	 * commonService.fetchUserNameCount(); String username =
	 * userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode()+""+
	 * uniqueCount; userAdd.setUsername(username); String password =
	 * SHAHashingUtil.generatePassword(); PasswordEncoder passwordEncoder = new
	 * BCryptPasswordEncoder(); String encodedPassword =
	 * passwordEncoder.encode(SHAHashingUtil.encryptPassword(password));
	 * userAdd.setPassword(encodedPassword);
	 * userAdd.setVerificationRandomString(password); Set<Role> roles = new
	 * HashSet<>(); roles.add(roleRepository.findOne(Constants.ROLE_DEPARTMENT));
	 * userAdd.setRoles(roles); userAdd = userRepository.save(userAdd);
	 * 
	 * UserDepartment userDepartment =new UserDepartment();
	 * userDepartment.setUserId(userAdd.getId()); UserDepartment
	 * userDepartmentEntity =
	 * convertService.convertUserDepartmentBeanToEntity(userDepartment,
	 * userDepartmentBean);
	 * 
	 * userDepartmentEntity.setApproveCertificate("N");
	 * userDepartmentEntity.setSignStatus(1L);
	 * userDepartmentEntity.setDeclaration(true);
	 * userDepartmentEntity.setIsFinanceUser(0L); userDepartmentEntity
	 * =userDepartmentRepository.save(userDepartmentEntity); UserDepartmentBean
	 * addedUserBean =
	 * convertService.convertUserDepartmentEntityToBean(userDepartmentEntity);
	 * notificationService.sendDepartmentUserRegistrationNotification(
	 * userProfileBean,userAdd,addedUserBean, password); return null; } } catch
	 * (Exception e) { logger.error("An exception occurred.", e); throw new
	 * SUPBusinessException(e.getMessage()); }
	 * 
	 * }
	 */

	@Override
	public int getMyDepartmentUserRowCount(Pageable pageable, ProfileBean userProfileBean,
			Map<String, String> requestMap) {
		int rowCounts = 0;
		try {
			// fetch Search List
			// DemoGraphyJson json =
			// demographyService.getDemoGraphyByTypeId(Constants.DEMOGRAPHY_TYPEID_VILLAGE,userProfileBean.getOffice().getDemography());
			List<DemographyBean> DemographyBeanList = new ArrayList<DemographyBean>();// json.getAaData();
			rowCounts = commonDAO.getMyDepartmentUserRowCount(pageable, userProfileBean, DemographyBeanList,
					requestMap);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Exception Occured while fetching getMyDepartmentUserRowCount " + e);
		}
		return rowCounts;
	}

	@Override
	public UserDepartmentBean getCertificateDetailsByUserId(Long userId) {
		// List<SchoolClassDetailsBean> beanList = new ArrayList<>();
		UserDepartmentBean udb = new UserDepartmentBean();
		UserDepartment ud = UserDepartmentRepository.findByUserId(userId);
		if (ud.getCertificate() != null) {
			String userCertificate = null;

			if (userCertificate == null || StringUtils.isEmpty(userCertificate)) {
				userCertificate = ud.getCertificate();
				X509Certificate userCert = CertificateUtil.getX509Certificate(userCertificate);
				logger.debug("Issuer Name : " + userCert.getIssuerX500Principal() + "SerialNumber : "
						+ userCert.getSerialNumber() + "Certificate subject: " + userCert.getSubjectDN()
						+ "Certificate issuer: " + userCert.getIssuerDN());
				Map<String, String> certificateMap = new LinkedHashMap<String, String>();
				certificateMap.put("Issuer Name",
						StringUtils.substringBefore(userCert.getIssuerX500Principal().getName(), ","));
				certificateMap.put("Certificate Subject",
						StringUtils.substringBefore(userCert.getSubjectDN().getName(), ","));
				certificateMap.put("Serial Number", userCert.getSerialNumber().toString());
				certificateMap.put("Certificate Issuer", userCert.getIssuerDN().getName());
				udb.setCertificateData(certificateMap);
				// udb.setIssuerName(StringUtils.substringBefore(userCert.getIssuerX500Principal().getName(),
				// ","));
				// udb.setCertificatesubject(StringUtils.substringBefore(userCert.getSubjectDN().getName(),
				// ","));
			}

		}

		return udb;
	}
}
