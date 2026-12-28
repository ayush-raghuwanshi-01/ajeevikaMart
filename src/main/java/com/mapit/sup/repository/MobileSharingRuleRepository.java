package com.mapit.sup.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mapit.sup.entity.MobileSharingRule;

@Repository
public interface MobileSharingRuleRepository extends JpaRepository<MobileSharingRule, Long> {

	Optional<MobileSharingRule> findByRoleCodeAAndRoleCodeBAndActiveTrue(String roleCodeA, String roleCodeB);
}
