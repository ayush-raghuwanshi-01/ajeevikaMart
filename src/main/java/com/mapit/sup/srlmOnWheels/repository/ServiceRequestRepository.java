package com.mapit.sup.srlmOnWheels.repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mapit.sup.srlmOnWheels.entity.ServiceRequest;

import jakarta.transaction.Transactional;

@Repository
public interface ServiceRequestRepository extends JpaRepository<ServiceRequest ,Long> {


    //enum
//    @Query("""
//    	       SELECT COUNT(sr) > 0
//    	       FROM ServiceRequest sr
//    	       WHERE sr.userId = :userId
//    	       AND sr.serviceId = :serviceId
//    	       AND sr.preferredDate = :date
//    	       AND sr.status IN :statuses
//    	       AND (
//    	            sr.preferredStartTime < :endTime
//    	            AND sr.preferredEndTime > :startTime
//    	       )
//    	       """)
//    	boolean existsOverlappingRequest(
//    	        Long userId,
//    	        Long serviceId,
//    	        LocalDate date,
//    	        LocalTime startTime,
//    	        LocalTime endTime,
//    	        List<String> statuses
//    	);
	@Query("""
	           SELECT COUNT(sr) > 0
	           FROM ServiceRequest sr
	           WHERE sr.userId = :userId
	           AND sr.serviceId = :serviceId
	           AND sr.preferredDate = :date
	           AND sr.statusId IN :statuses       
	           AND (
	                sr.preferredStartTime < :endTime
	                AND sr.preferredEndTime > :startTime
	           )
	           """)
	    boolean existsOverlappingRequest(
	            Long userId,
	            Long serviceId,
	            LocalDate date,
	            LocalTime startTime,
	            LocalTime endTime,
	            List<Integer> statuses          
	    );
    
    Optional<ServiceRequest> findById(Long id);
    
    
//    List<ServiceRequest> findByUserIdOrderByCreatedDateDesc(Long userId);
    
    //enum
//    @Query("""
//            SELECT sr
//            FROM ServiceRequest sr
//            WHERE sr.userId = :userId
//
//            AND (
//                    :status IS NULL
//                    OR :status = ''
//                    OR sr.status = :status
//                )
//            """)
//    Page<ServiceRequest> findCustomerRequests(
//            @Param("userId") Long userId,
//            @Param("status") String status,
//            Pageable pageable);
    @Query("""
            SELECT sr
            FROM ServiceRequest sr
            WHERE sr.userId = :userId

            AND (
                    :statusId IS NULL
                    OR sr.statusId = :statusId
                )
            """)
    Page<ServiceRequest> findCustomerRequests(
            @Param("userId") Long userId,
            @Param("statusId") Integer statusId,  
            Pageable pageable);
    
    //for schedular------------------------------
    
    //enum
//    @Modifying
//    @Transactional
//    @Query(value = """
//        UPDATE tbl_service_request
//        SET status = 'EXPIRED',
//            modified_date = NOW()
//        WHERE status IN ('PENDING','ACCEPTED')
//        AND (
//                preferred_date < CURDATE()
//
//                OR
//
//                (
//                    preferred_date = CURDATE()
//                    AND preferred_end_time <= CURTIME()
//                )
//            )
//        """,
//        nativeQuery = true)
//    int expireServiceRequests();
    
    
    @Modifying
    @Transactional
    @Query(value = """
        UPDATE tbl_service_request
        SET status_id = 6,                  
            modified_date = NOW()
        WHERE status_id IN (1, 2)           
        AND (
                preferred_date < CURDATE()
                OR
                (
                    preferred_date = CURDATE()
                    AND preferred_end_time <= CURTIME()
                )
            )
        """, nativeQuery = true)
    int expireServiceRequests();
    //----------------------------------------
}
