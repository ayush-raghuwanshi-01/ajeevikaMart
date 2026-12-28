package com.mapit.sup.trade.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mapit.sup.trade.entity.SanctionOrderMemberDetail;

public interface SanctionOrderMemberDetailRepository extends JpaRepository<SanctionOrderMemberDetail, Long> {

    List<SanctionOrderMemberDetail> findBySanctionOrderNumberOrderByIdAsc(Long sanctionOrderNumber);

    boolean existsByPortalReferenceNo(String portalReferenceNo);
    
    @Query(value = "select * from sanction_order_member_detail where sanction_order_number = :sanctionOrderNumber order by id asc", nativeQuery = true)
    List<SanctionOrderMemberDetail> findBySanctionOrderNumber(Long sanctionOrderNumber);
    
    @Query(value = "select * from sanction_order_member_detail where sanction_order_number = :sanctionOrderNumber and portal_reference_no = :portalReferenceNo limit 1", nativeQuery = true)
    Optional<SanctionOrderMemberDetail> findBySanctionOrderNumberAndPortalReferenceNo(Long sanctionOrderNumber, String portalReferenceNo);

    @Query(value = "select d.* from sanction_order_member_detail d "
            + "join sanction_order_master m on m.id = d.sanction_order_master_id "
            + "where d.payment_status_id = 110 and d.is_payment_failed = 1 "
            + "and d.is_active = 1 and m.is_active = 1 "
            + "and coalesce(d.retry_count, 0) = 0 "
            + "and d.retried_in_so_number is null "
            + "order by d.sanction_order_number desc, d.id asc", nativeQuery = true)
    List<SanctionOrderMemberDetail> findRetryEligibleFailedDetails();

    @Query(value = "select * from sanction_order_member_detail "
            + "where id in (:detailIds) order by id asc for update", nativeQuery = true)
    List<SanctionOrderMemberDetail> findAllByIdForUpdate(@Param("detailIds") List<Long> detailIds);

    boolean existsByOriginalDetailId(Long originalDetailId);
}



