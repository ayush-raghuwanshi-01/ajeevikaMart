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

import com.mapit.sup.trade.dto.PaymentDisbursementReportDto;

@Repository
public class PaymentDisbursementRepository {

    @Autowired
    private NamedParameterJdbcTemplate jdbcTemplate;

    public Page<PaymentDisbursementReportDto> fetchPaymentDisbursementReport(
            String search,
            Long districtId,
            Long blockId,
            String financialYear,
            Pageable pageable,
            String compQuery
    ) {

        MapSqlParameterSource params = new MapSqlParameterSource();

        StringBuilder sql = new StringBuilder();

        sql.append(" SELECT ");

        // Beneficiary & SHG Details
        sql.append("   somd.beneficiary_id AS beneficiaryId, ");
        sql.append("   somd.payment_receiver_name_en AS beneficiaryName, ");
        sql.append("   somd.shg_member_code AS shgMemberId, ");
        sql.append("   somd.shg_code AS shgCode, ");
        sql.append("   somd.shg_name AS shgName, ");

        // Location Details (somd.district_id / block_id store demography ids)
        sql.append("   COALESCE(d_dist.demography_name_eng, nd.district_name_en) AS districtName, ");
        sql.append("   COALESCE(d_blk.demography_name_eng, nb.block_name_en) AS blockName, ");

        // Bank Details
        sql.append("   somd.account_number AS accountNumber, ");
        sql.append("   somd.ifsc_code AS ifscCode, ");
        sql.append("   somd.bank_name AS bankName, ");
        sql.append("   somd.branch_name AS branchName, ");

        // Payment Details
        sql.append("   somd.individual_amount AS individualAmount, ");

        // Order Details
        sql.append("   somd.order_no AS orderNumber, ");
        sql.append("   somd.product_name AS productName, ");
        sql.append("   pm.hindi_name AS hindiName, ");

        // Warehouse Details
        sql.append("   somd.warehouse_id AS warehouseId, ");
        sql.append("   wh.name AS warehouseName, ");
        sql.append("   off.office_name_hi AS warehouseNameHindi, ");
        sql.append("   wh.address AS warehouseAddress, ");

        // Payment & Audit Details
        sql.append("   somd.payment_status_id AS paymentStatusId, ");
        sql.append("   somd.created_by AS createdBy, ");
        sql.append("   somd.date_created AS createdDate, ");
        sql.append("   somd.payment_year AS paymentYear ");

        // Main Table
        sql.append(" FROM sanction_order_member_detail somd ");
        sql.append(" LEFT JOIN tbl_order_items oi ");
        sql.append("   ON oi.order_item_id = somd.order_item_id ");
        sql.append(" LEFT JOIN trade_product_master pm ");
        sql.append("   ON pm.id = oi.product_id ");

        // Sanction Order Master
        sql.append(" LEFT JOIN sanction_order_master som ");
        sql.append("   ON som.id = somd.sanction_order_master_id ");

        // Demography (for MIS Dist/Block compQuery aliases d_dist / d_blk)
        sql.append(" LEFT JOIN demography d_dist ");
        sql.append("   ON d_dist.demographyid = somd.district_id ");

        sql.append(" LEFT JOIN demography d_blk ");
        sql.append("   ON d_blk.demographyid = somd.block_id ");

        // NRLM names (fallback display)
        sql.append(" LEFT JOIN nrlm_mst_district nd ");
        sql.append("   ON nd.district_id = somd.district_id ");

        sql.append(" LEFT JOIN nrlm_mst_block nb ");
        sql.append("   ON nb.block_id = somd.block_id ");

        // Warehouse
        sql.append(" LEFT JOIN tbl_warehouse wh ");
        sql.append("   ON wh.id = somd.warehouse_id ");
        sql.append(" LEFT JOIN mst_office off ");
        sql.append("   ON off.office_id = wh.office_id ");

        sql.append(" WHERE somd.is_active = 1 ");

        // compQuery
        if (compQuery != null && !compQuery.isEmpty()) {
            sql.append(compQuery);
        }

        // Search
        // Search by SHG Code, SHG Member Code and SHG Name
        if (search != null && !search.trim().isEmpty()) {

            sql.append(" AND ( ");

            sql.append(" LOWER(somd.shg_code) LIKE LOWER(:search) ");

            sql.append(" OR LOWER(somd.shg_member_code) LIKE LOWER(:search) ");

            sql.append(" OR LOWER(somd.shg_name) LIKE LOWER(:search) ");

            sql.append(" ) ");

            params.addValue(
                    "search",
                    "%" + search.trim() + "%"
            );
        }

        // District Filter
        if (districtId != null) {

            sql.append(" AND somd.district_id = :districtId ");

            params.addValue(
                    "districtId",
                    districtId
            );
        }

        // Block Filter
        if (blockId != null) {

            sql.append(" AND somd.block_id = :blockId ");

            params.addValue(
                    "blockId",
                    blockId
            );
        }

        // Financial Year Filter
        if (financialYear != null && !financialYear.trim().isEmpty()) {

            sql.append(" AND somd.payment_year = :financialYear ");

            params.addValue(
                    "financialYear",
                    financialYear
            );
        }

        // Pagination
        sql.append(" ORDER BY somd.date_created DESC ");

        sql.append(" LIMIT :limit OFFSET :offset ");

        params.addValue(
                "limit",
                pageable.getPageSize()
        );

        params.addValue(
                "offset",
                pageable.getOffset()
        );

        List<PaymentDisbursementReportDto> content =
                jdbcTemplate.query(
                        sql.toString(),
                        params,
                        new BeanPropertyRowMapper<>(
                                PaymentDisbursementReportDto.class
                        )
                );

        // ================= COUNT QUERY =================

        StringBuilder countSql = new StringBuilder();

        countSql.append(" SELECT COUNT(*) ");

        countSql.append(" FROM sanction_order_member_detail somd ");

        countSql.append(" LEFT JOIN sanction_order_master som ");
        countSql.append("   ON som.id = somd.sanction_order_master_id ");

        countSql.append(" LEFT JOIN demography d_dist ");
        countSql.append("   ON d_dist.demographyid = somd.district_id ");

        countSql.append(" LEFT JOIN demography d_blk ");
        countSql.append("   ON d_blk.demographyid = somd.block_id ");

        countSql.append(" LEFT JOIN nrlm_mst_district nd ");
        countSql.append("   ON nd.district_id = somd.district_id ");

        countSql.append(" LEFT JOIN nrlm_mst_block nb ");
        countSql.append("   ON nb.block_id = somd.block_id ");

        countSql.append(" LEFT JOIN tbl_warehouse wh ");
        countSql.append("   ON wh.id = somd.warehouse_id ");

        countSql.append(" WHERE somd.is_active = 1 ");

        // compQuery
        if (compQuery != null && !compQuery.isEmpty()) {
            countSql.append(compQuery);
        }

        // Search
        if (search != null && !search.trim().isEmpty()) {

            countSql.append(" AND ( ");

            countSql.append(" LOWER(somd.shg_code) LIKE LOWER(:search) ");

            countSql.append(" OR LOWER(somd.shg_member_code) LIKE LOWER(:search) ");

            countSql.append(" OR LOWER(somd.shg_name) LIKE LOWER(:search) ");

            countSql.append(" ) ");
        }

        // District Filter
        if (districtId != null) {

            countSql.append(" AND somd.district_id = :districtId ");
        }

        // Block Filter
        if (blockId != null) {

            countSql.append(" AND somd.block_id = :blockId ");
        }

        // Financial Year Filter
        if (financialYear != null && !financialYear.trim().isEmpty()) {

            countSql.append(
                    " AND somd.payment_year = :financialYear "
            );
        }

        long total = jdbcTemplate.queryForObject(
                countSql.toString(),
                params,
                Long.class
        );

        return new PageImpl<>(
                content,
                pageable,
                total
        );
    }
}