package com.mapit.sup.trade.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mapit.sup.trade.entity.WhatsappTemplateEntity;

public interface WhatsappTemplateRepository extends JpaRepository<WhatsappTemplateEntity, Long> {

	Optional<WhatsappTemplateEntity>
	findByEventAndLanguageCodeAndIsActive(
	    String event,
	    String languageCode,
	    boolean isActive
	);
}
