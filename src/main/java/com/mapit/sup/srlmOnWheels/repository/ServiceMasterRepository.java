package com.mapit.sup.srlmOnWheels.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mapit.sup.srlmOnWheels.dto.ServiceDetailsDto;
import com.mapit.sup.srlmOnWheels.entity.ServiceMaster;

@Repository
public interface ServiceMasterRepository extends JpaRepository<ServiceMaster, Long> {

	Boolean existsByCategoryIdAndSubcategoryId(Long categoryId, Long subCategoryId);

	@Query("""
			    SELECT new com.mapit.sup.srlmOnWheels.dto.ServiceDetailsDto(
			        s.id,
			        s.serviceName,
			        s.description,
			        s.status,
			        s.serviceSubscriptionAmount,
			        s.serviceGstPercent,

			        c.id,
			        c.name,
			        c.nameHi,
			        c.price,
			        c.sgst,
			        c.cgst,
			        c.igst,

			        sc.id,
			        sc.name,
			        sc.nameHi,
			        sc.price,
			        sc.sgst,
			        sc.cgst,
			        sc.igst
			    )
			    FROM ServiceMaster s,
			         ServiceCategoryMaster c,
			         ServiceSubcategoryMaster sc
			    WHERE c.id = s.categoryId
			      AND sc.id = s.subcategoryId
			      AND sc.category.id = c.id
			      AND c.isActive = true
			      AND sc.isActive = true
			    ORDER BY s.id DESC
			""")
	List<ServiceDetailsDto> fetchServiceDetails();

	@Query("""
			    SELECT new com.mapit.sup.srlmOnWheels.dto.ServiceDetailsDto(

			        s.id,
			        s.serviceName,
			        s.description,
			        s.status,
			        s.serviceSubscriptionAmount,
			        s.serviceGstPercent,

			        c.id,
			        c.name,
			        c.nameHi,
			        c.price,
			        c.sgst,
			        c.cgst,
			        c.igst,

			        sc.id,
			        sc.name,
			        sc.nameHi,
			        sc.price,
			        sc.sgst,
			        sc.cgst,
			        sc.igst
			    )

			    FROM ServiceMaster s
			    JOIN ServiceCategoryMaster c
			        ON c.id = s.categoryId

			    JOIN ServiceSubcategoryMaster sc
			        ON sc.id = s.subcategoryId

			    WHERE c.isActive = true
			      AND sc.isActive = true

			      AND (
			            :search IS NULL
			            OR LOWER(s.serviceName) LIKE LOWER(CONCAT('%', :search, '%'))
			            OR LOWER(s.description) LIKE LOWER(CONCAT('%', :search, '%'))
			          )

			      AND (
			            :categoryId IS NULL
			            OR c.id = :categoryId
			          )

			      AND (
			            :subCategoryId IS NULL
			            OR sc.id = :subCategoryId
			          )
			""")
	Page<ServiceDetailsDto> getAllServices(@Param("search") String search, @Param("categoryId") Long categoryId,
			@Param("subCategoryId") Long subCategoryId, Pageable pageable);

	List<ServiceMaster> findByIdIn(List<Long> ids);

}
