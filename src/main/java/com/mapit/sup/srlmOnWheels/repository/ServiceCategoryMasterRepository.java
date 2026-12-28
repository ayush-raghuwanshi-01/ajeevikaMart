package com.mapit.sup.srlmOnWheels.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mapit.sup.srlmOnWheels.entity.ServiceCategoryMaster;

public interface ServiceCategoryMasterRepository extends JpaRepository<ServiceCategoryMaster,Long> {

    List<ServiceCategoryMaster> findByIsActiveTrue();
}
