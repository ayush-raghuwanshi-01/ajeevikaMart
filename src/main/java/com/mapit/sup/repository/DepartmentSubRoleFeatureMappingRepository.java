package com.mapit.sup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mapit.sup.entity.DepartmentSubroleFeatureMapping;

public interface DepartmentSubRoleFeatureMappingRepository
		extends JpaRepository<DepartmentSubroleFeatureMapping, Integer> {

	List<DepartmentSubroleFeatureMapping> findBySubRole(String subRole);

}
