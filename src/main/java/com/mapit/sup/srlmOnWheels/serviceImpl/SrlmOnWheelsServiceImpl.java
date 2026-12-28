package com.mapit.sup.srlmOnWheels.serviceImpl;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.mapit.sup.bean.ResponseObject;
import com.mapit.sup.bean.ServiceProviderRequestBean;
import com.mapit.sup.bean.UserBean;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.dto.ShgDetailsResponseDto;
import com.mapit.sup.dto.VerifyShgResponseDto;
import com.mapit.sup.entity.SrlmShgMember;
import com.mapit.sup.entity.Users;
import com.mapit.sup.repository.SrlmShgMemberRepository;
import com.mapit.sup.repository.UserRepository;
import com.mapit.sup.service.CommonService;
import com.mapit.sup.service.MobileSharingValidationService;
import com.mapit.sup.service.UserService;
import com.mapit.sup.srlmOnWheels.constants.AssignmentStatus;
import com.mapit.sup.srlmOnWheels.dto.AssignmentActionResponseDTO;
import com.mapit.sup.srlmOnWheels.dto.CancelServiceRequestDTO;
import com.mapit.sup.srlmOnWheels.dto.ChangePasswordRequest;
import com.mapit.sup.srlmOnWheels.dto.ChangePasswordResponse;
import com.mapit.sup.srlmOnWheels.dto.CreateServiceRequestDTO;
import com.mapit.sup.srlmOnWheels.dto.CustomerServicesListDTO;
import com.mapit.sup.srlmOnWheels.dto.ProviderRatingResponseDTO;
import com.mapit.sup.srlmOnWheels.dto.ReviewDTO;
import com.mapit.sup.srlmOnWheels.dto.SamagraDetailsDto;
import com.mapit.sup.srlmOnWheels.dto.ServiceFeedbackDTO;
import com.mapit.sup.srlmOnWheels.dto.ServiceMappingDto;
import com.mapit.sup.srlmOnWheels.dto.ServiceProviderAssignmentResponseDTO;
import com.mapit.sup.srlmOnWheels.dto.ServiceProviderDTO;
import com.mapit.sup.srlmOnWheels.dto.ServiceProviderProfileUpdateRequest;
import com.mapit.sup.srlmOnWheels.dto.ServiceRequestAssignmentDto;
import com.mapit.sup.srlmOnWheels.dto.ServiceRequestStatusDTO;
import com.mapit.sup.srlmOnWheels.dto.ServiceUpdateDto;
import com.mapit.sup.srlmOnWheels.dto.SpServicesListDto;
import com.mapit.sup.srlmOnWheels.entity.ServiceFeedback;
import com.mapit.sup.srlmOnWheels.entity.ServiceCategoryMaster;
import com.mapit.sup.srlmOnWheels.entity.ServiceMaster;
import com.mapit.sup.srlmOnWheels.entity.ServiceSubcategoryMaster;
import com.mapit.sup.srlmOnWheels.entity.ServiceProvider;
import com.mapit.sup.srlmOnWheels.entity.ServiceProviderSamagra;
import com.mapit.sup.srlmOnWheels.entity.ServiceProviderServices;
import com.mapit.sup.srlmOnWheels.entity.ServiceRequest;
import com.mapit.sup.srlmOnWheels.entity.ServiceRequestAssignment;
import com.mapit.sup.srlmOnWheels.entity.ServiceRequestStatus;
import com.mapit.sup.srlmOnWheels.repository.ServiceFeedbackRepository;
import com.mapit.sup.srlmOnWheels.repository.ServiceCategoryMasterRepository;
import com.mapit.sup.srlmOnWheels.repository.ServiceMasterRepository;
import com.mapit.sup.srlmOnWheels.repository.ServiceSubcategoryMasterRepository;
import com.mapit.sup.srlmOnWheels.repository.ServiceProviderRepository;
import com.mapit.sup.srlmOnWheels.repository.ServiceProviderSamagraRepository;
import com.mapit.sup.srlmOnWheels.repository.ServiceProviderServicesRepository;
import com.mapit.sup.srlmOnWheels.repository.ServiceRequestAssignmentRepository;
import com.mapit.sup.srlmOnWheels.repository.ServiceRequestRepository;
import com.mapit.sup.srlmOnWheels.repository.ServiceRequestStatusRepository;
import com.mapit.sup.srlmOnWheels.service.SrlmOnWheelsService;
import com.mapit.sup.trade.entity.Customer;
import com.mapit.sup.trade.entity.FinancialYear;
import com.mapit.sup.trade.enums.WhatsappEvent;
import com.mapit.sup.trade.exception.BadRequestException;
import com.mapit.sup.trade.repository.CustomerRepository;
import com.mapit.sup.trade.repository.FinancialYearRepository;
import com.mapit.sup.trade.service.SendWhatsappMessageNotifications;
import com.mapit.sup.trade.service.UserPasswordHistoryService;
import com.mapit.sup.util.SUPUtil;

@Service
public class SrlmOnWheelsServiceImpl implements SrlmOnWheelsService {

	@Autowired
	SrlmShgMemberRepository srlmShgMemberRepository;

	@Autowired
	ServiceProviderRepository serviceProviderRepository;

	@Autowired
	UserService userService;

	@Autowired
	FinancialYearRepository financialYearRepository;

	@Autowired
	UserRepository userRepository;

	@Autowired
	UserPasswordHistoryService userPasswordHistoryService;

	@Autowired
	private SendWhatsappMessageNotifications sendWhatsappMessageNotifications;

	@Value("${service.document.base-dir}")
	private String serviceDocumentBaseDir;

	@Autowired
	private ServiceMasterRepository serviceMasterRepository;

	@Autowired
	private ServiceCategoryMasterRepository serviceCategoryMasterRepository;

	@Autowired
	private ServiceSubcategoryMasterRepository serviceSubcategoryMasterRepository;

	@Autowired
	private CustomerRepository customerRepository;

	@Autowired
	private ServiceRequestRepository serviceRequestRepository;

	@Autowired
	private ServiceRequestAssignmentRepository serviceRequestAssignmentRepository;

	@Autowired
	private CommonService commonService;

	@Autowired
	private ServiceFeedbackRepository serviceFeedbackRepository;

	public static final Logger logger = LoggerFactory.getLogger(SrlmOnWheelsServiceImpl.class);

	@Autowired
	private ServiceProviderSamagraRepository samagraRepository;

	@Autowired
	private ServiceProviderServicesRepository serviceRepository;

	@Autowired
	private ServiceRequestStatusRepository serviceRequestStatusRepository;

    @Autowired
    private ServiceProviderServicesRepository spServicesRepository;

    @Autowired
    private ServiceRequestStatusRepository statusRepository;

	@Autowired
	private MobileSharingValidationService mobileSharingValidationService;

	
	@Transactional(rollbackFor = Exception.class)
	@Override
	public ResponseObject registerServiceProvider(ServiceProviderRequestBean bean, List<MultipartFile> files) {
		ResponseObject responseObject = new ResponseObject();
		try {
			// =========================================================
			// VALIDATION
			// =========================================================
			if (bean.getSamagraDetails() == null) {
				return fail(responseObject, "Samagra details required");
			}
			String samagraId = bean.getSamagraDetails().getSamagraId();
			if (samagraId == null || samagraId.trim().isEmpty()) {
				return fail(responseObject, "Samagra ID required");
			}
			if (bean.getMobileNo() == null || bean.getMobileNo().trim().isEmpty()) {
				return fail(responseObject, "Mobile number required");
			}

			// =========================================================
			// FIND EXISTING DATA
			// =========================================================
			ServiceProviderSamagra existingSamagra = samagraRepository.findBySamagraId(samagraId);
			ServiceProvider existingMobileProvider = serviceProviderRepository.findByMobileNo(bean.getMobileNo());

			boolean isRejectedSameProviderReRegister = existingSamagra != null
					&& existingSamagra.getServiceProvider() != null
					&& Integer.valueOf(3).equals(existingSamagra.getServiceProvider().getApprovalStatusId())
					&& existingMobileProvider != null
					&& existingMobileProvider.getId().equals(existingSamagra.getServiceProvider().getId());

			if (!isRejectedSameProviderReRegister) {
				String mobileError = mobileSharingValidationService.validateMobileForRole(
						bean.getMobileNo().trim(), Constants.ROLE_SERVICE_PROVIDER);
				if (mobileError != null) {
					return fail(responseObject, mobileError);
				}
			}

			// =========================================================
			// MOBILE VALIDATION (old - service provider table only)
			// =========================================================
			// if (existingMobileProvider != null) {
			// 	if (existingSamagra == null
			// 			|| !existingMobileProvider.getId().equals(existingSamagra.getServiceProvider().getId())) {
			// 		return fail(responseObject, "Mobile number already registered");
			// 	}
			// }

			// =========================================================
			// EXISTING PROVIDER FLOW
			// =========================================================
			if (existingSamagra != null) {
				ServiceProvider existingProvider = existingSamagra.getServiceProvider();
				if (existingProvider != null) {

					// APPROVED Check 
					if (existingProvider.getApprovalStatusId() == 2) {
						return fail(responseObject, "Provider already approved");
					}

					// PENDING Check 
					if (existingProvider.getApprovalStatusId() == 1) {
						return fail(responseObject, "Request already pending");
					}

					// REJECTED Flow -> UPDATE SAME ROW (ID = 3)
					if (existingProvider.getApprovalStatusId() == 3) {
						// ================= UPDATE PROVIDER =================
						existingProvider.setMobileNo(bean.getMobileNo());
						existingProvider.setBeneficiary(bean.getBeneficiary());
						existingProvider.setIsShg(bean.getIsShg());
						existingProvider.setShgMemberCode(bean.getShgMemberCode());
						existingProvider.setPincode(bean.getPincode());
						existingProvider.setPostOfficeName(bean.getPostOfficeName());
						existingProvider.setPresentStateId(bean.getPresentStateId());
						existingProvider.setPresentStateName(bean.getPresentStateName());
						existingProvider.setPresentDistrictId(bean.getPresentDistrictId());
						existingProvider.setPresentDistrictName(bean.getPresentDistrictName());
						existingProvider.setFullAddress(bean.getFullAddress());

						existingProvider.setApprovalStatusId(1); // Set to PENDING (1)
						existingProvider.setRejectRemark(null);
						existingProvider.setIsApproved(false);
						existingProvider.setIsAvailable(true);
						existingProvider.setStatus("ACTIVE");
						existingProvider.setIsMobileVerified(true);
						existingProvider.setIsEmailVerified(false);

						LocalDate td = java.time.LocalDate.now();
						Date currentDate = java.sql.Date.valueOf(td);
						FinancialYear currentFy = financialYearRepository.findByDate(currentDate);
						existingProvider.setFinancialYear(currentFy);

						existingProvider = serviceProviderRepository.save(existingProvider);

						// ================= UPDATE SAMAGRA =================
						SamagraDetailsDto samagraBean = bean.getSamagraDetails();
						existingSamagra.setSamagraId(samagraBean.getSamagraId());
						existingSamagra.setFirstName(samagraBean.getFirstName());
						existingSamagra.setMiddleName(samagraBean.getMiddleName());
						existingSamagra.setLastName(samagraBean.getLastName());
						existingSamagra.setGender(samagraBean.getGender());
						existingSamagra.setDob(samagraBean.getDob());
						existingSamagra.setEmailId(samagraBean.getEmailId());
						existingSamagra.setPermanentHomeAddress(samagraBean.getPermanentHomeAddress());
						existingSamagra.setPermanentDistrictName(samagraBean.getPermanentDistrictName());
						existingSamagra.setPermanentPincode(samagraBean.getPermanentPincode());
						existingSamagra.setPermanentStateName(samagraBean.getPermanentStateName());
						existingSamagra.setEducation(samagraBean.getEducation());
						existingSamagra.setIsResident(samagraBean.getIsResident());
						existingSamagra.setEkycStatus("PENDING");

						samagraRepository.save(existingSamagra);

						// DELETE OLD SERVICES
						serviceRepository.deleteByServiceProvider_Id(existingProvider.getId());

						// SAVE NEW SERVICES
						if (bean.getServices() != null && !bean.getServices().isEmpty()) {
							for (int i = 0; i < bean.getServices().size(); i++) {
								ServiceMappingDto serviceBean = bean.getServices().get(i);
								ServiceProviderServices service = new ServiceProviderServices();
								service.setServiceProvider(existingProvider);
								service.setServiceId(serviceBean.getServiceId());
								service.setCategoryId(serviceBean.getCategoryId());
								service.setSubcategoryId(serviceBean.getSubcategoryId());
								service.setServiceDescription(serviceBean.getServiceDescription());
								service.setServiceCost(serviceBean.getServiceCost());
								service.setGstPercent(serviceBean.getGstPercent());
								service.setSubscriptionAmount(serviceBean.getSubscriptionAmount());

								service.setApprovalStatusId(1); 
								service.setIsEnable(false);
								service.setRating(0.0);
								service.setTotalJobsCompleted(0);
								service = serviceRepository.save(service);

								
								if (files != null && files.size() > i && files.get(i) != null
										&& !files.get(i).isEmpty()) {
									MultipartFile file = files.get(i);
									Path dir = Paths.get(serviceDocumentBaseDir, String.valueOf(service.getId()));
									Files.createDirectories(dir);
									String originalName = file.getOriginalFilename();
									String ext = (originalName != null && originalName.contains("."))
											? originalName.substring(originalName.lastIndexOf("."))
											: "";
									String fileName = "document" + ext;
									Path target = dir.resolve(fileName);
									Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);
									String documentUrl = "/service-documents/" + service.getId() + "/" + fileName;
									service.setDocumentPath(documentUrl);
									serviceRepository.save(service);
								}
							}
						}
						responseObject.setStatus(true);
						responseObject.setFlag(true);
						responseObject.setMessage("Re-submitted successfully, waiting for approval");
						return responseObject;
					}
				}
			}

			// =========================================================
			// NEW REGISTRATION FLOW
			// =========================================================
			UserBean userBean = new UserBean();
			userBean.setUsername(bean.getMobileNo());
			userBean.setPassword(bean.getPassword());
			userBean.setMobileNo(bean.getMobileNo());
			userBean.setName(bean.getSamagraDetails().getFirstName() + " " + bean.getSamagraDetails().getMiddleName()
					+ " " + bean.getSamagraDetails().getLastName());
			userBean.setStatus(Constants.STATUS_INACTIVE);

			Users user = userService.addServiceProvider(userBean);

			// =========================================================
			// CREATE PROVIDER
			// =========================================================
			ServiceProvider provider = new ServiceProvider();
			provider.setUserId(user.getId());
			provider.setMobileNo(bean.getMobileNo());
			provider.setBeneficiary(bean.getBeneficiary());
			provider.setIsShg(bean.getIsShg());
			provider.setShgMemberCode(bean.getShgMemberCode());
			provider.setPincode(bean.getPincode());
			provider.setPostOfficeName(bean.getPostOfficeName());
			provider.setPresentStateId(bean.getPresentStateId());
			provider.setPresentStateName(bean.getPresentStateName());
			provider.setPresentDistrictId(bean.getPresentDistrictId());
			provider.setPresentDistrictName(bean.getPresentDistrictName());
			provider.setFullAddress(bean.getFullAddress());
			provider.setStatus("ACTIVE");
			provider.setTotalJobsCompleted(0);
			provider.setIsMobileVerified(true);
			provider.setIsEmailVerified(false);
			provider.setIsAvailable(true);
			provider.setIsApproved(false);

			provider.setApprovalStatusId(1); // Set to PENDING (1)
			provider.setRejectRemark(null);
			provider.setCreatedBy("SYSTEM");

			LocalDate td = java.time.LocalDate.now();
			Date currentDate = java.sql.Date.valueOf(td);
			FinancialYear currentFy = financialYearRepository.findByDate(currentDate);
			provider.setFinancialYear(currentFy);

			provider = serviceProviderRepository.save(provider);

			// =========================================================
			// SAVE SAMAGRA
			// =========================================================
			SamagraDetailsDto samagraBean = bean.getSamagraDetails();
			ServiceProviderSamagra samagra = new ServiceProviderSamagra();
			samagra.setServiceProvider(provider);
			samagra.setSamagraId(samagraBean.getSamagraId());
			samagra.setFirstName(samagraBean.getFirstName());
			samagra.setMiddleName(samagraBean.getMiddleName());
			samagra.setLastName(samagraBean.getLastName());
			samagra.setGender(samagraBean.getGender());
			samagra.setDob(samagraBean.getDob());
			samagra.setEmailId(samagraBean.getEmailId());
			samagra.setPermanentHomeAddress(samagraBean.getPermanentHomeAddress());
			samagra.setPermanentDistrictName(samagraBean.getPermanentDistrictName());
			samagra.setPermanentPincode(samagraBean.getPermanentPincode());
			samagra.setPermanentStateName(samagraBean.getPermanentStateName());
			samagra.setEducation(samagraBean.getEducation());
			samagra.setIsResident(samagraBean.getIsResident());
			samagra.setEkycStatus("PENDING");

			samagraRepository.save(samagra);

			// =========================================================
			// SAVE SERVICES
			// =========================================================
			if (bean.getServices() != null && !bean.getServices().isEmpty()) {
				for (int i = 0; i < bean.getServices().size(); i++) {
					ServiceMappingDto serviceBean = bean.getServices().get(i);
					ServiceProviderServices service = new ServiceProviderServices();
					service.setServiceProvider(provider);
					service.setServiceId(serviceBean.getServiceId());
					service.setCategoryId(serviceBean.getCategoryId());
					service.setSubcategoryId(serviceBean.getSubcategoryId());
					service.setServiceDescription(serviceBean.getServiceDescription());
					service.setServiceCost(serviceBean.getServiceCost());
					service.setGstPercent(serviceBean.getGstPercent());
					service.setSubscriptionAmount(serviceBean.getSubscriptionAmount());

					service.setApprovalStatusId(1); // Set to PENDING (1)
					service.setIsEnable(false);
					service.setRating(0.0);
					service.setTotalJobsCompleted(0);
					service = serviceRepository.save(service);

					// Document Upload handling
					if (files != null && files.size() > i && files.get(i) != null && !files.get(i).isEmpty()) {
						MultipartFile file = files.get(i);
						Path dir = Paths.get(serviceDocumentBaseDir, String.valueOf(service.getId()));
						Files.createDirectories(dir);
						String originalName = file.getOriginalFilename();
						String ext = (originalName != null && originalName.contains("."))
								? originalName.substring(originalName.lastIndexOf("."))
								: "";
						String fileName = "document" + ext;
						Path target = dir.resolve(fileName);
						Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);
						String documentUrl = "/service-documents/" + service.getId() + "/" + fileName;
						service.setDocumentPath(documentUrl);
						serviceRepository.save(service);
					}
				}
			}

			responseObject.setStatus(true);
			responseObject.setFlag(true);
			responseObject.setMessage("Registration successful, waiting for approval");

		} catch (Exception e) {
			e.printStackTrace();
			return fail(responseObject, "Error while registering provider");
		}
		return responseObject;
	}

	private ResponseObject fail(ResponseObject res, String msg) {

		res.setStatus(false);

		res.setMessage(msg);

		res.setFlag(false);

		return res;
	}

	@Override
	public ChangePasswordResponse changePassword(ChangePasswordRequest request) {

		ChangePasswordResponse response = new ChangePasswordResponse();

		org.springframework.security.core.userdetails.User principal = SUPUtil.getUserDetail();
		if (principal == null) {
			response.setStatus(false);
			response.setMessage("Not authenticated");
			return response;
		}

		Users user = userRepository.findByUsername(principal.getUsername());
		if (user == null) {
			response.setStatus(false);
			response.setMessage("User not found");
			return response;
		}

		// Ignore client-supplied userId — only the authenticated principal may change their password.
		if (request.getUserId() != null && !request.getUserId().equals(user.getId())) {
			logger.warn("[AUTH] wheels changepassword IDOR attempt principalId={} bodyUserId={}",
					user.getId(), request.getUserId());
		}

		if (request.getOldPassword() == null || request.getNewPassword() == null) {
			response.setStatus(false);
			response.setMessage("Old and New passwords are required");
			return response;
		}

		if (request.getOldPassword().equals(request.getNewPassword())) {
			response.setStatus(false);
			response.setMessage("New password cannot be the same as the old password");
			return response;
		}

		try {

			// Initialize password encoder
			PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

			if (!passwordEncoder.matches(request.getOldPassword(), user.getPassword())) {
				response.setStatus(false);
				response.setMessage("Old password is incorrect");
				return response;
			}

			// Encrypt and encode new password
			String encryptedPassword = passwordEncoder.encode(request.getNewPassword());

			// Update user details
			user.setPassword(encryptedPassword);
			user.setPasswordLastChanged(new Date());
			user.setForcePasswordChange("N");

			userRepository.save(user);

			// Save password history
			userPasswordHistoryService.savePassword(user.getId(), encryptedPassword);

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		// Send WhatsApp notification
		logger.info("sendWhatsappMessage CALLED | event={} | lang={} | mobile={} | vars={}",
				WhatsappEvent.PASSWORD_CHANGE_SUCCESSFUL, "en", user.getMobileNo(), Arrays.asList(user.getName()));

		sendWhatsappMessageNotifications.sendWhatsappMessage(WhatsappEvent.PASSWORD_CHANGE_SUCCESSFUL, "en",
				user.getMobileNo(), Arrays.asList(user.getName()));

		// Success response
		response.setStatus(true);
		response.setMessage("Password changed successfully");

		return response;
	}

	@Override
	public VerifyShgResponseDto verifyShg(String memberCode) {

		SrlmShgMember existing = srlmShgMemberRepository.findByShgMemberCode(memberCode);

		VerifyShgResponseDto res = new VerifyShgResponseDto();

		if (existing == null) {
			res.setIsShgMember(false);
			res.setStatus(false);
			res.setMessage("User is not Shg Member .");
			res.setShgData(null);
			return res;
		}

		res.setIsShgMember(true);
		res.setStatus(true);
		res.setMessage("Shg member found with member code " + memberCode);

		ShgDetailsResponseDto dto = new ShgDetailsResponseDto();
		dto.setMemberName(existing.getMemberName());
		dto.setMemberCode(existing.getShgMemberCode());
		dto.setDob(existing.getDob());
		dto.setShgJoiningDate(existing.getShgJoiningDate());
		dto.setGender(existing.getGender());

		res.setShgData(dto);

		return res;
	}

	@Override
	public ResponseObject getAvailableServicesListForCustomer() {

		ResponseObject res = new ResponseObject();

		try {
			User loginUser = SUPUtil.getUserDetail();
			if (loginUser == null || loginUser.getUsername() == null) {
				throw new BadRequestException("User not logged in");
			}

			Users user = userRepository.findByUsername(loginUser.getUsername());
			if (user == null) {
				throw new BadRequestException("User not found");
			}
			
			List<Object[]> records = serviceProviderRepository.getAvailableServicesListForCustomer(user.getId());
			List<CustomerServicesListDTO> response = new ArrayList<>();

			for (Object[] row : records) {
				CustomerServicesListDTO dto = new CustomerServicesListDTO();
				dto.setServiceId(row[0] != null ? ((Number) row[0]).longValue() : null);
			dto.setServiceName((String) row[1]);
				dto.setCategoryId(row[2] != null ? ((Number) row[2]).longValue() : null);
				dto.setCategoryName((String) row[3]);
				dto.setSubCategoryId(row[4] != null ? ((Number) row[4]).longValue() : null);
				dto.setSubCategoryName((String) row[5]);
				dto.setDistrictId(row[6] != null ? ((Number) row[6]).longValue() : null);
				dto.setDistrictName((String) row[7]);
				dto.setProviderCount(row[8] != null ? ((Number) row[8]).longValue() : 0L);
				response.add(dto);
			}

			res.setStatus(true);
			res.setMessage("Services fetched successfully");
			res.setObject(response);

		} catch (BadRequestException e) {
	     	res.setStatus(false);
			res.setMessage(e.getMessage());
		} catch (Exception e) {

			e.printStackTrace();
			res.setStatus(false);
			res.setMessage("Something went wrong");
		}

		return res;
	}

	@Override
	public List<ServiceProviderDTO> getProviders(Long serviceId) {

		if (serviceId == null) {
			throw new BadRequestException("Service ID required");
		}

		User loginUser = SUPUtil.getUserDetail();
		if (loginUser == null || loginUser.getUsername() == null) {
			throw new BadRequestException("User not logged in");
		}

		Users user = userRepository.findByUsername(loginUser.getUsername());
		if (user == null) {
			throw new BadRequestException("User not found");
		}

		Customer customer = customerRepository.findByUsers_Id(user.getId());
		if (customer == null) {
			throw new BadRequestException("Customer not found");
		}

		if (customer.getPresentDistrictId() == null) {
			throw new BadRequestException("Customer district not found");
		}

		if (!serviceMasterRepository.existsById(serviceId)) {
			throw new BadRequestException("Invalid service");
		}

		// need changes (add filter of isActive / paid)
		List<ServiceProviderServices> services = serviceRepository.getProvidersByServiceAndDistrict(serviceId,
				customer.getPresentDistrictId());

		if (services.isEmpty()) {
			return Collections.emptyList();
		}

		List<ServiceProviderDTO> response = new ArrayList<>();
		for (ServiceProviderServices sps : services) {
			ServiceProvider sp = sps.getServiceProvider();
			ServiceProviderSamagra samagra = samagraRepository.findByServiceProviderId(sp.getId()).orElse(null);
			ServiceProviderDTO dto = new ServiceProviderDTO();
			dto.setId(sp.getId());
			dto.setUserId(sp.getUserId());
			dto.setMobileNo(sp.getMobileNo());
			dto.setBeneficiary(sp.getBeneficiary());
			dto.setServiceId(sps.getServiceId());
			dto.setServiceCost(sps.getServiceCost());
			dto.setGstPercent(sps.getGstPercent());
			dto.setServiceDescription(sps.getServiceDescription());
			dto.setRating(sps.getRating());
			dto.setTotalJobsCompleted(sps.getTotalJobsCompleted());
			dto.setPresentDistrictId(sp.getPresentDistrictId());
			dto.setPresentDistrictName(sp.getPresentDistrictName());
			dto.setFullAddress(sp.getFullAddress());

			if (samagra != null) {
	     		dto.setFirstName(samagra.getFirstName());
				dto.setMiddleName(samagra.getMiddleName());
				dto.setLastName(samagra.getLastName());
				dto.setGender(samagra.getGender());
				dto.setSamagraId(samagra.getSamagraId());
			}
			response.add(dto);
		}
		return response;
	}

	@Transactional
	@Override
	public ResponseObject createServiceRequest(CreateServiceRequestDTO dto) {
		ResponseObject res = new ResponseObject();

		try {
			if (dto == null) {
				throw new BadRequestException("Request body is missing");
			}

			// ===================================================
			// LOGIN USER
			// ===================================================
			User userDetails = SUPUtil.getUserDetail();
			if (userDetails == null || userDetails.getUsername() == null) {
				throw new BadRequestException("User not logged in");
			}

			Users user = userRepository.findByUsername(userDetails.getUsername());
			if (user == null) {
				throw new BadRequestException("User not found");
			}

			if (!"ACTIVE".equalsIgnoreCase(user.getStatus())) {
				throw new BadRequestException("User not active");
			}

			// ===================================================
			// VALIDATIONS
			// ===================================================
			if (dto.getServiceId() == null) {
				throw new BadRequestException("Service ID required");
			}

			if (dto.getPreferredDate() == null || dto.getPreferredDate().isBefore(LocalDate.now())) {
				throw new BadRequestException("Invalid preferred date");
			}

			if (dto.getPreferredStartTime() == null || dto.getPreferredEndTime() == null) {
				throw new BadRequestException("Preferred time required");
			}

			if (!dto.getPreferredEndTime().isAfter(dto.getPreferredStartTime())) {
				throw new BadRequestException("Invalid time range");
			}

			if (!serviceMasterRepository.existsById(dto.getServiceId())) {
				throw new BadRequestException("Invalid service");
			}

			// ===================================================
			// OVERLAPPING CHECK
			// ===================================================
			List<Integer> activeStatuses = List.of(AssignmentStatus.PENDING, // 1
					AssignmentStatus.ACCEPTED, // 2
					AssignmentStatus.IN_PROGRESS // 4
			);

			boolean overlap = serviceRequestRepository.existsOverlappingRequest(user.getId(), dto.getServiceId(),
					dto.getPreferredDate(), dto.getPreferredStartTime(), dto.getPreferredEndTime(), activeStatuses);

			if (overlap) {
				throw new BadRequestException("You already have a request for this service in selected time slot");
			}

			Customer customer = customerRepository.findByUsers_Id(user.getId());
			if (customer == null) {
				throw new BadRequestException("Customer not found");
			}

			if (customer.getPresentDistrictId() == null) {
				throw new BadRequestException("Customer district not available");
			}

			Long districtId = customer.getPresentDistrictId();
			Long selectedProviderId = dto.getSelectedProviderId();
			List<ServiceProvider> providers = new ArrayList<>();

			// ===================================================
			// SPECIFIC PROVIDER CASE
			// ===================================================
			if (selectedProviderId != null) {
				ServiceProvider provider = serviceProviderRepository.findById(selectedProviderId)
						.orElseThrow(() -> new BadRequestException("Selected provider not found"));

				if (provider.getApprovalStatusId() != 2) {
					throw new BadRequestException("Selected provider is not approved");
				}

				boolean serviceExists = serviceRepository.existsByServiceProviderIdAndServiceIdAndApprovalStatusId(
						provider.getId(), dto.getServiceId(), 2);

				if (!serviceExists) {
					throw new BadRequestException("Selected provider does not provide this service");
				}

				if (!districtId.equals(provider.getPresentDistrictId())) {
					throw new BadRequestException("Selected provider not available in your district");
				}

				providers.add(provider);
			}
			// ===================================================
			// BROADCAST CASE
			// ===================================================
			else {
				providers = serviceProviderRepository.getProvidersByService(dto.getServiceId(), districtId);

				if (providers == null || providers.isEmpty()) {
					throw new BadRequestException("No service provider available in your area");
				}
			}

			// ===================================================
			// SAVE REQUEST
			// ===================================================
			ServiceRequest request = new ServiceRequest();
			request.setUserId(user.getId());
			request.setServiceId(dto.getServiceId());
			request.setRequestDescription(dto.getRequestDescription());
			request.setPreferredDate(dto.getPreferredDate());
			request.setPreferredStartTime(dto.getPreferredStartTime());
			request.setPreferredEndTime(dto.getPreferredEndTime());
			request.setServiceAddress(customer.getPermanentFullAddress());
			request.setPincode(customer.getPresentPinCode());

			request.setStatusId(AssignmentStatus.PENDING); // String status hatakar statusId (1) kiya

			serviceRequestRepository.save(request);
			Long customerId = customer.getId();

			// ===================================================
			// ASSIGNMENTS
			// ===================================================
			for (ServiceProvider provider : providers) {
				ServiceRequestAssignment assignment = new ServiceRequestAssignment();
				assignment.setRequestId(request.getId());
				assignment.setProviderId(provider.getId());
				assignment.setCustomerId(customerId);

				assignment.setStatusId(AssignmentStatus.PENDING); // String status hatakar statusId (1) kiya

				serviceRequestAssignmentRepository.save(assignment);
			}

			res.setStatus(true);
			res.setMessage("Service request created successfully");
			res.setObject(request.getId());

		} catch (BadRequestException e) {
			res.setStatus(false);
			res.setMessage(e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			res.setStatus(false);
			res.setMessage("Something went wrong");
		}

		return res;
	}

	@Transactional
	@Override
	public ResponseObject cancelServiceRequest(CancelServiceRequestDTO dto) {

		ResponseObject res = new ResponseObject();

		try {

			// ==================================================
			// REQUEST VALIDATION
			// ==================================================
			if (dto == null) {
				throw new BadRequestException("Request body is missing");
			}

			if (dto.getRequestId() == null) {
				throw new BadRequestException("Request id is required");
			}

			// ==================================================
			// LOGIN USER
			// ==================================================
			User userDetails = SUPUtil.getUserDetail();

			if (userDetails == null || userDetails.getUsername() == null) {
				throw new BadRequestException("User not logged in");
			}

			Users user = userRepository.findByUsername(userDetails.getUsername());

			if (user == null) {
				throw new BadRequestException("User not found");
			}

			// ==================================================
			// REQUEST FETCH
			// ==================================================
			ServiceRequest request = serviceRequestRepository.findById(dto.getRequestId())
					.orElseThrow(() -> new BadRequestException("Service request not found"));

			// ==================================================
			// OWNER VALIDATION
			// ==================================================
			if (!request.getUserId().equals(user.getId())) {
				throw new BadRequestException("You are not authorized to cancel this request");
			}

			// ==================================================
			// ALREADY CLOSED VALIDATIONS
			// ==================================================

			if (AssignmentStatus.CANCELLED.equals(request.getStatusId())) {
				throw new BadRequestException("Request already cancelled");
			}

			if (AssignmentStatus.EXPIRED.equals(request.getStatusId())) {
				throw new BadRequestException("Request already expired");
			}

			if (AssignmentStatus.COMPLETED.equals(request.getStatusId())) {
				throw new BadRequestException("Completed request cannot be cancelled");
			}

			if (AssignmentStatus.IN_PROGRESS.equals(request.getStatusId())) {
				throw new BadRequestException("In-progress request cannot be cancelled");
			}

			// ==================================================
			// ACCEPTED CASE -> REASON MANDATORY
			// ==================================================
			if (AssignmentStatus.ACCEPTED.equals(request.getStatusId())) {
				if (dto.getCancellationReason() == null || dto.getCancellationReason().trim().isEmpty()) {
					throw new BadRequestException("Cancellation reason is required");
				}
			}

			// ==================================================
			// CANCEL REQUEST
			// ==================================================

			request.setStatusId(AssignmentStatus.CANCELLED);
			request.setCancellationReason(dto.getCancellationReason());
			request.setCancelledDate(LocalDateTime.now());

			serviceRequestRepository.save(request);

			// ==================================================
			// UPDATE ASSIGNMENTS
			// ==================================================
			List<ServiceRequestAssignment> assignments = serviceRequestAssignmentRepository
					.findByRequestId(request.getId());

			for (ServiceRequestAssignment assignment : assignments) {

				Integer currentStatusId = assignment.getStatusId();
				if (AssignmentStatus.PENDING.equals(currentStatusId)
						|| AssignmentStatus.ACCEPTED.equals(currentStatusId)) {

					assignment.setStatusId(AssignmentStatus.CANCELLED);
					serviceRequestAssignmentRepository.save(assignment);

					// ==========================================
					// TODO: SEND NOTIFICATIONS (SMS/WhatsApp)
					// ==========================================
				}
			}

			res.setStatus(true);
			res.setMessage("Service request cancelled successfully");

		} catch (BadRequestException e) {
			res.setStatus(false);
			res.setMessage(e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			res.setStatus(false);
			res.setMessage("Something went wrong");
		}

		return res;
	}

	@Override
	public ResponseObject getMyServiceRequests(Integer page, Integer size, String status) {

		ResponseObject res = new ResponseObject();

		try {

			// ==========================================
			// LOGIN USER
			// ==========================================
			User loginUser = SUPUtil.getUserDetail();

			if (loginUser == null || loginUser.getUsername() == null) {
				throw new BadRequestException("User not logged in");
			}

			Users user = userRepository.findByUsername(loginUser.getUsername());

			if (user == null) {
				throw new BadRequestException("User not found");
			}

			Integer statusId = null;
			if (status != null && !status.trim().isEmpty()) {
				statusId = switch (status.trim().toUpperCase()) {
				case "PENDING" -> 1;
				case "ACCEPTED", "APPROVED" -> 2;
				case "REJECTED" -> 3;
				case "IN_PROGRESS" -> 4;
				case "COMPLETED" -> 5;
				case "EXPIRED" -> 6;
				case "CANCELLED" -> 7;
				default -> null;
				};
			}

			Pageable pageable = PageRequest.of(page, size, Sort.by("createdDate").descending());

			Page<ServiceRequest> requestPage = serviceRequestRepository.findCustomerRequests(user.getId(), statusId,
					pageable);

			List<ServiceRequest> requests = requestPage.getContent();

			if (requests.isEmpty()) {
				res.setStatus(true);
				res.setMessage("No records found");
				res.setObject(requestPage);
				return res;
			}

			// ==========================================
			// REQUEST IDS
			// ==========================================
			List<Long> requestIds = requests.stream().map(sr -> sr.getId().longValue()).toList();

			// ==========================================
			// FETCH ASSIGNMENTS
			// ==========================================
			List<ServiceRequestAssignment> assignments = serviceRequestAssignmentRepository
					.findByRequestIdIn(requestIds);

			// ==========================================
			// PROVIDER IDS
			// ==========================================
			List<Long> providerIds = assignments.stream().map(ServiceRequestAssignment::getProviderId).distinct()
					.toList();

			// ==========================================
			// FETCH PROVIDERS
			// ==========================================
			List<ServiceProviderSamagra> providers = samagraRepository.findByServiceProviderIdIn(providerIds);

			Map<Long, ServiceProviderSamagra> providerMap = providers.stream()
					.collect(Collectors.toMap(p -> p.getServiceProvider().getId(), Function.identity()));

			// ==========================================
			// GROUP ASSIGNMENTS
			// ==========================================
			Map<Long, List<ServiceRequestAssignment>> assignmentMap = assignments.stream()
					.collect(Collectors.groupingBy(ServiceRequestAssignment::getRequestId));

			// ==========================================
			// RESPONSE DTO MAPPING
			// ==========================================
			List<CreateServiceRequestDTO> response = new ArrayList<>();

			for (ServiceRequest request : requests) {

				CreateServiceRequestDTO dto = new CreateServiceRequestDTO();

				dto.setRequestId(request.getId().longValue());
				dto.setServiceId(request.getServiceId().longValue());
				dto.setRequestDescription(request.getRequestDescription());
				dto.setPreferredDate(request.getPreferredDate());
				dto.setPreferredStartTime(request.getPreferredStartTime());
				dto.setPreferredEndTime(request.getPreferredEndTime());
				dto.setServiceAddress(request.getServiceAddress());
				dto.setPincode(request.getPincode());
				dto.setStatus(getStatusNameFromId(request.getStatusId()));

				dto.setCancellationReason(request.getCancellationReason());
				dto.setCancelledDate(request.getCancelledDate());
				dto.setCreatedDate(request.getCreatedDate());

				// SERVICE NAME
				ServiceMaster service = serviceMasterRepository.findById(request.getServiceId()).orElse(null);
				if (service != null) {
					dto.setServiceName(service.getServiceName());
				}

				// ASSIGNMENTS
				List<ServiceRequestAssignmentDto> assignmentDtos = new ArrayList<>();
				List<ServiceRequestAssignment> requestAssignments = assignmentMap
						.getOrDefault(request.getId().longValue(), Collections.emptyList());

				for (ServiceRequestAssignment assignment : requestAssignments) {

					ServiceRequestAssignmentDto adto = new ServiceRequestAssignmentDto();

					adto.setAssignmentId(assignment.getId());
					adto.setRequestId(assignment.getRequestId());
					adto.setProviderId(assignment.getProviderId());
					adto.setStatus(getStatusNameFromId(assignment.getStatusId()));
					adto.setRemarks(assignment.getRemarks());
					adto.setVerificationCode(assignment.getVerificationCode());
					adto.setResponseDate(assignment.getResponseDate());

					ServiceProviderSamagra provider = providerMap.get(assignment.getProviderId());
					if (provider != null) {
						String providerName = (provider.getFirstName() == null ? "" : provider.getFirstName()) + " "
								+ (provider.getMiddleName() == null ? "" : provider.getMiddleName()) + " "
								+ (provider.getLastName() == null ? "" : provider.getLastName());
						adto.setProviderName(providerName.trim());
					}

					assignmentDtos.add(adto);
				}

				dto.setAssignments(assignmentDtos);
				response.add(dto);
			}

			Map<String, Object> result = new HashMap<>();
			result.put("content", response);
			result.put("currentPage", requestPage.getNumber());
			result.put("pageSize", requestPage.getSize());
			result.put("totalElements", requestPage.getTotalElements());
			result.put("totalPages", requestPage.getTotalPages());

			res.setStatus(true);
			res.setMessage("Service requests fetched successfully");
			res.setObject(result);

		} catch (BadRequestException e) {
			res.setStatus(false);
			res.setMessage(e.getMessage());
		} catch (Exception e) {
			e.printStackTrace();
			res.setStatus(false);
			res.setMessage("Something went wrong");
		}

		return res;
	}

	// UTILITY HELPER METHOD
	private String getStatusNameFromId(Integer statusId) {
		if (statusId == null)
			return "PENDING";
		return switch (statusId) {
		case 1 -> "PENDING";
		case 2 -> "ACCEPTED";
		case 3 -> "REJECTED";
		case 4 -> "IN_PROGRESS";
		case 5 -> "COMPLETED";
		case 6 -> "EXPIRED";
		case 7 -> "CANCELLED";
		default -> "PENDING";
		};
	}

	@Override
	public ResponseObject getSPAssignments(Integer page, Integer size, String status, Long serviceId) {

		ResponseObject res = new ResponseObject();

		try {
			// ==========================================
			// LOGIN USER VALIDATION
			// ==========================================
			User userDetails = SUPUtil.getUserDetail();
			if (userDetails == null) {
				res.setStatus(false);
				res.setMessage("User not logged in");
				return res;
			}

			Users user = userRepository.findByUsername(userDetails.getUsername());
			if (user == null) {
				res.setStatus(false);
				res.setMessage("User not found");
				return res;
			}

			ServiceProvider provider = serviceProviderRepository.findByUserId(user.getId());
			if (provider == null) {
				res.setStatus(false);
				res.setMessage("Service provider profile not found");
				return res;
			}

			// ==========================================
			// CONVERT STRING STATUS TO INTEGER STATUS ID
			// ==========================================
			Integer statusId = null;
			if (status != null && !status.trim().isEmpty()) {
				statusId = switch (status.trim().toUpperCase()) {
				case "PENDING" -> 1;
				case "ACCEPTED", "APPROVED" -> 2;
				case "REJECTED" -> 3;
				case "IN_PROGRESS" -> 4;
				case "COMPLETED" -> 5;
				case "EXPIRED" -> 6;
				case "CANCELLED" -> 7;
				default -> null;
				};
			}

			Pageable pageable = PageRequest.of(page, size);

			Page<ServiceProviderAssignmentResponseDTO> result = serviceRequestAssignmentRepository
					.fetchProviderAssignments(provider.getId(), statusId, serviceId, pageable);

			Map<String, Object> response = new HashMap<>();
			response.put("content", result.getContent());
			response.put("totalElements", result.getTotalElements());
			response.put("totalPages", result.getTotalPages());
			response.put("currentPage", result.getNumber());
			response.put("pageSize", result.getSize());
			res.setStatus(true);
			res.setMessage("Assignments fetched successfully");
			res.setObject(response);

		} catch (Exception e) {
			e.printStackTrace();
			res.setStatus(false);
			res.setMessage("Something went wrong: " + e.getMessage());
		}

		return res;
	}

	@Transactional(rollbackFor = Exception.class)
	@Override
	public ResponseObject takeAssignmentAction(AssignmentActionResponseDTO request) {

		ResponseObject response = new ResponseObject();

		try {

			// =====================================================
			// BASIC VALIDATION
			// =====================================================
			if (request.getAssignmentId() == null) {
				response.setStatus(false);
				response.setMessage("Assignment Id is required");
				return response;
			}

			if (request.getStatus() == null || request.getStatus().trim().isEmpty()) {
				response.setStatus(false);
				response.setMessage("Status is required");
				return response;
			}

			String statusStr = request.getStatus().trim().toUpperCase();

			if (!"ACCEPTED".equals(statusStr) && !"REJECTED".equals(statusStr)) {
				response.setStatus(false);
				response.setMessage("Allowed values are ACCEPTED or REJECTED");
				return response;
			}

			Integer actionStatusId = "ACCEPTED".equals(statusStr) ? AssignmentStatus.ACCEPTED
					: AssignmentStatus.REJECTED;

			if (AssignmentStatus.REJECTED.equals(actionStatusId)
					&& (request.getRemarks() == null || request.getRemarks().trim().isEmpty())) {
				response.setStatus(false);
				response.setMessage("Remarks are mandatory while rejecting assignment");
				return response;
			}

			// =====================================================
			// LOGGED IN SERVICE PROVIDER FETCH
			// =====================================================
			User userDetails = SUPUtil.getUserDetail();
			Users user = userRepository.findByUsername(userDetails.getUsername());
			ServiceProvider provider = serviceProviderRepository.findByUserId(user.getId());

			if (provider == null) {
				response.setStatus(false);
				response.setMessage("Service provider not found");
				return response;
			}

			// =====================================================
			// FETCH ASSIGNMENT
			// =====================================================
			ServiceRequestAssignment assignment = serviceRequestAssignmentRepository.findById(request.getAssignmentId())
					.orElse(null);

			if (assignment == null) {
				response.setStatus(false);
				response.setMessage("Assignment not found");
				return response;
			}

			// =====================================================
			// OWNERSHIP VALIDATION
			// =====================================================
			if (!assignment.getProviderId().equals(provider.getId())) {
				response.setStatus(false);
				response.setMessage("You are not authorized to perform this action");
				return response;
			}

			// =====================================================
			// ONLY PENDING ASSIGNMENTS ALLOWED
			// =====================================================
			if (!AssignmentStatus.PENDING.equals(assignment.getStatusId())) {
				response.setStatus(false);
				response.setMessage("Action can only be taken on PENDING assignments");
				return response;
			}

			// =====================================================
			// FETCH REQUEST
			// =====================================================
			ServiceRequest serviceRequest = serviceRequestRepository.findById(assignment.getRequestId()).orElse(null);

			if (serviceRequest == null) {
				response.setStatus(false);
				response.setMessage("Service request not found");
				return response;
			}

			// =====================================================
			// ACCEPT FLOW (statusId = 2)
			// =====================================================
			if (AssignmentStatus.ACCEPTED.equals(actionStatusId)) {

				// ACCEPTED Current assignment
				assignment.setStatusId(AssignmentStatus.ACCEPTED);
				assignment.setRemarks(null);
				serviceRequestAssignmentRepository.save(assignment);

				// ACCEPTED service request
				serviceRequest.setStatusId(AssignmentStatus.ACCEPTED);
				serviceRequestRepository.save(serviceRequest);

				// Mark the pending assignments of all remaining providers as expired (6).
				List<ServiceRequestAssignment> assignments = serviceRequestAssignmentRepository
						.findByRequestId(assignment.getRequestId());

				for (ServiceRequestAssignment otherAssignment : assignments) {
					if (!otherAssignment.getId().equals(assignment.getId())
							&& AssignmentStatus.PENDING.equals(otherAssignment.getStatusId())) {

						otherAssignment.setStatusId(AssignmentStatus.EXPIRED);
						serviceRequestAssignmentRepository.save(otherAssignment);
					}
				}

				response.setStatus(true);
				response.setMessage("Assignment accepted successfully");
				return response;
			}

			// =====================================================
			// REJECT FLOW (statusId = 3)
			// =====================================================
			if (AssignmentStatus.REJECTED.equals(actionStatusId)) {

				// rejecting the current assignment
				assignment.setStatusId(AssignmentStatus.REJECTED);
				assignment.setRemarks(request.getRemarks().trim());
				serviceRequestAssignmentRepository.save(assignment);

				// Check if all providers have rejected ittttt????
				List<ServiceRequestAssignment> assignments = serviceRequestAssignmentRepository
						.findByRequestId(assignment.getRequestId());

				boolean allRejected = true;
				for (ServiceRequestAssignment item : assignments) {
					if (!AssignmentStatus.REJECTED.equals(item.getStatusId())) {
						allRejected = false;
						break;
					}
				}

				// If all providers reject it, then mark the request as rejected as well.
				if (allRejected) {
					serviceRequest.setStatusId(AssignmentStatus.REJECTED);
					serviceRequestRepository.save(serviceRequest);
				}

				response.setStatus(true);
				response.setMessage("Assignment rejected successfully");
				return response;
			}

		} catch (Exception e) {
			e.printStackTrace();
			response.setStatus(false);
			response.setMessage("Something went wrong");
		}

		return response;
	}

	@Transactional
	@Override
	public ResponseObject sendStartServiceOtp(Long assignmentId) {

		ResponseObject response = new ResponseObject();

		try {
			// ====================================
			// LOGIN USER VALIDATION
			// ====================================
			User userDetails = SUPUtil.getUserDetail();

			if (userDetails == null) {
				response.setStatus(false);
				response.setMessage("User not logged in");
				return response;
			}

			Users user = userRepository.findByUsername(userDetails.getUsername());

			if (user == null) {
				response.setStatus(false);
				response.setMessage("User not found");
				return response;
			}

			// ====================================
			// VALIDATION
			// ====================================
			if (assignmentId == null) {
				response.setStatus(false);
				response.setMessage("Assignment Id is required");
				return response;
			}

			// ====================================
			// LOGGED IN PROVIDER
			// ====================================
			ServiceProvider provider = serviceProviderRepository.findByUserId(user.getId());

			if (provider == null) {
				response.setStatus(false);
				response.setMessage("Service Provider not found");
				return response;
			}

			// ====================================
			// ASSIGNMENT FETCH
			// ====================================
			ServiceRequestAssignment assignment = serviceRequestAssignmentRepository.findById(assignmentId)
					.orElse(null);

			if (assignment == null) {
				response.setStatus(false);
				response.setMessage("Assignment not found");
				return response;
			}

			// ====================================
			// OWNERSHIP CHECK
			// ====================================
			if (!provider.getId().equals(assignment.getProviderId())) {
				response.setStatus(false);
				response.setMessage("You are not authorized");
				return response;
			}

			// ====================================
			// ASSIGNMENT STATUS CHECK
			// ====================================

			if (!AssignmentStatus.ACCEPTED.equals(assignment.getStatusId())) {
				response.setStatus(false);
				response.setMessage("OTP can only be sent for ACCEPTED assignments");
				return response;
			}

			// ====================================
			// SERVICE REQUEST FETCH & CHECK
			// ====================================
			ServiceRequest serviceRequest = serviceRequestRepository.findById(assignment.getRequestId()).orElse(null);

			if (serviceRequest == null) {
				response.setStatus(false);
				response.setMessage("Service request not found");
				return response;
			}

			if (!AssignmentStatus.ACCEPTED.equals(serviceRequest.getStatusId())) {
				response.setStatus(false);
				response.setMessage("Service request is not in ACCEPTED state");
				return response;
			}

			// ====================================
			// CUSTOMER MOBILE CHECK
			// ====================================
			Customer customer = customerRepository.findById(assignment.getCustomerId()).orElse(null);

			if (customer == null) {
				response.setStatus(false);
				response.setMessage("Customer not found");
				return response;
			}

			if (customer.getMobileNo() == null || customer.getMobileNo().trim().isEmpty()) {
				response.setStatus(false);
				response.setMessage("Customer mobile number not found");
				return response;
			}

			// ====================================
			// SEND OTP & SAVE
			// ====================================
			String otp = commonService.generateAndSendOTPMobileNumber(customer.getMobileNo());
			assignment.setVerificationCode(otp);
			serviceRequestAssignmentRepository.save(assignment);

			response.setStatus(true);
			response.setMessage("OTP sent successfully");

		} catch (Exception e) {
			e.printStackTrace();
			response.setStatus(false);
			response.setMessage("Something went wrong");
		}

		return response;
	}

	@Transactional(rollbackFor = Exception.class)
	@Override
	public ResponseObject verifyStartServiceOtp(Long assignmentId, String otp) {

		ResponseObject response = new ResponseObject();

		try {
			// ====================================
			// LOGIN USER VALIDATION
			// ====================================
			User userDetails = SUPUtil.getUserDetail();

			if (userDetails == null) {
				response.setStatus(false);
				response.setMessage("User not logged in");
				return response;
			}

			Users user = userRepository.findByUsername(userDetails.getUsername());

			if (user == null) {
				response.setStatus(false);
				response.setMessage("User not found");
				return response;
			}

			// ====================================
			// VALIDATION
			// ====================================
			if (assignmentId == null) {
				response.setStatus(false);
				response.setMessage("Assignment Id is required");
				return response;
			}

			if (otp == null || otp.trim().isEmpty()) {
				response.setStatus(false);
				response.setMessage("OTP is required");
				return response;
			}

			// ====================================
			// LOGGED IN PROVIDER FETCH
			// ====================================
			ServiceProvider provider = serviceProviderRepository.findByUserId(user.getId());

			if (provider == null) {
				response.setStatus(false);
				response.setMessage("Service Provider not found");
				return response;
			}

			// ====================================
			// ASSIGNMENT FETCH
			// ====================================
			ServiceRequestAssignment assignment = serviceRequestAssignmentRepository.findById(assignmentId)
					.orElse(null);

			if (assignment == null) {
				response.setStatus(false);
				response.setMessage("Assignment not found");
				return response;
			}

			// ====================================
			// OWNERSHIP CHECK
			// ====================================
			if (!provider.getId().equals(assignment.getProviderId())) {
				response.setStatus(false);
				response.setMessage("You are not authorized");
				return response;
			}

			if (AssignmentStatus.IN_PROGRESS.equals(assignment.getStatusId())) {
				response.setStatus(false);
				response.setMessage("Service is already in progress");
				return response;
			}

			// OTP verification can only be done for 'Accepted' (2) assignments.
			if (!AssignmentStatus.ACCEPTED.equals(assignment.getStatusId())) {
				response.setStatus(false);
				response.setMessage("OTP can only be verified for ACCEPTED assignments");
				return response;
			}

			// ====================================
			// OTP MATCH CHECK
			// ====================================
			if (assignment.getVerificationCode() == null || assignment.getVerificationCode().trim().isEmpty()) {
				response.setStatus(false);
				response.setMessage("OTP not generated yet");
				return response;
			}

			if (!assignment.getVerificationCode().equals(otp.trim())) {
				response.setStatus(false);
				response.setMessage("Invalid OTP");
				return response;
			}

			// ====================================
			// SERVICE REQUEST FETCH
			// ====================================
			ServiceRequest serviceRequest = serviceRequestRepository.findById(assignment.getRequestId()).orElse(null);

			if (serviceRequest == null) {
				response.setStatus(false);
				response.setMessage("Service request not found");
				return response;
			}

			// ====================================
			// UPDATE ASSIGNMENT & REQUEST TO IN_PROGRESS (4)
			// ====================================

			assignment.setStatusId(AssignmentStatus.IN_PROGRESS);

			// assignment.setVerificationCode(null);

			serviceRequestAssignmentRepository.save(assignment);

			serviceRequest.setStatusId(AssignmentStatus.IN_PROGRESS);
			serviceRequestRepository.save(serviceRequest);

			response.setStatus(true);
			response.setMessage("OTP verified successfully. Service started.");

		} catch (Exception e) {
			e.printStackTrace();
			response.setStatus(false);
			response.setMessage("Something went wrong");
		}

		return response;
	}

	@Transactional(rollbackFor = Exception.class)
	@Override
	public ResponseObject completeService(Long assignmentId) {

		ResponseObject response = new ResponseObject();

		try {

			// =====================================
			// VALIDATION
			// =====================================
			if (assignmentId == null) {
				response.setStatus(false);
				response.setMessage("Assignment Id is required");
				return response;
			}

			// =====================================
			// LOGGED IN USER VALIDATION
			// =====================================
			User userDetails = SUPUtil.getUserDetail();

			if (userDetails == null || userDetails.getUsername() == null) {
				response.setStatus(false);
				response.setMessage("User not logged in");
				return response;
			}

			// Find users entity
			Users user = userRepository.findByUsername(userDetails.getUsername());

			if (user == null) {
				response.setStatus(false);
				response.setMessage("User not found");
				return response;
			}

			// Find provider profile
			ServiceProvider provider = serviceProviderRepository.findByUserId(user.getId());

			if (provider == null) {
				response.setStatus(false);
				response.setMessage("Service Provider not found");
				return response;
			}

			// =====================================
			// FETCH ASSIGNMENT
			// =====================================
			ServiceRequestAssignment assignment = serviceRequestAssignmentRepository.findById(assignmentId)
					.orElse(null);

			if (assignment == null) {
				response.setStatus(false);
				response.setMessage("Assignment not found");
				return response;
			}

			// =====================================
			// OWNERSHIP CHECK
			// =====================================
			if (!provider.getId().equals(assignment.getProviderId())) {
				response.setStatus(false);
				response.setMessage("You are not authorized to complete this service");
				return response;
			}

			// =====================================
			// ASSIGNMENT STATUS CHECK
			// =====================================
			if (!AssignmentStatus.IN_PROGRESS.equals(assignment.getStatusId())) {
				response.setStatus(false);
				response.setMessage("Only IN_PROGRESS services can be completed");
				return response;
			}

			// =====================================
			// FETCH SERVICE REQUEST
			// =====================================
			ServiceRequest serviceRequest = serviceRequestRepository.findById(assignment.getRequestId()).orElse(null);

			if (serviceRequest == null) {
				response.setStatus(false);
				response.setMessage("Service request not found");
				return response;
			}

			// =====================================
			// REQUEST STATUS CHECK
			// =====================================
			if (!AssignmentStatus.IN_PROGRESS.equals(serviceRequest.getStatusId())) {
				response.setStatus(false);
				response.setMessage("Service request is not in progress");
				return response;
			}

			// =====================================
			// COMPLETE SERVICE
			// =====================================
			assignment.setStatusId(AssignmentStatus.COMPLETED);
			serviceRequestAssignmentRepository.save(assignment);

			serviceRequest.setStatusId(AssignmentStatus.COMPLETED);
			serviceRequestRepository.save(serviceRequest);

			// =====================================
			// UPDATE PROVIDER JOB COUNT
			// =====================================
			Integer totalJobsCompleted = provider.getTotalJobsCompleted();
			if (totalJobsCompleted == null) {
				totalJobsCompleted = 0;
			}
			provider.setTotalJobsCompleted(totalJobsCompleted + 1);
			serviceProviderRepository.save(provider);

			// =====================================
			// UPDATE SERVICE LEVEL JOB COUNT
			// =====================================
			Long serviceId = serviceRequest.getServiceId();
			Optional<ServiceProviderServices> serviceMappingOpt = serviceRepository
					.findByServiceProvider_IdAndServiceId(provider.getId(), serviceId);

			if (serviceMappingOpt.isPresent()) {
				ServiceProviderServices serviceMapping = serviceMappingOpt.get();
				Integer serviceCompletedJobs = serviceMapping.getTotalJobsCompleted();
				if (serviceCompletedJobs == null) {
					serviceCompletedJobs = 0;
				}
				serviceMapping.setTotalJobsCompleted(serviceCompletedJobs + 1);
				serviceRepository.save(serviceMapping);
			}

			// =====================================
			// SUCCESS RESPONSE
			// =====================================
			response.setStatus(true);
			response.setMessage("Service completed successfully");
			return response;

		} catch (Exception e) {
			e.printStackTrace();
			response.setStatus(false);
			response.setMessage("Something went wrong");
			return response;
		}
	}

	@Transactional(rollbackFor = Exception.class)
	@Override
	public ResponseObject addProviderServices(List<ServiceMappingDto> services, List<MultipartFile> files) {

		ResponseObject response = new ResponseObject();

		try {

			// =====================================================
			// LOGIN USER VALIDATION
			// =====================================================
			User userDetails = SUPUtil.getUserDetail();

			if (userDetails == null || userDetails.getUsername() == null) {
				response.setStatus(false);
				response.setMessage("User not logged in");
				return response;
			}

			Users user = userRepository.findByUsername(userDetails.getUsername());

			if (user == null) {
				response.setStatus(false);
				response.setMessage("User not found");
				return response;
			}

			ServiceProvider provider = serviceProviderRepository.findByUserId(user.getId());

			if (provider == null) {
				response.setStatus(false);
				response.setMessage("Service Provider not found");
				return response;
			}

			// =====================================================
			// PROVIDER APPROVED CHECK
			// =====================================================
			if (provider.getApprovalStatusId() == null || provider.getApprovalStatusId() != 2) {
				response.setStatus(false);
				response.setMessage("Provider is not approved");
				return response;
			}

			// =====================================================
			// SERVICE VALIDATION
			// =====================================================
			if (services == null || services.isEmpty()) {
				response.setStatus(false);
				response.setMessage("Please select at least one service");
				return response;
			}

			// =====================================================
			// SAVE SERVICES
			// =====================================================
			for (int i = 0; i < services.size(); i++) {

				ServiceMappingDto dto = services.get(i);

				if (dto.getServiceId() == null) {
					response.setStatus(false);
					response.setMessage("Service Id is required");
					return response;
				}

				if (dto.getServiceDescription() == null || dto.getServiceDescription().trim().isEmpty()) {
					response.setStatus(false);
					response.setMessage("Service description is required");
					return response;
				}

				if (dto.getServiceDescription().length() > 500) {
					response.setStatus(false);
					response.setMessage("Service description cannot exceed 500 characters");
					return response;
				}

				// ==========================================
				// DUPLICATE CHECK
				// ==========================================
				boolean exists = serviceRepository.existsByServiceProvider_IdAndServiceId(provider.getId(),
						dto.getServiceId());

				if (exists) {
					response.setStatus(false);
					response.setMessage("Service already added");
					return response;
				}

				// ==========================================
				// FETCH MASTER SERVICE
				// ==========================================
				ServiceMaster mstService = serviceMasterRepository.findById(dto.getServiceId()).orElse(null);

				if (mstService == null) {
					response.setStatus(false);
					response.setMessage("Invalid Service");
					return response;
				}

				// ==========================================
				// SAVE SERVICE MAPPING
				// ==========================================
				ServiceProviderServices service = new ServiceProviderServices();

				service.setServiceProvider(provider);
				service.setServiceId(mstService.getId());
				service.setCategoryId(mstService.getCategoryId());
				service.setSubcategoryId(mstService.getSubcategoryId());
				service.setServiceDescription(dto.getServiceDescription());
				service.setServiceCost(dto.getServiceCost());
				service.setApprovalStatusId(AssignmentStatus.PENDING); // Set numeric code 1
				service.setIsEnable(false);
				service.setRating(0.0);
				service.setTotalJobsCompleted(0);

				service = serviceRepository.save(service);

				// ==========================================
				// DOCUMENT UPLOAD HANDLING
				// ==========================================
				if (files != null && files.size() > i && files.get(i) != null && !files.get(i).isEmpty()) {

					MultipartFile file = files.get(i);

					Path dir = Paths.get(serviceDocumentBaseDir, String.valueOf(service.getId()));
					Files.createDirectories(dir);

					String originalName = file.getOriginalFilename();
					String ext = "";

					if (originalName != null && originalName.contains(".")) {
						ext = originalName.substring(originalName.lastIndexOf("."));
					}

					String fileName = "document" + ext;
					Path target = dir.resolve(fileName);
					Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);
					String documentUrl = "/service-documents/" + service.getId() + "/" + fileName;
					service.setDocumentPath(documentUrl);
					serviceRepository.save(service);
				}
			}

			response.setStatus(true);
			response.setFlag(true);
			response.setMessage("Services added successfully and sent for approval");

		} catch (Exception e) {
			e.printStackTrace();
			response.setStatus(false);
			response.setMessage("Error while adding services: " + e.getMessage());
		}

		return response;
	}

	@Transactional
	@Override
	public ResponseObject submitFeedback(ServiceFeedbackDTO dto) {

		ResponseObject response = new ResponseObject();

		try {

			// ===============================================
			// LOGIN USER
			// ===============================================
			User userDetails = SUPUtil.getUserDetail();

			if (userDetails == null) {
				response.setStatus(false);
				response.setMessage("User not logged in");
				return response;
			}

			Users user = userRepository.findByUsername(userDetails.getUsername());

			if (user == null) {
				response.setStatus(false);
				response.setMessage("User not found");
				return response;
			}

			// ===============================================
			// VALIDATION
			// ===============================================
			if (dto.getRequestId() == null) {
				response.setStatus(false);
				response.setMessage("Request Id is required");
				return response;
			}

			if (dto.getRating() == null) {
				response.setStatus(false);
				response.setMessage("Rating is required");
				return response;
			}

			if (dto.getRating() < 1 || dto.getRating() > 5) {
				response.setStatus(false);
				response.setMessage("Rating must be between 1 and 5");
				return response;
			}

			// ===============================================
			// CUSTOMER FETCH
			// ===============================================
			Customer customer = customerRepository.findByUsers_Id(user.getId());

			if (customer == null) {
				response.setStatus(false);
				response.setMessage("Customer not found");
				return response;
			}

			// ===============================================
			// SERVICE REQUEST FETCH
			// ===============================================
			ServiceRequest request = serviceRequestRepository.findById(dto.getRequestId()).orElse(null);

			if (request == null) {
				response.setStatus(false);
				response.setMessage("Service request not found");
				return response;
			}

			// ===============================================
			// OWNER CHECK
			// ===============================================
			if (!request.getUserId().equals(user.getId())) {
				response.setStatus(false);
				response.setMessage("You are not authorized");
				return response;
			}

			// ===============================================
			// COMPLETED CHECK
			// ===============================================

			if (!AssignmentStatus.COMPLETED.equals(request.getStatusId())) {
				response.setStatus(false);
				response.setMessage("Feedback can only be submitted after service completion");
				return response;
			}

			// ===============================================
			// DUPLICATE CHECK
			// ===============================================
			if (serviceFeedbackRepository.existsByRequestId(request.getId())) {
				response.setStatus(false);
				response.setMessage("Feedback already submitted");
				return response;
			}

			// ===============================================
			// GET COMPLETED ASSIGNMENT
			// ===============================================
			ServiceRequestAssignment assignment = serviceRequestAssignmentRepository
					.findFirstByRequestIdAndStatusId(request.getId(), AssignmentStatus.COMPLETED);

			if (assignment == null) {
				response.setStatus(false);
				response.setMessage("Completed assignment not found");
				return response;
			}

			// ===============================================
			// SAVE FEEDBACK
			// ===============================================
			ServiceFeedback feedback = new ServiceFeedback();
			feedback.setRequestId(request.getId());
			feedback.setCustomerId(customer.getId());
			feedback.setProviderId(assignment.getProviderId());
			feedback.setServiceId(request.getServiceId());
			feedback.setRating(dto.getRating());
			feedback.setFeedback(dto.getFeedback());

			serviceFeedbackRepository.save(feedback);

			response.setStatus(true);
			response.setMessage("Feedback submitted successfully");
			response.setObject(feedback);

			return response;

		} catch (Exception e) {
			e.printStackTrace();
			response.setStatus(false);
			response.setMessage("Something went wrong");
			return response;
		}
	}

	@Override
	public ResponseObject getProviderRatings(Long providerId, Long serviceId) {
		ResponseObject response = new ResponseObject();

		try {

			if (providerId == null) {
				response.setStatus(false);
				response.setMessage("Provider Id is required");
				return response;
			}
			ServiceProvider provider = serviceProviderRepository.findById(providerId).orElse(null);

			if (provider == null) {
				response.setStatus(false);
				response.setMessage("Service Provider not found");
				return response;
			}

			List<ServiceFeedback> feedbacks = serviceFeedbackRepository.getFeedbacks(providerId, serviceId);
			double averageRating = feedbacks.stream().mapToInt(ServiceFeedback::getRating).average().orElse(0.0);
			List<ReviewDTO> reviewList = new ArrayList<>();

			for (ServiceFeedback feedback : feedbacks) {

				ReviewDTO review = new ReviewDTO();

				review.setFeedbackId(feedback.getId());
				review.setRating(feedback.getRating());
				review.setFeedback(feedback.getFeedback());
				review.setReviewDate(feedback.getCreatedDate());
				Customer customer = customerRepository.findById(feedback.getCustomerId()).orElse(null);

				if (customer != null) {
					String customerName = (customer.getFirstName() == null ? "" : customer.getFirstName()) + " "
							+ (customer.getLastName() == null ? "" : customer.getLastName());
					review.setCustomerName(customerName.trim());
				}

				reviewList.add(review);
			}

			ProviderRatingResponseDTO dto = new ProviderRatingResponseDTO();
			dto.setProviderId(providerId);
			dto.setServiceId(serviceId);
			dto.setAverageRating(Math.round(averageRating * 10.0) / 10.0);
			dto.setTotalReviews(feedbacks.size());
			dto.setReviews(reviewList);
			response.setStatus(true);
			response.setMessage("Ratings fetched successfully");
			response.setObject(dto);
			return response;

		} catch (Exception e) {

			e.printStackTrace();
			response.setStatus(false);
			response.setMessage("Something went wrong");
			return response;
		}
	}

	@Override
	public ResponseObject getProfile() {

		ResponseObject response = new ResponseObject();

		try {

			// ============================
			// LOGGED IN USER
			// ============================

			User userDetails = SUPUtil.getUserDetail();
			if (userDetails == null) {
				response.setStatus(false);
				response.setMessage("User not logged in");
				return response;
			}

			Users user = userRepository.findByUsername(userDetails.getUsername());
			if (user == null) {
				response.setStatus(false);
				response.setMessage("User not found");
				return response;
			}

			// ============================
			// SERVICE PROVIDER
			// ============================

			ServiceProvider provider = serviceProviderRepository.findByUserId(user.getId());

			if (provider == null) {
				response.setStatus(false);
				response.setMessage("Service Provider not found");
				return response;
			}

			// ============================
			// SAMAGRA DETAILS
			// ============================
			ServiceProviderSamagra samagra = samagraRepository.findByServiceProviderId(provider.getId()).orElse(null);

			// ============================
			// RESPONSE DTO
			// ============================
			ServiceProviderRequestBean dto = new ServiceProviderRequestBean();

			// BASIC DETAILS
			dto.setMobileNo(provider.getMobileNo());
			dto.setBeneficiary(provider.getBeneficiary());
			dto.setShgMemberCode(provider.getShgMemberCode());
			dto.setIsShg(provider.getIsShg());

			// PRESENT ADDRESS

			dto.setPincode(provider.getPincode());
			dto.setPostOfficeName(provider.getPostOfficeName());
			dto.setPresentStateId(provider.getPresentStateId());
			dto.setPresentStateName(provider.getPresentStateName());
			dto.setPresentDistrictId(provider.getPresentDistrictId());
			dto.setPresentDistrictName(provider.getPresentDistrictName());
			dto.setFullAddress(provider.getFullAddress());

			// ============================
			// SAMAGRA DTO
			// ============================
			if (samagra != null) {
				SamagraDetailsDto samagraDto = new SamagraDetailsDto();
				samagraDto.setSamagraId(samagra.getSamagraId());
				samagraDto.setFirstName(samagra.getFirstName());
				samagraDto.setMiddleName(samagra.getMiddleName());
				samagraDto.setLastName(samagra.getLastName());
				samagraDto.setGender(samagra.getGender());
				samagraDto.setDob(samagra.getDob());
				samagraDto.setEmailId(samagra.getEmailId());
				samagraDto.setPermanentHomeAddress(samagra.getPermanentHomeAddress());
				samagraDto.setPermanentDistrictName(samagra.getPermanentDistrictName());
				samagraDto.setPermanentPincode(samagra.getPermanentPincode());
				samagraDto.setPermanentStateName(samagra.getPermanentStateName());
				samagraDto.setEducation(samagra.getEducation());
				samagraDto.setIsResident(samagra.getIsResident());
				samagraDto.setEkycStatus(samagra.getEkycStatus());
				dto.setSamagraDetails(samagraDto);
			}

			// ============================
			// SERVICES
			// ============================
			List<ServiceProviderServices> providerServices = serviceRepository
					.findByServiceProvider_Id(provider.getId());

			List<ServiceMappingDto> serviceDtos = new ArrayList<>();

			if (providerServices != null && !providerServices.isEmpty()) {

				List<Long> serviceIds = providerServices.stream().map(ServiceProviderServices::getServiceId).toList();

				Map<Long, String> serviceNameMap = serviceMasterRepository.findByIdIn(serviceIds).stream()
						.collect(Collectors.toMap(ServiceMaster::getId, ServiceMaster::getServiceName));

				for (ServiceProviderServices service : providerServices) {

					ServiceMappingDto serviceDto = new ServiceMappingDto();
					serviceDto.setProviderServiceId(service.getId());
					serviceDto.setServiceId(service.getServiceId());
					serviceDto.setServiceName(serviceNameMap.get(service.getServiceId()));
					serviceDto.setCategoryId(service.getCategoryId());
					serviceDto.setSubcategoryId(service.getSubcategoryId());
					serviceDto.setServiceDescription(service.getServiceDescription());
					serviceDto.setServiceCost(service.getServiceCost());
					serviceDto.setRating(service.getRating());
					serviceDto.setTotalJobsCompleted(service.getTotalJobsCompleted());
					serviceDto.setIsEnable(service.getIsEnable());
					serviceDto.setActivationStartDate(service.getActivationStartDate());
					serviceDto.setActivationEndDate(service.getActivationEndDate());
					serviceDtos.add(serviceDto);
				}
			}

			dto.setServices(serviceDtos);
			response.setStatus(true);
			response.setMessage("Profile fetched successfully");
			response.setObject(dto);
			return response;

		} catch (Exception e) {

			e.printStackTrace();
			response.setStatus(false);
			response.setMessage("Something went wrong");

			return response;
		}
	}

	@Override
	@Transactional
	public ResponseObject updateProfile(ServiceProviderProfileUpdateRequest request) {

		ResponseObject response = new ResponseObject();

		try {

			// ==========================
			// LOGGED IN USER
			// ==========================

			User userDetails = SUPUtil.getUserDetail();
			if (userDetails == null) {
				response.setStatus(false);
				response.setMessage("User not logged in");
				return response;
			}
			Users user = userRepository.findByUsername(userDetails.getUsername());

			if (user == null) {
				response.setStatus(false);
				response.setMessage("User not found");
				return response;
			}

			// ==========================
			// SERVICE PROVIDER
			// ==========================
			ServiceProvider provider = serviceProviderRepository.findByUserId(user.getId());

			if (provider == null) {
				response.setStatus(false);
				response.setMessage("Service Provider not found");
				return response;
			}

			// ==========================
			// MOBILE VALIDATION
			// ==========================
			String newMobile = request.getMobileNo();
			if (newMobile != null && !newMobile.trim().isEmpty()) {
				ServiceProvider existingProvider = serviceProviderRepository.findByMobileNo(newMobile);

				if (existingProvider != null && !existingProvider.getId().equals(provider.getId())) {
					response.setStatus(false);
					response.setMessage("Mobile number already registered with another Service Provider");
					return response;
				}
			}

			// ==========================
			// VALIDATE ALL SERVICES FIRST
			// ==========================

			if (request.getServices() != null && !request.getServices().isEmpty()) {
				for (ServiceUpdateDto dto : request.getServices()) {

					Optional<ServiceProviderServices> optional = serviceRepository
							.findByIdAndServiceProvider_Id(dto.getProviderServiceId(), provider.getId());
					if (optional.isEmpty()) {
						response.setStatus(false);
						response.setMessage(
								"You are not authorized to update Service Id : " + dto.getProviderServiceId());
						return response;
					}
				}
			}
			// ==========================
			// UPDATE MOBILE
			// ==========================
			if (newMobile != null && !newMobile.trim().isEmpty()) {
				provider.setMobileNo(newMobile);
				user.setMobileNo(newMobile);
				// username is  mobile number
				user.setUsername(newMobile);
			}

			// ==========================
			// UPDATE ADDRESS
			// ==========================

			provider.setPincode(request.getPincode());
			provider.setPostOfficeName(request.getPostOfficeName());
			provider.setPresentStateId(request.getPresentStateId());
			provider.setPresentStateName(request.getPresentStateName());
			provider.setPresentDistrictId(request.getPresentDistrictId());
			provider.setPresentDistrictName(request.getPresentDistrictName());
			provider.setModifiedBy(user.getUsername());

			// ==========================
			// SAVE USER & PROVIDER
			// ==========================

			userRepository.save(user);
			serviceProviderRepository.save(provider);

			// ==========================
			// UPDATE SERVICES
			// ==========================
			if (request.getServices() != null && !request.getServices().isEmpty()) {
				for (ServiceUpdateDto dto : request.getServices()) {
					ServiceProviderServices service = serviceRepository
							.findByIdAndServiceProvider_Id(dto.getProviderServiceId(), provider.getId()).get();
					service.setServiceDescription(dto.getServiceDescription());
					service.setServiceCost(dto.getServiceCost());
					serviceRepository.save(service);
				}
			}
			response.setStatus(true);
			response.setMessage("Profile updated successfully");
			return response;

		} catch (Exception e) {
			e.printStackTrace();
			response.setStatus(false);
			response.setMessage("Something went wrong");
			return response;
		}
	}
	
	
	@Override
    public ResponseObject getAllServiceStatuses() {
        ResponseObject response = new ResponseObject();

        try {
            List<ServiceRequestStatus> statusList = 
                    serviceRequestStatusRepository.findByIsActiveOrderByIdAsc(1);

            if (statusList == null || statusList.isEmpty()) {
                response.setStatus(false);
                response.setMessage("No active service status found.");
                response.setObject(List.of());
                return response;
            }

          
            List<ServiceRequestStatusDTO> dtoList = new ArrayList<>();

            for (ServiceRequestStatus status : statusList) {
                ServiceRequestStatusDTO dto = new ServiceRequestStatusDTO();
                dto.setId(status.getId());
                dto.setStatusName(status.getStatusName());
                dtoList.add(dto);
            }

            response.setStatus(true);
            response.setMessage("Master service statuses fetched successfully.");
            response.setObject(dtoList);

        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(false);
            response.setMessage("Error fetching service statuses: " + e.getMessage());
        }

        return response;
    }
	
    @Override
    public ResponseObject getLoggedInSpServicesList() {
        ResponseObject response = new ResponseObject();

        try {
            
            User o = SUPUtil.getUserDetail();
            if (o == null || o.getUsername() == null) {
                response.setStatus(false);
                response.setMessage("Unauthorized: Please login.");
                return response;
            }

            Users user = userRepository.findByUsername(o.getUsername());
            if (user == null) {
                response.setStatus(false);
                response.setMessage("User not found.");
                return response;
            }

            ServiceProvider sp = serviceProviderRepository.findByUserId(user.getId());
            if (sp == null) {
                response.setStatus(false);
                response.setMessage("Service Provider profile not found.");
                response.setObject(new ArrayList<>());
                return response;
            }

            List<ServiceProviderServices> spServicesList = 
                    spServicesRepository.findByServiceProviderIdOrderByIdDesc(sp.getId());


            List<SpServicesListDto> dtoList = new ArrayList<>();

          
            for (ServiceProviderServices entity : spServicesList) {
            	SpServicesListDto dto = new SpServicesListDto();
                
                dto.setServiceProviderServiceId(entity.getId());
                dto.setServiceId(entity.getServiceId());
                dto.setApprovalStatusId(entity.getApprovalStatusId());
                dto.setIsEnable(entity.getIsEnable());
                dto.setSubscriptionAmount(entity.getSubscriptionAmount());
                dto.setActivationStartDate(entity.getActivationStartDate());
                dto.setActivationEndDate(entity.getActivationEndDate());
                dto.setServiceProviderId(entity.getServiceProvider().getId());
                
                if (entity.getRejectRemark() != null) {
                    dto.setRejectRemark(entity.getRejectRemark());
                }
               
                Long serviceId = entity.getServiceId();
                Optional<ServiceMaster> sm = serviceMasterRepository.findById(serviceId);
                
                if (sm.isEmpty()) {
        			response.setStatus(false);
        			response.setMessage("Service Master  not found");
        			return response;
        		}

                ServiceMaster ServiceMaster = sm.get();
                dto.setServiceName(ServiceMaster.getServiceName());
                if (entity.getCategoryId() != null) {
                    serviceCategoryMasterRepository.findById(entity.getCategoryId()).ifPresent(cat -> {
                        dto.setCategoryName(cat.getName());
                        dto.setCategoryNameHi(cat.getNameHi());
                    });
                }
                if (entity.getSubcategoryId() != null) {
                    serviceSubcategoryMasterRepository.findById(entity.getSubcategoryId()).ifPresent(sub -> {
                        dto.setSubcategoryName(sub.getName());
                        dto.setSubcategoryNameHi(sub.getNameHi());
                    });
                }

              
                if (entity.getApprovalStatusId() != null) {
                    statusRepository.findById(entity.getApprovalStatusId())
                            .ifPresent(status -> dto.setApprovalStatusName(status.getStatusName()));
                }

          

                dtoList.add(dto);
            }

            response.setStatus(true);
            response.setMessage("Services fetched successfully.");
            response.setObject(dtoList);

        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(false);
            response.setMessage("Error fetching services: " + e.getMessage());
        }

        return response;
    }
}
