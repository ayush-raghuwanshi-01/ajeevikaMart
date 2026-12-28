package com.mapit.sup.srlmOnWheels.repository;

import com.mapit.sup.srlmOnWheels.entity.ServiceSubcategoryMaster;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ServiceSubcategoryMasterRepository extends JpaRepository<ServiceSubcategoryMaster,Long> {
    List<ServiceSubcategoryMaster> findByCategoryIdAndIsActiveTrue(Long categoryId);

    boolean existsByIdAndCategoryId(Long subcatId,Long catId);
}
