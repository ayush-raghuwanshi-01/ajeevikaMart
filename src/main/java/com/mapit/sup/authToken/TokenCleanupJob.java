package com.mapit.sup.authToken;

import java.time.LocalDateTime;
import java.util.Date;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.mapit.sup.repository.Login2faOtpRepository;

import lombok.RequiredArgsConstructor;

/**
 * Nightly DB cleanup for auth tokens and login 2FA OTP rows.
 *
 * @author Manoj Sethiya
 */
@Component
@RequiredArgsConstructor
public class TokenCleanupJob {

	private final AuthTokenRepository tokenRepository;
	private final Login2faOtpRepository login2faOtpRepository;

	// Runs every night at 2 AM
	@Scheduled(cron = "0 0 2 * * ?")
	@Transactional
	public void cleanupExpiredTokens() {
		System.out.println("[TOKEN CLEANUP] Running at " + LocalDateTime.now());
		tokenRepository.deleteByExpiryTimeBefore(LocalDateTime.now());
		tokenRepository.deleteByActiveFalse();

		// login_2fa_otp: remove expired + used OTP rows 
		System.out.println("[2FA OTP CLEANUP] Running at " + LocalDateTime.now());
		login2faOtpRepository.deleteByExpiryTimeBefore(new Date());
		login2faOtpRepository.deleteByUsedTrue();
	}
}
