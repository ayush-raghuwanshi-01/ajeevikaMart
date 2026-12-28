package com.mapit.sup.trade.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mapit.sup.trade.entity.RequirementStatus;

@Repository
public interface RequirementStatusRepository extends JpaRepository<RequirementStatus, Long> {
	
	

	
	
}

