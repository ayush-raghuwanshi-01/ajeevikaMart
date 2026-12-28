package com.mapit.sup.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mapit.sup.entity.SHGStitchingConsent;

public interface SHGStitchingConsentRepository extends JpaRepository<SHGStitchingConsent, Long>{

	SHGStitchingConsent findByShgGroupCode(String shgGroupCode);

	SHGStitchingConsent findByNewMobileNo(String mbNo);

	SHGStitchingConsent findByShgGroupCodeAndSessionId(String shgGroupCode, Long sessionId);
	
}
