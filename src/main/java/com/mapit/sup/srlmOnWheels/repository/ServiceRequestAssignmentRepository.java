package com.mapit.sup.srlmOnWheels.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mapit.sup.srlmOnWheels.dto.ServiceProviderAssignmentResponseDTO;
import com.mapit.sup.srlmOnWheels.entity.ServiceRequestAssignment;

import jakarta.transaction.Transactional;

public interface ServiceRequestAssignmentRepository extends JpaRepository<ServiceRequestAssignment,Long> {


    ServiceRequestAssignment findByRequestIdAndProviderId(Long requestId, Long providerId);

    //check later wether this method is used or not 
    //enum
//    Boolean existsByRequestIdAndStatus(Long requestId, String status);
 
    Boolean existsByRequestIdAndStatusId(Long requestId, Integer statusId);
    
    
    List<ServiceRequestAssignment>
    findByRequestId(Long requestId);
    
    List<ServiceRequestAssignment>
    findByRequestIdIn(List<Long> requestIds);
    
    
    //enum
//    @Query("""
//    		SELECT new com.mapit.sup.srlmOnWheels.dto.ServiceProviderAssignmentResponseDTO(
//
//    a.id,
//    sr.id,
//
//    a.status,
//    a.remarks,
//    a.responseDate,
//    a.verificationCode,
//
//    sm.id,
//    sm.serviceName,
//
//    sr.requestDescription,
//
//    sr.preferredDate,
//    sr.preferredStartTime,
//    sr.preferredEndTime,
//
//    sr.serviceAddress,
//    sr.pincode,
//
//    sr.status,
//
//    CONCAT(c.firstName,' ',c.lastName),
//    c.mobileNo,
//
//    sr.createdDate,
//
//    a.providerId,
//    sr.cancellationReason,
//    sr.cancelledDate
//
//)
//
//    		FROM ServiceRequestAssignment a
//
//    		JOIN ServiceRequest sr
//    		    ON sr.id = a.requestId
//
//    		JOIN ServiceMaster sm
//    		    ON sm.id = sr.serviceId
//
//    		JOIN Customer c
//    		    ON c.id = a.customerId
//
//    		WHERE a.providerId = :providerId
//
//    		AND (
//    		    :status IS NULL
//    		    OR a.status = :status
//    		)
//
//    		AND (
//    		    :serviceId IS NULL
//    		    OR sr.serviceId = :serviceId
//    		)
//
//    	
//
//    		ORDER BY sr.createdDate DESC
//    		""")
//    Page<ServiceProviderAssignmentResponseDTO>
//    fetchProviderAssignments(
//            @Param("providerId") Long providerId,
//            @Param("status") String status,
//            @Param("serviceId") Long serviceId,
//            Pageable pageable);

    @Query("""
            SELECT new com.mapit.sup.srlmOnWheels.dto.ServiceProviderAssignmentResponseDTO(
                a.id, 
                sr.id,
                a.statusId,         
                a.remarks, 
                a.responseDate, 
                a.verificationCode,
                sm.id, 
                sm.serviceName, 
                sr.requestDescription,
                sr.preferredDate, 
                sr.preferredStartTime, 
                sr.preferredEndTime,
                sr.serviceAddress, 
                sr.pincode,
                sr.statusId,        
                CONCAT(c.firstName,' ',c.lastName), 
                c.mobileNo,
                sr.createdDate, 
                a.providerId, 
                sr.cancellationReason, 
                sr.cancelledDate
            )
            FROM ServiceRequestAssignment a
            JOIN ServiceRequest sr ON sr.id = a.requestId
            JOIN ServiceMaster sm ON sm.id = sr.serviceId
            JOIN Customer c ON c.id = a.customerId
            WHERE a.providerId = :providerId
            AND ( :statusId IS NULL OR a.statusId = :statusId )   
            AND ( :serviceId IS NULL OR sr.serviceId = :serviceId )
            ORDER BY sr.createdDate DESC
        """)
        Page<ServiceProviderAssignmentResponseDTO> fetchProviderAssignments(
                @Param("providerId") Long providerId,
                @Param("statusId") Integer statusId,
                @Param("serviceId") Long serviceId,
                Pageable pageable);
    
    Optional<ServiceRequestAssignment> findById(Long id);


    //enum
//    @Modifying
//    @Query("""
//           UPDATE ServiceRequestAssignment a
//           SET a.status = 'EXPIRED'
//           WHERE a.requestId = :requestId
//           AND a.id <> :acceptedAssignmentId
//           AND a.status = 'PENDING'
//           """)
//    int expireOtherAssignments(
//            Long requestId,
//            Long acceptedAssignmentId);
    
    @Modifying
    @Query("""
           UPDATE ServiceRequestAssignment a
           SET a.statusId = 6
           WHERE a.requestId = :requestId
           AND a.id <> :acceptedAssignmentId
           AND a.statusId = 1
           """)
    int expireOtherAssignments(
            @Param("requestId") Long requestId,
            @Param("acceptedAssignmentId") Long acceptedAssignmentId);

    // schedular ---------------------------------
    
    //enum
//    @Modifying
//    @Transactional
//    @Query(value = """
//        UPDATE tbl_service_request_assignment a
//        INNER JOIN tbl_service_request sr
//            ON sr.id = a.request_id
//
//        SET a.status = 'EXPIRED',
//            a.response_date = NOW()
//
//        WHERE sr.status = 'EXPIRED'
//        AND a.status IN ('PENDING','ACCEPTED')
//        """,
//        nativeQuery = true)
//    int expireAssignments();
    @Modifying
    @Transactional
    @Query(value = """
        UPDATE tbl_service_request_assignment a
        INNER JOIN tbl_service_request sr ON sr.id = a.request_id
        SET a.status_id = 6,                   
            a.response_date = NOW()
        WHERE sr.status_id = 6                 
        AND a.status_id IN (1, 2)              
        """, nativeQuery = true)
    int expireAssignments();
//-----------------------------------------------------
    //enum
//    public ServiceRequestAssignment findFirstByRequestIdAndStatus(
//            Long requestId,
//            String status);
    public ServiceRequestAssignment findFirstByRequestIdAndStatusId(Long requestId, Integer statusId);
}
