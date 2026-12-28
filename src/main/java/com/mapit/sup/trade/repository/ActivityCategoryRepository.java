package com.mapit.sup.trade.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mapit.sup.trade.entity.ActivityCategory;

@Repository
public interface ActivityCategoryRepository extends JpaRepository<ActivityCategory, Long> {
	
//	@Query("from ActivityCategory s where (s.categoryName like %:name% )")		 
//	public Page<ActivityCategory> findByCategoryName(Pageable pageable, @Param("name") String name);
	
	@Query("from ActivityCategory s where lower(s.categoryName) like lower(concat('%', :name, '%'))")
	Page<ActivityCategory> findByCategoryName(Pageable pageable, @Param("name") String name);


//	Page<ActivityCategory> findByCategoryName(Pageable pageable);
	// Isse replace karein
//	Page<ActivityCategory> findByCategoryName(Pageable pageable, String categoryName);

	List<ActivityCategory> findByStatusOrderByCategoryNameAsc( String status);

    Optional<ActivityCategory> findById(Long id);

	
	
	
}

