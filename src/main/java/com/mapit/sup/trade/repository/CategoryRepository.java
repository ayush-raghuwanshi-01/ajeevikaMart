package com.mapit.sup.trade.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mapit.sup.trade.entity.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

	List<Category> findByParentIdAndIsEnabledOrderByCategoryNameAsc(Long parentId, String status); 

	Page<Category> findByCategoryNameContainingAndIsEnabledAndParentId(Pageable pageable, String name, String status, Long parentId);

	Page<Category> findByParentId(Pageable pageable, Long parentId);
	
	List<Category> findByParentId(Long parentId);
	List<Category> findByParentIdAndIsSHG(Long parentId,String isSHG);

	Optional<Category> findById(Long id);

	@Query("from Category s where (s.categoryName like %:name% )")		 
	public Page<Category> findByCategoryName(Pageable pageable, @Param("name") String name);

	Page<Category> findByParentIdNot(Pageable pageable, long l);
	
	@Query("from Category s where (s.categoryName like %:name% And s.parentId=:l )")		 
	Page<Category> findByCategoryNameAndParentId(Pageable pageable, @Param("name") String name, @Param("l") Long l);
	
	@Query("from Category s where (s.categoryName like %:name% And s.parentId=:l )")		 
	Page<Category> findByCategoryNameAndParentIdNot(Pageable pageable, @Param("name") String name, @Param("l") Long l);
	
	List<Category> findByParentIdAndIsEnabled(Long parentId, String isEnabled);

}

