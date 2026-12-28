package com.mapit.sup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mapit.sup.entity.SubDepartment;

public interface SubDepartmentRepository extends JpaRepository<SubDepartment, Long>{

	List<SubDepartment> findByDepartmentId(Long departmentId);
	
	List<SubDepartment> findBySubDepartmentId(Long subDepartmentId);
	
}
