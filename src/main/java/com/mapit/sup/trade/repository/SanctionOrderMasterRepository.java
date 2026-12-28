package com.mapit.sup.trade.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mapit.sup.trade.entity.SanctionOrderMaster;

public interface SanctionOrderMasterRepository
        extends JpaRepository<SanctionOrderMaster, Long> {

    Optional<SanctionOrderMaster> findBySanctionOrderNumber(Long sanctionOrderNumber);
    @Query(value = """
            SELECT *
            FROM sanction_order_master
            WHERE sanction_order_number = :sanctionOrderNumber
            FOR UPDATE
            """, nativeQuery = true)
    Optional<SanctionOrderMaster> findBySanctionOrderNumberForUpdate(
            @Param("sanctionOrderNumber") Long sanctionOrderNumber);

    long countByOriginalSanctionOrderNumber(Long originalSanctionOrderNumber);
}





