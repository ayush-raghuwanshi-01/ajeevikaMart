package com.mapit.sup.controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mapit.sup.authToken.AuthTokenEntity;
import com.mapit.sup.authToken.AuthTokenRepository;
import com.mapit.sup.authToken.TokenService;
import com.mapit.sup.dto.LoginSessionData;
import com.mapit.sup.entity.OtpGeneration;
import com.mapit.sup.entity.Users;
import com.mapit.sup.exception.SUPBusinessException;
import com.mapit.sup.repository.OtpGenerationRepository;
import com.mapit.sup.service.CommonService;
import com.mapit.sup.service.Login2faService;
import com.mapit.sup.service.UserService;
import com.mapit.sup.trade.dto.ApiResponse;

import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/api/auth")
public class Auth2faController {

	private static final Logger logger = LoggerFactory.getLogger(Auth2faController.class);

	@Autowired
	private Login2faService login2faService;

	@Autowired
	private UserService userService;

	@Autowired
	private TokenService tokenService;

	@Autowired
	@Qualifier("securityUserDetailsService")
	private UserDetailsService securityUserDetailsService;
	
	@Autowired
	private AuthTokenRepository tokenRepository;

	@Autowired
	private OtpGenerationRepository otpGenerationRepository;

	@Autowired
	private CommonService commonService;

	@PostMapping("/verify-2fa")
	public ResponseEntity<ApiResponse<LoginSessionData>> verify2fa(@RequestBody Map<String, String> body,
			HttpServletResponse response) {

		String username = body != null && body.get("username")!= null ? body.get("username") : null;
		String otp = body != null && body.get("otp")!= null ? body.get("otp") : null;

		try {
			String verifiedUsername = login2faService.verifyOtp(username, otp);
			Users u = userService.findByUserName(verifiedUsername);
			if (u == null) {
				return ResponseEntity.badRequest()
						.body(new ApiResponse<>(false, "User not found", null));
			}

			UserDetails userDetails = securityUserDetailsService.loadUserByUsername(verifiedUsername);
			LoginSessionData data = issueSuccessSession(u, userDetails, verifiedUsername, response);

			logger.info("[2FA] verify success username='{}' roles='{}'", verifiedUsername, data.getRole());
			return ResponseEntity.ok(new ApiResponse<>(true, "Login Successful", data));

		} catch (IllegalArgumentException | IllegalStateException e) {
			String code = e.getMessage();
			logger.warn("[2FA] verify failed: {}", code);
			return ResponseEntity.badRequest()
					.body(new ApiResponse<>(false, mapErrorMessage(code), null));
		} catch (Exception e) {
			logger.error("[2FA] verify error", e);
			return ResponseEntity.internalServerError()
					.body(new ApiResponse<>(false, "Unable to verify OTP. Please try again.", null));
		}
	}

	/**
	 * Login with OTP. Verifies the OTP sent by /mpmartv/sendOtpForgotPassword
	 * and issues a session. Does not change the user's password.
	 */
	@PostMapping("/login-with-otp")
	public ResponseEntity<ApiResponse<LoginSessionData>> loginWithOtp(@RequestBody Map<String, Object> body,
			HttpServletResponse response) {

		String mobile = text(body, "mobile");
		String userIdText = text(body, "userId");
		String otp = text(body, "otp");

		if (StringUtils.isAnyBlank(mobile, userIdText, otp)) {
			return ResponseEntity.badRequest()
					.body(new ApiResponse<>(false, "Mobile, user and OTP are required", null));
		}

		final long userId;
		try {
			userId = Long.parseLong(userIdText);
		} catch (NumberFormatException e) {
			return ResponseEntity.badRequest()
					.body(new ApiResponse<>(false, "Invalid user id", null));
		}

		try {
			Users user = userService.findById(userId);
			if (user == null || StringUtils.isBlank(user.getUsername())) {
				return ResponseEntity.badRequest()
						.body(new ApiResponse<>(false, "User not found", null));
			}
			if (!mobile.equals(StringUtils.trimToEmpty(user.getMobileNo()))) {
				return ResponseEntity.badRequest().body(new ApiResponse<>(false,
						"Selected user does not belong to this mobile number", null));
			}

			String otpError = validateLoginOtp(mobile, otp);
			if (otpError != null) {
				return ResponseEntity.badRequest()
						.body(new ApiResponse<>(false, otpError, null));
			}

			UserDetails userDetails = securityUserDetailsService.loadUserByUsername(user.getUsername());
			if (!userDetails.isEnabled()) {
				return ResponseEntity.badRequest()
						.body(new ApiResponse<>(false, "Account is disabled", null));
			}

			LoginSessionData data = issueSuccessSession(user, userDetails, userDetails.getUsername(), response);
			clearLoginOtp(mobile);
			logger.info("[LOGIN-OTP] success username='{}' roles='{}'", data.getUsername(), data.getRole());
			return ResponseEntity.ok(new ApiResponse<>(true, "Login Successful", data));
		} catch (UsernameNotFoundException e) {
			return ResponseEntity.badRequest()
					.body(new ApiResponse<>(false, "User not found", null));
		} catch (Exception e) {
			logger.error("[LOGIN-OTP] error", e);
			return ResponseEntity.internalServerError()
					.body(new ApiResponse<>(false, "Unable to verify OTP. Please try again.", null));
		}
	}

	/**
	 * Forgot Password. Checks the OTP from /mpmartv/generateOtpForLogin and saves
	 * the password the user typed. Does not issue a login token.
	 */
	@PostMapping("/forgot-password/reset")
	public ResponseEntity<ApiResponse<Object>> forgotPasswordReset(@RequestBody Map<String, Object> body) {
		String mobile = text(body, "mobile");
		String userIdText = text(body, "userId");
		String otp = text(body, "otp");
		String newPassword = text(body, "newPassword");
		String confirmPassword = text(body, "confirmPassword");

		if (StringUtils.isAnyBlank(mobile, userIdText, otp, newPassword, confirmPassword)) {
			return ResponseEntity.badRequest()
					.body(new ApiResponse<>(false, "Mobile, user, OTP and new password are required", null));
		}
		if (!newPassword.equals(confirmPassword)) {
			return ResponseEntity.badRequest()
					.body(new ApiResponse<>(false, "New password and confirm password do not match", null));
		}

		final long userId;
		try {
			userId = Long.parseLong(userIdText);
		} catch (NumberFormatException e) {
			return ResponseEntity.badRequest()
					.body(new ApiResponse<>(false, "Invalid user id", null));
		}

		try {
			Users user = userService.findById(userId);
			if (user == null) {
				return ResponseEntity.badRequest()
						.body(new ApiResponse<>(false, "User not found", null));
			}
			if (!mobile.equals(StringUtils.trimToEmpty(user.getMobileNo()))) {
				return ResponseEntity.badRequest().body(new ApiResponse<>(false,
						"Selected user does not belong to this mobile number", null));
			}

			String otpError = validateLoginOtp(mobile, otp);
			if (otpError != null) {
				return ResponseEntity.badRequest()
						.body(new ApiResponse<>(false, otpError, null));
			}

			userService.setPasswordFromForgotFlow(userId, newPassword);
			clearLoginOtp(mobile);
			logger.info("[FORGOT-PASSWORD] password updated userId={}", userId);
			return ResponseEntity.ok(new ApiResponse<>(true, "Password updated successfully", null));
		} catch (SUPBusinessException e) {
			logger.warn("[FORGOT-PASSWORD] reset failed: {}", e.getMessage());
			return ResponseEntity.badRequest()
					.body(new ApiResponse<>(false, "Unable to reset password", null));
		} catch (Exception e) {
			logger.error("[FORGOT-PASSWORD] error", e);
			return ResponseEntity.internalServerError()
					.body(new ApiResponse<>(false, "Unable to reset password. Please try again.", null));
		}
	}

	@PostMapping("/resend-2fa")
	public ResponseEntity<ApiResponse<LoginSessionData>> resend2fa(@RequestBody Map<String, String> body) {
		String username = body != null ? body.get("username") : null;

		try {
			String verifiedUsername = login2faService.resendOtp(username);
			LoginSessionData data = new LoginSessionData();
			data.setLoginStep("OTP_RESENT");
			data.setUsername(verifiedUsername);
			String apiOtp = login2faService.getOtpForApiResponse();
			if (StringUtils.isNotBlank(apiOtp)) {
				data.setOtp(apiOtp);
			}
			return ResponseEntity.ok(new ApiResponse<>(true, "OTP resent successfully", data));
		} catch (IllegalArgumentException | IllegalStateException e) {
			String code = e.getMessage();
			return ResponseEntity.badRequest()
					.body(new ApiResponse<>(false, mapErrorMessage(code), null));
		} catch (Exception e) {
			logger.error("[2FA] resend error", e);
			return ResponseEntity.internalServerError()
					.body(new ApiResponse<>(false, "Unable to resend OTP. Please try again.", null));
		}
	}

	private LoginSessionData issueSuccessSession(Users user, UserDetails userDetails, String username,
			HttpServletResponse response) {
		UsernamePasswordAuthenticationToken securityAuth =
				new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

		String token = tokenService.createToken(securityAuth);
		response.setHeader("Authorization", "Bearer " + token);

		AuthTokenEntity tokenEntity = tokenRepository.findByTokenAndActive(token, true);
		LocalDateTime expiryTime = tokenEntity != null ? tokenEntity.getExpiryTime() : null;
		String roles = userDetails.getAuthorities().stream()
				.map(GrantedAuthority::getAuthority)
				.filter(a -> a.startsWith("ROLE_"))
				.collect(Collectors.joining(","));

		LoginSessionData data = new LoginSessionData();
		data.setLoginStep("SUCCESS");
		data.setUsername(username);
		data.setUserId(user.getId());
		data.setRole(roles);
		data.setToken(token);
		data.setDemography(user.getDistrict());

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
		data.setExpiryTime(expiryTime != null ? expiryTime.format(formatter) : null);
		return data;
	}

	/** Same 10-minute check as signup / SHG / department OTP (Constants.OTP_EXPIRY_MINUTES). */
	private String validateLoginOtp(String mobile, String otp) {
		return commonService.validateMobileOtp(mobile, otp);
	}

	private void clearLoginOtp(String mobile) {
		try {
			OtpGeneration otpFromDb = otpGenerationRepository.findByEmailIdMobileNo(mobile);
			if (otpFromDb != null) {
				otpGenerationRepository.delete(otpFromDb);
			}
		} catch (Exception e) {
			logger.warn("[LOGIN-OTP] could not clear OTP after login");
		}
	}

	private static String text(Map<String, Object> body, String key) {
		if (body == null || body.get(key) == null) {
			return null;
		}
		String value = String.valueOf(body.get(key)).trim();
		return value.isEmpty() ? null : value;
	}

	private String mapErrorMessage(String code) {
		if (StringUtils.isBlank(code)) {
			return "OTP verification failed";
		}
		switch (code) {
		case "INVALID_OTP":
			return "Invalid OTP. Please try again.";
		case "OTP_EXPIRED":
			return "OTP has expired. Please resend OTP.";
		case "TOO_MANY_ATTEMPTS":
			return "Too many invalid attempts. Please resend OTP.";
		case "OTP_ALREADY_USED":
			return "OTP already used. Please login again.";
		case "INVALID_USERNAME":
			return "Invalid or expired login session. Please login again.";
		case "RESEND_COOLDOWN":
			return "Please wait before requesting another OTP.";
		default:
			return code;
		}
	}
}
