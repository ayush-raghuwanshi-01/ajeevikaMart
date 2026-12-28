package com.mapit.sup.trade.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mapit.sup.trade.entity.SmsTemplateEntity;

public interface SmsTemplateRepository extends JpaRepository<SmsTemplateEntity, Long> {

    Optional<SmsTemplateEntity> findByEventAndLanguageCodeAndIsActive(
        String event,
        String languageCode,
        boolean isActive
    );
}
