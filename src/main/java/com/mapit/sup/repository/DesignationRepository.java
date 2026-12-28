package com.mapit.sup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mapit.sup.entity.Designation;

public interface DesignationRepository extends JpaRepository<Designation, Long>{
	List<Designation> findByDesignationId(Long designationId);
}
