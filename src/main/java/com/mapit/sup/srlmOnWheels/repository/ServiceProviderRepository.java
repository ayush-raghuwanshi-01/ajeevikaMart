package com.mapit.sup.srlmOnWheels.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mapit.sup.srlmOnWheels.entity.ServiceProvider;

@Repository
public interface ServiceProviderRepository extends JpaRepository<ServiceProvider,Long> {

    Boolean existsByMobileNo(String mobileNo);
    ServiceProvider findByMobileNo(String mobileNo);

//    @Query(value = """
//            SELECT DISTINCT sp.*
//            FROM tbl_service_providers sp
//
//            INNER JOIN users u
//                ON u.id = sp.user_id
//
//            INNER JOIN tbl_service_provider_services sps
//                ON sps.service_provider_id = sp.id
//
//            WHERE sps.service_id = :serviceId
//            AND sps.approval_status = 'APPROVED'
//            AND sp.approval_status = 'APPROVED'
//            AND u.status = 'ACTIVE'
//
//            AND (
//                SELECT district
//                FROM mst_pincode
//                WHERE pincode = sp.pincode
//                LIMIT 1
//            ) = (
//                SELECT district
//                FROM mst_pincode
//                WHERE pincode = :pincode
//                LIMIT 1
//            )
//            """, nativeQuery = true)
//    List<ServiceProvider> getProvidersByService(
//            @Param("serviceId") Long serviceId,
//            @Param("pincode") String pincode
//    );

    //old enum query 
//    @Query(value = """
//            SELECT DISTINCT sp.*
//            FROM tbl_service_providers sp
//
//            INNER JOIN users u
//                ON u.id = sp.user_id
//
//            INNER JOIN tbl_service_provider_services sps
//                ON sps.service_provider_id = sp.id
//
//            WHERE sps.service_id = :serviceId
//            AND sps.approval_status = 'APPROVED'
//            -- AND sps.is_enable = 1  --(change me later)
//         
//
//            AND sp.approval_status = 'APPROVED'
//            AND u.status = 'ACTIVE'
//            AND sp.present_district_id = :districtId
//            """,
//            nativeQuery = true)
//    List<ServiceProvider> getProvidersByService(
//            @Param("serviceId") Long serviceId,
//            @Param("districtId") Long districtId
//    );
    @Query(value = """
            SELECT DISTINCT sp.*
            FROM tbl_service_providers sp
            INNER JOIN users u ON u.id = sp.user_id
            INNER JOIN tbl_service_provider_services sps ON sps.service_provider_id = sp.id
            WHERE sps.service_id = :serviceId
            AND sps.approval_status_id = 2 
            AND sp.approval_status_id = 2    
            AND u.status = 'ACTIVE'
            AND sp.present_district_id = :districtId
            """, nativeQuery = true)
    List<ServiceProvider> getProvidersByService(@Param("serviceId") Long serviceId, @Param("districtId") Long districtId);

    //old enum query 
//        @Query(value = """
//                SELECT
//                    sps.service_id               AS serviceId,
//                    sm.service_name              AS serviceName,
//
//                    sc.id                        AS categoryId,
//                    sc.name                      AS categoryName,
//
//                    ssc.id                       AS subCategoryId,
//                    ssc.name                     AS subCategoryName,
//
//                    sp.present_district_id       AS districtId,
//                    sp.present_district_name     AS districtName,
//
//                    COUNT(DISTINCT sp.id)        AS providerCount
//
//                FROM tbl_customer cust
//
//                INNER JOIN tbl_service_providers sp
//                        ON sp.present_district_id = cust.present_district_id
//                       AND sp.approval_status = 'APPROVED'
//                       AND sp.status = 'ACTIVE'
//
//                INNER JOIN users u
//                        ON u.id = sp.user_id
//                       AND u.status = 'ACTIVE'
//
//                INNER JOIN tbl_service_provider_services sps
//                        ON sps.service_provider_id = sp.id
//                       AND sps.approval_status = 'APPROVED'
//                        -- AND sps.is_enable = 1  --(change me later)
//
//                INNER JOIN mst_service sm
//                        ON sm.id = sps.service_id
//                       AND sm.status = 'ACTIVE'
//
//                LEFT JOIN mst_service_category sc
//                       ON sc.id = sps.category_id
//                      AND sc.is_active = 1
//
//                LEFT JOIN mst_service_subcategory ssc
//                       ON ssc.id = sps.subcategory_id
//                      AND ssc.is_active = 1
//
//                WHERE cust.user_id = :userId
//
//                GROUP BY
//                    sps.service_id,
//                    sm.service_name,
//                    sc.id,
//                    sc.name,
//                    ssc.id,
//                    ssc.name,
//                    sp.present_district_id,
//                    sp.present_district_name
//
//                ORDER BY sm.service_name
//                """, nativeQuery = true)
//        List<Object[]> getAvailableServicesListForCustomer(
//                @Param("userId") Long userId);
        
        ServiceProvider findByUserId(Long userId);
        
//        boolean existsByMobileNoAndIdNot(
//                String mobileNo,
//                Long id
//        );
        
        @Query(value = """
                SELECT
                    sps.service_id               AS serviceId,
                    sm.service_name              AS serviceName,
                    sc.id                        AS categoryId,
                    sc.name                      AS categoryName,
                    ssc.id                       AS subCategoryId,
                    ssc.name                     AS subCategoryName,
                    sp.present_district_id       AS districtId,
                    sp.present_district_name     AS districtName,
                    COUNT(DISTINCT sp.id)        AS providerCount
                FROM tbl_customer cust
                INNER JOIN tbl_service_providers sp 
                        ON sp.present_district_id = cust.present_district_id
                       AND sp.approval_status_id = 2 
                       AND sp.status = 'ACTIVE'
                INNER JOIN users u ON u.id = sp.user_id AND u.status = 'ACTIVE'
                INNER JOIN tbl_service_provider_services sps 
                        ON sps.service_provider_id = sp.id
                       AND sps.approval_status_id = 2  
                INNER JOIN mst_service sm ON sm.id = sps.service_id AND sm.status = 'ACTIVE'
                LEFT JOIN mst_service_category sc ON sc.id = sps.category_id AND sc.is_active = 1
                LEFT JOIN mst_service_subcategory ssc ON ssc.id = sps.subcategory_id AND ssc.is_active = 1
                WHERE cust.user_id = :userId
                GROUP BY sps.service_id, sm.service_name, sc.id, sc.name, ssc.id, ssc.name, sp.present_district_id, sp.present_district_name
                ORDER BY sm.service_name
                """, nativeQuery = true)
        List<Object[]> getAvailableServicesListForCustomer(@Param("userId") Long userId);
        
        
        boolean existsByMobileNoAndIdNot(
                String mobileNo,
                Long id
        );
    
}
