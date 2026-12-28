package com.mapit.sup.srlmOnWheels.repository;



import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mapit.sup.srlmOnWheels.entity.ServiceProviderServices;

import jakarta.transaction.Transactional;

@Repository
public interface ServiceProviderServicesRepository extends JpaRepository<ServiceProviderServices, Long> {

    //List<ServiceProviderServices> findByServiceProviderId(Long serviceProviderId);
	@Transactional 
	void deleteByServiceProvider_Id(Long serviceProviderId);
	
	
//	@Query(value =
//	        "SELECT " +
//	        "sps.id, " +
//	        "sp.id, " +
//
//	        "CONCAT(" +
//	        "COALESCE(sam.first_name,''),' '," +
//	        "COALESCE(sam.middle_name,''),' '," +
//	        "COALESCE(sam.last_name,'')" +
//	        ") AS serviceProviderName, " +
//
//	        "sam.samagra_id, " +
//	        "sam.email_id, " +
//	        "sp.mobile_no, " +
//
//	        "srv.id, " +
//	        "srv.service_name, " +
//
//	        "cat.id, " +
//	        "cat.name, " +
//
//	        "sub.id, " +
//	        "sub.name, " +
//
//	        "sps.service_description, " +
//	        "sps.service_cost, " +
//	        "sps.gst_percent, " +
//	        "sps.document_path, " +
//	        "sps.subscription_amount, " +
//	        "sps.approval_status, " +
//	        "sps.reject_remark " +
//
//	        "FROM tbl_service_provider_services sps " +
//
//	        "INNER JOIN tbl_service_providers sp " +
//	        "ON sp.id = sps.service_provider_id " +
//
//	        "LEFT JOIN tbl_service_provider_samagra sam " +
//	        "ON sam.service_provider_id = sp.id " +
//
//	        "LEFT JOIN mst_service srv " +
//	        "ON srv.id = sps.service_id " +
//
//	        "LEFT JOIN mst_service_category cat " +
//	        "ON cat.id = sps.category_id " +
//
//	        "LEFT JOIN mst_service_subcategory sub " +
//	        "ON sub.id = sps.subcategory_id " +
//
////	        "WHERE sp.approval_status='APPROVED' " +
//"WHERE sp.approval_status_id = 2" +
//	       
//	        "AND sp.present_district_id = :districtId " +
//
//	        "AND ( " +
//	        ":search='' " +
//
//	        "OR sp.mobile_no LIKE CONCAT('%',:search,'%') " +
//
//	        "OR sam.samagra_id LIKE CONCAT('%',:search,'%') " +
//
//	        "OR sam.first_name LIKE CONCAT('%',:search,'%') " +
//
//	        "OR sam.last_name LIKE CONCAT('%',:search,'%') " +
//
//	        "OR srv.service_name LIKE CONCAT('%',:search,'%') " +
//
//	        "OR cat.name LIKE CONCAT('%',:search,'%') " +
//
//	        "OR sub.name LIKE CONCAT('%',:search,'%') " +
//
//	        ") " +
//
//	        "ORDER BY sps.id DESC " +
//
//	        "LIMIT :start,:length",
//	        nativeQuery = true)
//	List<Object[]> fetchApprovedServices(
//	        @Param("search") String search,
//	        @Param("districtId") Long districtId,
//	        @Param("start") Integer start,
//	        @Param("length") Integer length);
	
	@Query(value =
	        "SELECT " +
	        "sps.id, " +
	        "sp.id, " +
	        "CONCAT(" +
	        "COALESCE(sam.first_name,''),' '," +
	        "COALESCE(sam.middle_name,''),' '," +
	        "COALESCE(sam.last_name,'')" +
	        ") AS serviceProviderName, " +
	        "sam.samagra_id, " +
	        "sam.email_id, " +
	        "sp.mobile_no, " +
	        "srv.id, " +
	        "srv.service_name, " +
	        "cat.id, " +
	        "cat.name, " +
	        "sub.id, " +
	        "sub.name, " +
	        "sps.service_description, " +
	        "sps.service_cost, " +
	        "sps.gst_percent, " +
	        "sps.document_path, " +
	        "sps.subscription_amount, " +
	        
	        "ss.status_name AS approval_status, " + 
	        
	        "sps.reject_remark " +

	        "FROM tbl_service_provider_services sps " +
	        "INNER JOIN tbl_service_providers sp ON sp.id = sps.service_provider_id " +
	        "LEFT JOIN tbl_service_provider_samagra sam ON sam.service_provider_id = sp.id " +
	        "LEFT JOIN mst_service srv ON srv.id = sps.service_id " +
	        "LEFT JOIN mst_service_category cat ON cat.id = sps.category_id " +
	        "LEFT JOIN mst_service_subcategory sub ON sub.id = sps.subcategory_id " +
	        

	        "LEFT JOIN mst_service_status ss ON ss.id = sps.approval_status_id " + 

	        "WHERE sp.approval_status_id = 2 " +
	        "AND sp.present_district_id = :districtId " +
	        "AND ( " +
	        ":search='' " +
	        "OR sp.mobile_no LIKE CONCAT('%',:search,'%') " +
	        "OR sam.samagra_id LIKE CONCAT('%',:search,'%') " +
	        "OR sam.first_name LIKE CONCAT('%',:search,'%') " +
	        "OR sam.last_name LIKE CONCAT('%',:search,'%') " +
	        "OR srv.service_name LIKE CONCAT('%',:search,'%') " +
	        "OR cat.name LIKE CONCAT('%',:search,'%') " +
	        "OR sub.name LIKE CONCAT('%',:search,'%') " +
	        ") " +
	        "ORDER BY sps.id DESC " +
	        "LIMIT :start,:length",
	        nativeQuery = true)
	List<Object[]> fetchApprovedServices(
	        @Param("search") String search,
	        @Param("districtId") Long districtId,
	        @Param("start") Integer start,
	        @Param("length") Integer length);
	
	@Query(value =
	        "SELECT COUNT(*) " +

	        "FROM tbl_service_provider_services sps " +

	        "INNER JOIN tbl_service_providers sp " +
	        "ON sp.id=sps.service_provider_id " +

	        "LEFT JOIN tbl_service_provider_samagra sam " +
	        "ON sam.service_provider_id=sp.id " +

	        "LEFT JOIN mst_service srv " +
	        "ON srv.id=sps.service_id " +

	        "LEFT JOIN mst_service_category cat " +
	        "ON cat.id=sps.category_id " +

	        "LEFT JOIN mst_service_subcategory sub " +
	        "ON sub.id=sps.subcategory_id " +

//	        "WHERE sp.approval_status='APPROVED' " +
"WHERE sp.approval_status_id = 2 " +
	        
			"AND sp.present_district_id=:districtId " +

	        "AND ( " +
	        ":search='' " +

	        "OR sp.mobile_no LIKE CONCAT('%',:search,'%') " +

	        "OR sam.samagra_id LIKE CONCAT('%',:search,'%') " +

	        "OR sam.first_name LIKE CONCAT('%',:search,'%') " +

	        "OR sam.last_name LIKE CONCAT('%',:search,'%') " +

	        "OR srv.service_name LIKE CONCAT('%',:search,'%') " +

	        "OR cat.name LIKE CONCAT('%',:search,'%') " +

	        "OR sub.name LIKE CONCAT('%',:search,'%') " +

	        ")",
	        nativeQuery = true)
	Long countApprovedServices(
	        @Param("search") String search,
	        @Param("districtId")Long districtId);
	
	

	//old enum
//    boolean existsByServiceProviderIdAndServiceIdAndApprovalStatus(
//            Long serviceProviderId,
//            Long serviceId,
//            String approvalStatus
//    );
    
	boolean existsByServiceProviderIdAndServiceIdAndApprovalStatusId(
            Long serviceProviderId,
            Long serviceId,
            Integer approvalStatusId
    );
	
	
	// old enum
//     boolean existsByServiceProviderIdAndServiceIdAndApprovalStatusAndIsEnable(
//            Long serviceProviderId,
//            Long serviceId,
//            String approvalStatus,
//            Boolean isEnable// (change me later)
//    );
	
	boolean existsByServiceProviderIdAndServiceIdAndApprovalStatusIdAndIsEnable(
            Long serviceProviderId,
            Long serviceId,
            Integer approvalStatusId,
            Boolean isEnable
    );
    //-------------------------------------
    
    //enum
//    @Query(value = """
//            SELECT sps.*
//            FROM tbl_service_provider_services sps
//
//            INNER JOIN tbl_service_providers sp
//                    ON sp.id = sps.service_provider_id
//
//            INNER JOIN users u
//                    ON u.id = sp.user_id
//
//            WHERE sps.service_id = :serviceId
//
//            AND sps.approval_status = 'APPROVED'
//            -- AND sps.is_enable = 1  --(change me later)
//
//    
//    		
//            AND sp.approval_status = 'APPROVED'
//            AND sp.status = 'ACTIVE'
//            AND sp.is_available = 1
//
//            AND u.status = 'ACTIVE'
//
//            AND sp.present_district_id = :districtId
//            """,
//            nativeQuery = true)
//    List<ServiceProviderServices> getProvidersByServiceAndDistrict(
//            @Param("serviceId") Long serviceId,
//            @Param("districtId") Long districtId);
	@Query(value = """
            SELECT sps.*
            FROM tbl_service_provider_services sps

            INNER JOIN tbl_service_providers sp
                    ON sp.id = sps.service_provider_id

            INNER JOIN users u
                    ON u.id = sp.user_id

            WHERE sps.service_id = :serviceId

           
            AND sps.approval_status_id = 2
            AND sp.approval_status_id = 2
             -- AND sps.is_enable = 1  --(change me later)
            
            AND sp.status = 'ACTIVE'
            AND sp.is_available = 1
            AND u.status = 'ACTIVE'
            AND sp.present_district_id = :districtId
            """,
            nativeQuery = true)
    List<ServiceProviderServices> getProvidersByServiceAndDistrict(
            @Param("serviceId") Long serviceId,
            @Param("districtId") Long districtId);
    
    
    boolean existsByServiceProvider_IdAndServiceId(
            Long providerId,
            Long serviceId);

    List<ServiceProviderServices>
    findByServiceProvider_Id(Long serviceProviderId);
    
//    Optional<ServiceProviderServices>
//    findByIdAndServiceProvider_Id(
//            Long id,
//            Long serviceProviderId);
    
    Optional<ServiceProviderServices>
    findByIdAndServiceProvider_Id(
            Long id,
            Long serviceProviderId
    );
    
    Optional<ServiceProviderServices>
    findByServiceProvider_IdAndServiceId(
            Long providerId,
            Long serviceId);
    
    
    List<ServiceProviderServices> findByServiceProviderIdOrderByIdDesc(Long serviceProviderId);
    
}