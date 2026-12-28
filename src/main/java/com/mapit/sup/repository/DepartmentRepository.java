package com.mapit.sup.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mapit.sup.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long>{
	
	Department findByDepartmentId(Long departmentId);

}
