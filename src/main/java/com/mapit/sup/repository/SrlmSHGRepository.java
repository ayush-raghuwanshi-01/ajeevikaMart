package com.mapit.sup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mapit.sup.entity.SrlmSHG;

public interface SrlmSHGRepository extends JpaRepository<SrlmSHG, Long> {

    SrlmSHG findByShgGroupCode(String shgGroupCode);

    List<SrlmSHG> findByShgGroupCodeIn(Iterable<String> shgGroupCodes);

    SrlmSHG findByBankAccountNo(String accNo);
    SrlmSHG findByNewMobileNo(String mbNo);

    // UPDATED
    boolean existsByShgGroupCode(String shgGroupCode);

    @Query(value = "SELECT COUNT(DISTINCT shg_group_code) FROM srlm_shg_master", nativeQuery = true)
    long countDistinctShgGroupCodes();

    @Query(value = "SELECT " +
            "COUNT(shg.id) AS total_count, " +
            "SUM(CASE WHEN shg.shg_active = 'Y' THEN 1 ELSE 0 END) AS active_count, " +
            "SUM(CASE WHEN shg.shg_active = 'N' THEN 1 ELSE 0 END) AS inactive_count " +
            "FROM srlm_shg_master shg", nativeQuery = true)
    Object getShgActivityCounts();

    @Query(value = "SELECT " +
            "COUNT(shg.id), " +
            "SUM(CASE WHEN shg.shg_active = 'Y' THEN 1 ELSE 0 END), " +
            "SUM(CASE WHEN shg.shg_active = 'N' THEN 1 ELSE 0 END) " +
            "FROM srlm_shg_master shg " +
            "JOIN demography d_block ON shg.block_demography_id = d_block.demographyid " +
            "JOIN demography d_district ON d_block.parentdemographyid = d_district.demographyid " +
            "WHERE (:districtId IS NULL OR d_district.demographyid = :districtId) " +
            "AND (:blockId IS NULL OR d_block.demographyid = :blockId)",
            nativeQuery = true)
    Object getShgActivityCountsFiltered(@Param("districtId") Long districtId, @Param("blockId") Long blockId);

    @Query(value = "SELECT " +
            "shg.group_name, " +
            "pm.product_name, " +
            "SUM(oi.quantity), " +
            "SUM(oi.total_price) " +
            "FROM tbl_orders o " +
            "JOIN tbl_order_items oi ON o.order_id = oi.order_id " +
            "JOIN trade_product_master pm ON oi.product_id = pm.id " +
            "JOIN srlm_shg_master shg ON o.seller_id = shg.shg_group_code " +
            "GROUP BY shg.group_name, pm.product_name " +
            "ORDER BY shg.group_name, pm.product_name",
            nativeQuery = true)
    List<Object[]> getShgWiseProductSaleReport();
}