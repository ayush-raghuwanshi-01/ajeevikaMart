package com.mapit.sup.trade.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.mapit.sup.trade.dto.InventorySummaryReportDTO;

@Repository
public class InventorySummaryReportRepository {

    @Autowired
    private NamedParameterJdbcTemplate jdbcTemplate;

    public Page<InventorySummaryReportDTO> fetchInventorySummaryReport(
            String shgName,
            String warehouseFilter,
            Integer warehouseId,
            Integer  fyId ,
            Pageable pageable,
            String compQuery
    ) {

        MapSqlParameterSource params = new MapSqlParameterSource();
        StringBuilder sql = new StringBuilder();

        sql.append(" SELECT ");
        sql.append("   wh.name AS warehouseName, ");
        sql.append("   offc.office_name_hi AS warehouseNameHindi, ");
        sql.append("   inv.product_master_id AS productId, ");
        sql.append("   pm.product_name AS productName, ");
        sql.append("   pm.hindi_name AS hindiName, ");
        sql.append("   shg.shg_group_name AS shgName, ");
        sql.append("   inv.quantity_available AS stockIn, ");
        sql.append("   inv.quantity_reserved AS stockOut ");
        sql.append(" FROM tbl_inventory inv ");
        sql.append(" LEFT JOIN tbl_warehouse wh ON wh.id = inv.warehouse_id ");
        sql.append(" LEFT JOIN mst_office offc ON offc.office_id = wh.office_id ");
        sql.append(" LEFT JOIN trade_product_master pm ON pm.id = inv.product_master_id ");
        sql.append(" LEFT JOIN tbl_shg_registration_details shg ON shg.shg_group_code = inv.supplier_id ");
        sql.append(" LEFT JOIN demography d_dist ON shg.district_id = d_dist.demographyid ");
        sql.append(" LEFT JOIN demography d_blk ON shg.block_id = d_blk.demographyid ");
        sql.append(" WHERE 1=1 ");

        // -------- compQuery --------
        if (compQuery != null && !compQuery.isEmpty()) {
            sql.append(compQuery);
        }

        // -------- Filters --------
        if (shgName != null && !shgName.trim().isEmpty()) {
            sql.append(" AND LOWER(shg.shg_group_name) LIKE :shgName ");
            params.addValue("shgName", "%" + shgName.toLowerCase() + "%");
        }

        if (warehouseFilter != null && !warehouseFilter.trim().isEmpty()) {
            sql.append(" AND LOWER(wh.name) LIKE :warehouseFilter ");
            params.addValue("warehouseFilter", "%" + warehouseFilter.toLowerCase() + "%");
        }

        if (warehouseId != null) {
            sql.append(" AND inv.warehouse_id = :warehouseId ");
            params.addValue("warehouseId", warehouseId);
        }
        
        if (fyId != null) {
            sql.append(" AND inv.financial_year_id = :fyId ");
            params.addValue("fyId", fyId);
        }


        // -------- Pagination --------
        sql.append(" ORDER BY inv.product_master_id ");
        sql.append(" LIMIT :limit OFFSET :offset ");

        params.addValue("limit", pageable.getPageSize());
        params.addValue("offset", pageable.getOffset());

        List<InventorySummaryReportDTO> content = jdbcTemplate.query(
                sql.toString(),
                params,
                new BeanPropertyRowMapper<>(InventorySummaryReportDTO.class)
        );

        // -------- Count Query --------
        StringBuilder countSql = new StringBuilder();
        countSql.append(" SELECT COUNT(*) ");
        countSql.append(" FROM tbl_inventory inv ");
        countSql.append(" LEFT JOIN tbl_warehouse wh ON wh.id = inv.warehouse_id ");
        countSql.append(" LEFT JOIN trade_product_master pm ON pm.id = inv.product_master_id ");
        countSql.append(" LEFT JOIN tbl_shg_registration_details shg ON shg.shg_group_code = inv.supplier_id ");
        countSql.append(" LEFT JOIN demography d_dist ON shg.district_id = d_dist.demographyid ");
        countSql.append(" LEFT JOIN demography d_blk ON shg.block_id = d_blk.demographyid ");
        countSql.append(" WHERE 1=1 ");

        if (compQuery != null && !compQuery.isEmpty()) {
            countSql.append(compQuery);
        }

        if (shgName != null && !shgName.trim().isEmpty()) {
            countSql.append(" AND LOWER(shg.shg_group_name) LIKE :shgName ");
        }

        if (warehouseFilter != null && !warehouseFilter.trim().isEmpty()) {
            countSql.append(" AND LOWER(wh.name) LIKE :warehouseFilter ");
        }

        if (warehouseId != null) {
            countSql.append(" AND inv.warehouse_id = :warehouseId ");
        }
        
        if (fyId != null) {
            countSql.append(" AND inv.financial_year_id = :fyId ");
        }

        long total = jdbcTemplate.queryForObject(
                countSql.toString(),
                params,
                Long.class
        );

        return new PageImpl<>(content, pageable, total);
    }
}


