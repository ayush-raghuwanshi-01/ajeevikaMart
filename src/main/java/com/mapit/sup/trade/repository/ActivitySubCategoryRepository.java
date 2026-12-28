package com.mapit.sup.trade.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mapit.sup.trade.entity.ActivitySubCategory;

@Repository
public interface ActivitySubCategoryRepository extends JpaRepository<ActivitySubCategory, Long> {

	List<ActivitySubCategory> findByCategoryId(String categoryId);

//	ActivitySubCategory findById(Long string);

	
	
}

