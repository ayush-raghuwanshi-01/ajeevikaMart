package com.mapit.sup.srlmOnWheels.controller;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mapit.sup.bean.ResponseObject;
import com.mapit.sup.bean.ServiceProviderRequestBean;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.dto.VerifyShgResponseDto;
import com.mapit.sup.entity.OtpGeneration;
import com.mapit.sup.entity.Users;
import com.mapit.sup.exception.SUPBusinessException;
import com.mapit.sup.repository.OtpGenerationRepository;
import com.mapit.sup.repository.UserRepository;
import com.mapit.sup.service.CommonService;
import com.mapit.sup.service.MobileSharingValidationService;
import com.mapit.sup.service.UserService;
import com.mapit.sup.srlmOnWheels.dto.AssignmentActionResponseDTO;
import com.mapit.sup.srlmOnWheels.dto.CancelServiceRequestDTO;
import com.mapit.sup.srlmOnWheels.dto.ChangePasswordRequest;
import com.mapit.sup.srlmOnWheels.dto.ChangePasswordResponse;
import com.mapit.sup.srlmOnWheels.dto.CreateServiceRequestDTO;
import com.mapit.sup.srlmOnWheels.dto.ServiceFeedbackDTO;
import com.mapit.sup.srlmOnWheels.dto.ServiceMappingDto;
import com.mapit.sup.srlmOnWheels.dto.ServiceProviderDTO;
import com.mapit.sup.srlmOnWheels.dto.ServiceProviderProfileUpdateRequest;
import com.mapit.sup.srlmOnWheels.repository.ServiceProviderRepository;
import com.mapit.sup.srlmOnWheels.service.SamagraService;
import com.mapit.sup.srlmOnWheels.service.SrlmOnWheelsService;
import com.mapit.sup.srlmOnWheels.util.PasswordGenerator;
import com.mapit.sup.trade.enums.SmsEvent;
import com.mapit.sup.trade.service.SendSmsMessageNotifications;

@RestController
@RequestMapping("/srlm-on-wheels")
public class SrlmOnWheelsController {

	@Autowired
	CommonService commonService;

	@Autowired
	SrlmOnWheelsService srlmOnWheelsService;

	@Autowired
	ServiceProviderRepository serviceProviderRepository;

	@Autowired
	OtpGenerationRepository otpGenerationRepository;

	@Autowired
	UserService userService;

	@Autowired
	UserRepository userRepository;

	@Autowired
	private SamagraService samagraService;

	@Autowired
	private MobileSharingValidationService mobileSharingValidationService;

	@Autowired
	private SendSmsMessageNotifications sendSmsMessageNotifications;

	/** Staging/local only: when set, accepted as OTP bypass and optionally echoed in sendOtp. Prod must leave empty. */
	@Value("${login.2fa.fixed-otp-value:}")
	private String fixedOtpValue;

	@PostMapping(value = "/registerServiceProvider", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseObject registerServiceProvider(@RequestParam("providerData") String providerData,
			@RequestParam(value = "file", required = false) List<MultipartFile> files) throws Exception {
		ObjectMapper mapper = new ObjectMapper();
		ServiceProviderRequestBean bean = mapper.readValue(providerData, ServiceProviderRequestBean.class);

		return srlmOnWheelsService.registerServiceProvider(bean, files);
	}

	@GetMapping("/verifyShg")
	public ResponseEntity<VerifyShgResponseDto> verifyShg(@RequestParam(required = false) String memberCode) {

		if (memberCode == null || memberCode.isEmpty()) {
			return ResponseEntity.badRequest().body(new VerifyShgResponseDto("please pass member code"));
		}

		try {
			System.out.println(memberCode);
			VerifyShgResponseDto res = srlmOnWheelsService.verifyShg(memberCode);
			if (res.getIsShgMember()) {
				return ResponseEntity.ok(res);
			}

			else // not shg member
				return ResponseEntity.status(404).body(res);

		} catch (Exception e) {
			VerifyShgResponseDto errorRes = new VerifyShgResponseDto();
			errorRes.setMessage("something went wrong");
			System.out.println(e.getMessage());
			return ResponseEntity.status(500).body(errorRes);
		}

	}

	@PostMapping("/sendOtp")
	@ResponseBody
	public ResponseEntity<Map<String, Object>> sendOtp(@RequestBody Map<String, String> request) {

		Map<String, Object> response = new HashMap<>();

		try {
			String mobileNo = request.get("mobile");
			if (mobileNo == null || mobileNo.trim().isEmpty()) {
				response.put("flag", false);
				response.put("errorMessage", "Mobile number is required.");
				response.put("successMessage", "");
				response.put("status", false);
				response.put("message", "Mobile number is required.");
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
			}

			// check if mobile is allowed per tbl_mobile_sharing_rule (users table)
			String mobileError = mobileSharingValidationService.validateMobileForRole(mobileNo.trim(),
					Constants.ROLE_SERVICE_PROVIDER);
			if (mobileError != null) {
				response.put("flag", true);
				response.put("errorMessage", mobileError);
				response.put("successMessage", "");
				response.put("status", false);
				response.put("message", mobileError);
				return ResponseEntity.ok(response);
			}

			// check if mobile is already registered in service provider tablle.
			// Boolean isExist = serviceProviderRepository.existsByMobileNo(mobileNo);
			//
			// if (isExist) {
			// 	response.put("flag", true); // indicates "exists"
			// 	response.put("errorMessage", "This mobile number is already registered.");
			// 	response.put("successMessage", "");
			// 	response.put("status", false);
			// 	response.put("message", "This mobile number is already registered.");
			// 	return ResponseEntity.ok(response);
			// }

			String otp = commonService.generateAndSendOTPMobileNumber(mobileNo);

			response.put("flag", false); // indicates "not exists"
			response.put("successMessage", "OTP sent successfully.");
			response.put("errorMessage", "");
			response.put("status", true);
			response.put("message", "OTP sent successfully.");
			// Never return OTP in production; staging may echo when fixed-otp-value is configured.
			if (StringUtils.isNotBlank(fixedOtpValue)) {
				response.put("otp", otp);
			}
			return ResponseEntity.ok(response);

		} catch (SUPBusinessException e) {
			response.put("flag", false);
			response.put("errorMessage", e.getMessage());
			response.put("successMessage", "");

			response.put("status", false);
			response.put("message", e.getMessage());
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);

		} catch (Exception ex) {
			response.put("flag", false);
			response.put("errorMessage", "Something went wrong");
			response.put("successMessage", "");
			response.put("status", false);
			response.put("message", ex.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
		}
	}

	private static final int OTP_EXPIRY_MINUTES = com.mapit.sup.constants.Constants.OTP_EXPIRY_MINUTES;

	@PostMapping("/verifyOtpForForgotPassword")
	public ResponseObject verifyOtpForForgotPassword(@RequestBody Map<String, String> request) {

		ResponseObject responseObject = new ResponseObject();

		String mobile = request.get("mobile");
		String otp = request.get("otp");

		// Check if OTP record exists
		OtpGeneration otpFromDb = otpGenerationRepository.findByEmailIdMobileNo(mobile);
		if (otpFromDb == null) {
			responseObject.setErrorMessage("OTP not generated for this mobile number.");
			responseObject.setMessage("OTP not generated for this mobile number.");
			return responseObject;
		}

		// Check if OTP is expired
		long diffMinutes = (new Date().getTime() - otpFromDb.getCreatedDate().getTime()) / (1000 * 60);
		if (diffMinutes > OTP_EXPIRY_MINUTES) {
			responseObject.setErrorMessage("OTP has expired. Please generate a new one.");
			responseObject.setMessage("OTP has expired. Please generate a new one.");
			return responseObject;
		}

		// Compare OTP (staging fixed-otp-value only — never hardcode a public bypass)
		boolean otpOk = otpFromDb.getOtp().toString().equals(otp.trim());
		boolean stagingBypass = StringUtils.isNotBlank(fixedOtpValue)
				&& fixedOtpValue.trim().equals(otp.trim());
		if (!otpOk && !stagingBypass) {
			responseObject.setErrorMessage("Invalid OTP. Please check and try again.");
			responseObject.setMessage("Invalid OTP. Please check and try again.");
			return responseObject;
		}

		// OTP is valid

		Users users = userRepository.findByUsername(mobile);

		if (users == null) {
			responseObject.setStatus(false);
			responseObject.setMessage("User not exist with username :" + mobile);
			return responseObject;
		}

		String password = PasswordGenerator.generatePassword();

		try {

			PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
			String encryptedPassword = passwordEncoder.encode(password);
			users.setPassword(encryptedPassword);
			users.setPasswordLastChanged(new Date());
			users.setForcePasswordChange("Y");
			userRepository.save(users);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		responseObject.setSuccessMessage("OTP verified successfully.");
		responseObject.setStatus(true);
		responseObject.setMessage("OTP verified successfully. Sign in with the temporary password, then change it.");
		try {
			String displayName = users.getName() != null ? users.getName() : mobile;
			sendSmsMessageNotifications.sendSmsMessage(
					SmsEvent.RESET_PASSWORD_SUCCESSFUL,
					"en",
					mobile,
					List.of(displayName, password));
		} catch (Exception ignore) {
			// SMS failure must not fail the reset
		}
		// Never return plaintext password in production API responses.
		// Staging (fixed-otp-value set) may echo it for local testing only.
		if (StringUtils.isNotBlank(fixedOtpValue)) {
			responseObject.setPassword(password);
		}

		return responseObject;

	}

	@PostMapping("/changePassword")
	public ChangePasswordResponse changePassword(@RequestBody ChangePasswordRequest request) {
		return srlmOnWheelsService.changePassword(request);

	}

	@GetMapping("/samagra/{samagraId}")
	public ResponseEntity<Map<String, Object>> getSamagraData(@PathVariable String samagraId) {

		return ResponseEntity.ok(samagraService.fetchSamagraData(samagraId));
	}

	//////////////// ----------------customer
	//////////////// api's------------------/////////////////////////////////////

	// this api willl fetch list of available services for customer ....
	@GetMapping("/customerAvailableServicesList")
	public ResponseObject getAvailableServicesListForCustomer() {

		return srlmOnWheelsService.getAvailableServicesListForCustomer();
	}

	// Fetch providers for selected service
	@GetMapping("/fetchProviders/by-service")
	public List<ServiceProviderDTO> getProviders(@RequestParam Long serviceId) {

		return srlmOnWheelsService.getProviders(serviceId);
	}

	@PostMapping("/service-request/create")
	public ResponseObject createServiceRequest(@RequestBody CreateServiceRequestDTO dto) {

		return srlmOnWheelsService.createServiceRequest(dto);
	}

	@PostMapping("/service-request/cancel")
	public ResponseObject cancelServiceRequest(@RequestBody CancelServiceRequestDTO dto) {

		return srlmOnWheelsService.cancelServiceRequest(dto);
	}

	// Fetch all service requests created by logged-in customer ...
	@GetMapping("/service-request/fetchCustomerRequests")
	public ResponseObject getMyServiceRequests(
			@RequestParam(defaultValue = "0") Integer page,
			@RequestParam(defaultValue = "10") Integer size,
			@RequestParam(required = false) String status) {

		return srlmOnWheelsService.getMyServiceRequests(page, size, status);
	}

	@PostMapping("/customer/submit-feedback")
	public ResponseObject submitFeedback(@RequestBody ServiceFeedbackDTO dto) {
		return srlmOnWheelsService.submitFeedback(dto);
	}

	@GetMapping("/provider/ratings")
	public ResponseObject getProviderRatings(@RequestParam Long providerId,
			@RequestParam(required = false) Long serviceId) {

		return srlmOnWheelsService.getProviderRatings(providerId, serviceId);
	}

	//////////////// --------------------------------------------------------------/////////////////////////////////////
	//////////////// ----------------Service Provider
	//////////////// api's------------------/////////////////////////////////////

	// fetch sp assignments based on status filtering
	@GetMapping("/sp/assignments")
	public ResponseObject getSPAssignments(
			@RequestParam(defaultValue = "0") Integer page,
		@RequestParam(defaultValue = "10") Integer size,
			@RequestParam(required = false) String status,
			@RequestParam(required = false) Long serviceId) {

		return srlmOnWheelsService.getSPAssignments(page, size, status, serviceId);
	}

	// action performed by sp in any sr
	@PostMapping("/sp/assignment/action")
	public ResponseObject takeAssignmentAction(@RequestBody AssignmentActionResponseDTO request) {

		return srlmOnWheelsService.takeAssignmentAction(request);
	}

	// when sp going to start service , send otp
	@PostMapping("/sp/send-start-service-otp")
	public ResponseObject sendStartServiceOtp(@RequestParam Long assignmentId) {

		return srlmOnWheelsService.sendStartServiceOtp(assignmentId);
	}

	// when sp going to start service , veriffyy otp
	@PostMapping("/sp/verify-start-service-otp")
	public ResponseObject verifyStartServiceOtp(@RequestParam Long assignmentId, @RequestParam String otp) {

		return srlmOnWheelsService.verifyStartServiceOtp(assignmentId, otp);
	}

	// when sp completed the service
	@PostMapping("/sp/completeService")
	public ResponseObject completeService(@RequestParam Long assignmentId) {

		return srlmOnWheelsService.completeService(assignmentId);
	}

	// after login if service provider want to add more services
	@PostMapping(value = "/addProviderServices", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseObject addProviderServices(@RequestParam("serviceData") String serviceData,
			@RequestParam(value = "file", required = false) List<MultipartFile> files) throws Exception {

		ObjectMapper mapper = new ObjectMapper();
		List<ServiceMappingDto> services = Arrays.asList(mapper.readValue(serviceData, ServiceMappingDto[].class));

		return srlmOnWheelsService.addProviderServices(services, files);
	}

	@GetMapping("/getProviderProfile")
	public ResponseObject getProfile() {

		return srlmOnWheelsService.getProfile();
	}

	@PutMapping("/update-profile")
	public ResponseEntity<ResponseObject> updateProfile(@RequestBody ServiceProviderProfileUpdateRequest request) {
		ResponseObject response = srlmOnWheelsService.updateProfile(request);
		return ResponseEntity.ok(response);
	}
	
	@GetMapping("/fetchMasterServiceStatuses")
    public ResponseEntity<ResponseObject> getAllServiceStatuses() {
        ResponseObject response = srlmOnWheelsService.getAllServiceStatuses();
        return ResponseEntity.ok(response);
    }
	
	@GetMapping("/getLoggedInSpServicesList")
    public ResponseEntity<ResponseObject> getMyServices() {
        ResponseObject response = srlmOnWheelsService.getLoggedInSpServicesList();
        
        if (response.isStatus()) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.badRequest().body(response);
        }
    }

}
