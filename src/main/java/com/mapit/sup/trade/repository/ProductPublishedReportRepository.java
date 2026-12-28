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

import com.mapit.sup.trade.dto.ProductPublishedReportDTO;

@Repository
public class ProductPublishedReportRepository {

    @Autowired
    private NamedParameterJdbcTemplate jdbcTemplate;

    public Page<ProductPublishedReportDTO> fetchProductPublishedReport(
            String shgName,
            Integer status,
            String memberType,
            Integer fyId,
            Pageable pageable,
            String compQuery
    ) {

        MapSqlParameterSource params = new MapSqlParameterSource();
        StringBuilder sql = new StringBuilder();

        // ===================== MAIN QUERY =====================
        sql.append("SELECT ")
           .append(" pm.id AS productId, ")
           .append(" pm.product_name AS productName, ")
           .append(" pm.hindi_name AS hindiName, ")
           .append(" shg.shg_group_name AS shgName, ")
           .append(" shg.shg_group_code AS shgCode, ")
           .append(" (SELECT demography_name_eng FROM demography dm WHERE dm.demographyid = shg.district_id) AS district, ")
           .append(" (SELECT demography_name_eng FROM demography dm WHERE dm.demographyid = shg.block_id) AS block, ")
           .append(" tc.name AS category, ")
           .append(" tc.name_hindi AS categoryHindi, ")
           .append(" inv.mrp AS mrp, ")
           .append(" inv.sale_price AS sellingPrice, ")
           .append(" inv.created_date AS listingDate, ")
           .append(" CASE tps.status ")
           .append("   WHEN 0 THEN 'Pending at Block' ")
           .append("   WHEN 1 THEN 'Rejected by Block' ")
           .append("   WHEN 2 THEN 'Approved by Block / Pending at District' ")
           .append("   WHEN 3 THEN 'Rejected at District' ")
           .append("   WHEN 4 THEN 'Approved by District / Pending at State' ")
           .append("   WHEN 5 THEN 'Rejected at State' ")
           .append("   WHEN 6 THEN 'Approved by State' ")
           .append("   WHEN 7 THEN 'Published' ")
           .append("   WHEN 8 THEN 'Unpublished' ")
           .append("   ELSE 'Unknown' ")
           .append(" END AS statusText, ")
           .append(" CASE ")
           .append("   WHEN tpsm_counts.member_count > 1 THEN 'Group' ")
           .append("   WHEN tpsm_counts.member_count <= 1 THEN 'Individual' ")
           .append("   ELSE NULL ")
           .append(" END AS memberType, ")
           .append(" tpsm_counts.max_financial_year_id AS financialYearId ")
           .append("FROM trade_product_master pm ")
           .append("LEFT JOIN trade_category tc ON tc.id = pm.category_id ")
           .append("LEFT JOIN tbl_inventory inv ON pm.id = inv.product_master_id ")
           .append("LEFT JOIN tbl_shg_registration_details shg ON shg.shg_group_code = inv.supplier_id ")
           .append("LEFT JOIN demography d_dist ON shg.district_id = d_dist.demographyid ")
           .append("LEFT JOIN demography d_blk ON shg.block_id = d_blk.demographyid ")
           .append("LEFT JOIN ( ")
           .append("    SELECT DISTINCT product_master_id, status ")
           .append("    FROM trade_product_supplier_mapping ")
           .append(") tps ON tps.product_master_id = inv.product_master_id ")
           .append("LEFT JOIN ( ")
           .append("    SELECT product_id, ")
           .append("           COUNT(member_id) AS member_count, ")
           .append("           MAX(financial_year_id) AS max_financial_year_id ")
           .append("    FROM trade_product_shg_member_mapping ")
           .append("    GROUP BY product_id ")
           .append(") tpsm_counts ON tpsm_counts.product_id = pm.id ")
           .append("WHERE 1=1 ");

        // ---------- COMP QUERY ----------
        if (compQuery != null && !compQuery.isEmpty()) {
            sql.append(compQuery);
        }

        // ---------- FILTERS ----------
        if (shgName != null && !shgName.trim().isEmpty()) {
            sql.append(" AND LOWER(shg.shg_group_name) LIKE :shgName ");
            params.addValue("shgName", "%" + shgName.toLowerCase() + "%");
        }

        if (status != null) {
            sql.append(" AND tps.status = :status ");
            params.addValue("status", status);
        }

        if (fyId != null) {
            sql.append(" AND tpsm_counts.max_financial_year_id = :fyId ");
            params.addValue("fyId", fyId);
        }

        if (memberType != null && !memberType.trim().isEmpty()) {
            sql.append(" AND (CASE ")
               .append("        WHEN tpsm_counts.member_count > 1 THEN 'Group' ")
               .append("        WHEN tpsm_counts.member_count <= 1 THEN 'Individual' ")
               .append("        ELSE NULL ")
               .append("     END) = :memberType ");
            params.addValue("memberType", memberType);
        }

        // ---------- PAGINATION ----------
        sql.append(" ORDER BY pm.id ")
           .append(" LIMIT :limit OFFSET :offset ");

        params.addValue("limit", pageable.getPageSize());
        params.addValue("offset", pageable.getOffset());

        List<ProductPublishedReportDTO> content = jdbcTemplate.query(
                sql.toString(),
                params,
                new BeanPropertyRowMapper<>(ProductPublishedReportDTO.class)
        );

        // ===================== COUNT QUERY (MATCHES MAIN QUERY EXACTLY) =====================
        StringBuilder countSql = new StringBuilder();

        countSql.append("SELECT COUNT(*) ")
                .append("FROM trade_product_master pm ")
                .append("LEFT JOIN trade_category tc ON tc.id = pm.category_id ")
                .append("LEFT JOIN tbl_inventory inv ON pm.id = inv.product_master_id ")
                .append("LEFT JOIN tbl_shg_registration_details shg ON shg.shg_group_code = inv.supplier_id ")
                .append("LEFT JOIN demography d_dist ON shg.district_id = d_dist.demographyid ")
                .append("LEFT JOIN demography d_blk ON shg.block_id = d_blk.demographyid ")
                .append("LEFT JOIN ( ")
                .append("    SELECT DISTINCT product_master_id, status ")
                .append("    FROM trade_product_supplier_mapping ")
                .append(") tps ON tps.product_master_id = inv.product_master_id ")
                .append("LEFT JOIN ( ")
                .append("    SELECT product_id, ")
                .append("           COUNT(member_id) AS member_count, ")
                .append("           MAX(financial_year_id) AS max_financial_year_id ")
                .append("    FROM trade_product_shg_member_mapping ")
                .append("    GROUP BY product_id ")
                .append(") tpsm_counts ON tpsm_counts.product_id = pm.id ")
                .append("WHERE 1=1 ");

        if (compQuery != null && !compQuery.isEmpty()) {
            countSql.append(compQuery);
        }

        if (shgName != null && !shgName.trim().isEmpty()) {
            countSql.append(" AND LOWER(shg.shg_group_name) LIKE :shgName ");
        }

        if (status != null) {
            countSql.append(" AND tps.status = :status ");
        }

        if (fyId != null) {
            countSql.append(" AND tpsm_counts.max_financial_year_id = :fyId ");
        }

        if (memberType != null && !memberType.trim().isEmpty()) {
            countSql.append(" AND (CASE ")
                    .append("        WHEN tpsm_counts.member_count > 1 THEN 'Group' ")
                    .append("        WHEN tpsm_counts.member_count <= 1 THEN 'Individual' ")
                    .append("        ELSE NULL ")
                    .append("     END) = :memberType ");
        }

        long total = jdbcTemplate.queryForObject(countSql.toString(), params, Long.class);

        return new PageImpl<>(content, pageable, total);
    }

}
