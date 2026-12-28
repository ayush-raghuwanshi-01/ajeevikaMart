package com.mapit.sup.repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mapit.sup.entity.Login2faOtp;

public interface Login2faOtpRepository extends JpaRepository<Login2faOtp, Long> {

	/** Latest unused OTP row for username (multiple rows allowed per user). */
	Optional<Login2faOtp> findTopByUsernameAndUsedFalseOrderByCreatedDateDescIdDesc(String username);

	List<Login2faOtp> findByUsernameAndUsedFalse(String username);

	@Modifying(clearAutomatically = true, flushAutomatically = true)
	@Query("UPDATE Login2faOtp o SET o.used = true WHERE o.username = :username AND o.used = false")
	int invalidateUnusedByUsername(@Param("username") String username);

	/** Nightly cleanup — expired login 2FA OTP rows (same idea as auth token expiry delete). */
	void deleteByExpiryTimeBefore(Date time);

	/** Nightly cleanup — already used OTP rows (same idea as inactive auth tokens delete). */
	void deleteByUsedTrue();
}
