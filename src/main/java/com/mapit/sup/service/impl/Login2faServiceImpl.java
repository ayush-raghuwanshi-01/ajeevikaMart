package com.mapit.sup.service.impl;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mapit.sup.constants.Constants;
import com.mapit.sup.entity.Login2faOtp;
import com.mapit.sup.entity.Users;
import com.mapit.sup.repository.Login2faOtpRepository;
import com.mapit.sup.repository.UserRepository;
import com.mapit.sup.service.Login2faService;
import com.mapit.sup.service.UserService;
import com.mapit.sup.trade.enums.SmsEvent;
import com.mapit.sup.trade.service.SendSmsMessageNotifications;

@Service
public class Login2faServiceImpl implements Login2faService {

	private static final Logger logger = LoggerFactory.getLogger(Login2faServiceImpl.class);

	private static final int OTP_EXPIRY_MINUTES = Constants.OTP_EXPIRY_MINUTES;
	private static final int MAX_ATTEMPTS = 5;
	private static final int RESEND_COOLDOWN_SECONDS = 30;

	/**
	 * Local/staging: set fixed value e.g. 1804 for predictable OTP + API response.
	 * Prod: leave empty — random 6-digit OTP is generated (no OTP in API response).
	 */
	@Value("${login.2fa.fixed-otp-value:}")
	private String fixedOtpValue;

	@Autowired
	private Login2faOtpRepository login2faOtpRepository;

	@Autowired
	private SendSmsMessageNotifications sendSmsMessageNotifications;

	@Autowired
	private UserService userService;

	@Autowired
	private UserRepository userRepository;

	@Override
	@Transactional
	public String createAndSendOtp(Users user) throws Exception {
		if (user == null || StringUtils.isBlank(user.getUsername())) {
			throw new IllegalArgumentException("User is required");
		}
		if (StringUtils.isBlank(user.getMobileNo())) {
			throw new IllegalStateException("Mobile number not registered for this user");
		}

		String username = user.getUsername().trim();
		String otp = generateOtp();

		Date now = new Date();
		Calendar cal = Calendar.getInstance();
		cal.setTime(now);
		cal.add(Calendar.MINUTE, OTP_EXPIRY_MINUTES);

		login2faOtpRepository.invalidateUnusedByUsername(username);

		Login2faOtp row = new Login2faOtp();
		row.setUsername(username);
		row.setOtp(otp);
		row.setCreatedDate(now);
		row.setExpiryTime(cal.getTime());
		row.setUsed(false);
		row.setAttemptCount(0);
		login2faOtpRepository.saveAndFlush(row);

		if (shouldSendLogin2faSms(user)) {
			sendSmsAsync(user.getMobileNo().trim(), otp);
		} else {
			logger.info("[2FA] SMS skipped for username='{}' (non-customer in fixed OTP mode)", username);
		}
		logger.info("[2FA] New OTP row created for username='{}' id={} fixedMode={}",
				username, row.getId(), isFixedOtpMode());

		return username;
	}

	@Override
	@Transactional(noRollbackFor = { IllegalArgumentException.class, IllegalStateException.class })
	public String verifyOtp(String username, String otp) {
		if (StringUtils.isBlank(username) || StringUtils.isBlank(otp)) {
			throw new IllegalArgumentException("Username and OTP are required");
		}

		Login2faOtp row = login2faOtpRepository
				.findTopByUsernameAndUsedFalseOrderByCreatedDateDescIdDesc(username.trim())
				.orElseThrow(() -> new IllegalArgumentException("INVALID_USERNAME"));

		if (row.getExpiryTime() != null && row.getExpiryTime().before(new Date())) {
			throw new IllegalStateException("OTP_EXPIRED");
		}
		if (row.getAttemptCount() >= MAX_ATTEMPTS) {
			throw new IllegalStateException("TOO_MANY_ATTEMPTS");
		}

		if (!otp.trim().equals(row.getOtp())) {
			row.setAttemptCount(row.getAttemptCount() + 1);
			login2faOtpRepository.saveAndFlush(row);
			if (row.getAttemptCount() >= MAX_ATTEMPTS) {
				throw new IllegalStateException("TOO_MANY_ATTEMPTS");
			}
			throw new IllegalArgumentException("INVALID_OTP");
		}

		row.setUsed(true);
		login2faOtpRepository.saveAndFlush(row);
		logger.info("[2FA] OTP verified for username='{}' id={}", row.getUsername(), row.getId());
		return row.getUsername();
	}

	@Override
	@Transactional
	public String resendOtp(String username) throws Exception {
		if (StringUtils.isBlank(username)) {
			throw new IllegalArgumentException("Username is required");
		}

		String userKey = username.trim();
		Login2faOtp latest = login2faOtpRepository
				.findTopByUsernameAndUsedFalseOrderByCreatedDateDescIdDesc(userKey)
				.orElseThrow(() -> new IllegalArgumentException("INVALID_USERNAME"));

		Date now = new Date();
		if (latest.getCreatedDate() != null) {
			long elapsedMs = now.getTime() - latest.getCreatedDate().getTime();
			if (elapsedMs < RESEND_COOLDOWN_SECONDS * 1000L) {
				throw new IllegalStateException("RESEND_COOLDOWN");
			}
		}

		Users user = userService.findByUserName(userKey);
		if (user == null || StringUtils.isBlank(user.getMobileNo())) {
			throw new IllegalStateException("Mobile number not registered for this user");
		}

		return createAndSendOtp(user);
	}

	@Override
	public Login2faOtp findByUsername(String username) {
		if (StringUtils.isBlank(username)) {
			return null;
		}
		return login2faOtpRepository
				.findTopByUsernameAndUsedFalseOrderByCreatedDateDescIdDesc(username.trim())
				.orElse(null);
	}

	@Override
	public String getOtpForApiResponse() {
		return isFixedOtpMode() ? fixedOtpValue.trim() : null;
	}

	/** True when login.2fa.fixed-otp-value is set (local/staging). */
	private boolean isFixedOtpMode() {
		return StringUtils.isNotBlank(fixedOtpValue);
	}

	/** Prod: always send SMS. Local/staging: SMS only for customer role. */
	private boolean shouldSendLogin2faSms(Users user) {
		if (!isFixedOtpMode()) {
			return true;
		}
		Users userWithRoles = userRepository.findActiveByUsernameWithRoles(user.getUsername().trim());
		return hasCustomerRole(userWithRoles);
	}

	private boolean hasCustomerRole(Users user) {
		if (user == null || user.getRoles() == null) {
			return false;
		}
		return user.getRoles().stream()
				.anyMatch(r -> Constants.ROLE_CUSTOMER.equals(r.getRoleCode()));
	}

	private String generateOtp() {
		if (isFixedOtpMode()) {
			return fixedOtpValue.trim();//1804
		}
		char[] ch = { '1', '2', '3', '4', '5', '6', '7', '8', '9' };
		return RandomStringUtils.random(6, 0, ch.length, false, false, ch);
	}

	private void sendSmsAsync(String mobileNo, String otp) {
		try {
			sendSmsMessageNotifications.sendSmsMessage(
					SmsEvent.OTP,
					"en",
					mobileNo,
					List.of(otp));
		} catch (Exception e) {
			logger.error("[2FA] Failed to send OTP SMS to mobile ending ...{}",
					mobileNo != null && mobileNo.length() > 4 ? mobileNo.substring(mobileNo.length() - 4) : "****", e);
		}
	}
}
