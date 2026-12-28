package com.mapit.sup.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mapit.sup.entity.DepartmentSubroleMapping;

public interface DepartmentSubRoleMappingRepository extends JpaRepository<DepartmentSubroleMapping, Long> {

	
	DepartmentSubroleMapping findBySubDepartmentIdAndDemographytypeId(Long subDepartmentId, Long demographytypeId);
}
