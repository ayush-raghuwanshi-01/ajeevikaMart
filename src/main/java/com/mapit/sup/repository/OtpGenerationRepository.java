package com.mapit.sup.repository;

import java.util.Date;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mapit.sup.entity.OtpGeneration;

public interface OtpGenerationRepository extends
		JpaRepository<OtpGeneration, String> {

	OtpGeneration findByEmailIdMobileNo(String emailId);

	@Modifying(clearAutomatically = true, flushAutomatically = true)
	@Query(value = "INSERT INTO otp_generation (email_id_mobile_no, otp, created_date) "
			+ "VALUES (:emailIdMobileNo, :otp, :createdDate) "
			+ "ON DUPLICATE KEY UPDATE otp = :otp, created_date = :createdDate",
			nativeQuery = true)
	int upsertOtp(@Param("emailIdMobileNo") String emailIdMobileNo,
			@Param("otp") Integer otp,
			@Param("createdDate") Date createdDate);
}
