package com.mapit.sup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mapit.sup.entity.SHGRegistrationDetails;


@Repository

public interface ShgRegistrationDetailsRepository extends JpaRepository <SHGRegistrationDetails, Integer> {
	
	 SHGRegistrationDetails findByShgGroupCode(String shgGroupCode);


	    @Query(value = """
	        SELECT COUNT(*)
	        FROM tbl_shg_registration_details
	        WHERE is_approved_by_state = 1
	          AND (
	                (:userType = 'STATE')
	             OR (:userType = 'DISTRICT' AND district_id = :demoId)
	             OR (:userType = 'BLOCK' AND block_id = :demoId)
	          )
	        """, nativeQuery = true)
	    long countShgByUserType(@Param("userType") String userType,
	                            @Param("demoId") Long demoId);

	    List<SHGRegistrationDetails> findByGstNo(String gstNo);
}
