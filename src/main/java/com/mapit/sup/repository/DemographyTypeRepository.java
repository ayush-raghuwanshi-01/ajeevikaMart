package com.mapit.sup.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mapit.sup.entity.DemoGraphyType;

public interface DemographyTypeRepository extends JpaRepository<DemoGraphyType, Long>{

	
	DemoGraphyType findByDemographyTypeId(Long demographyTypeId);
}
