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

import com.mapit.sup.trade.dto.ShgRegistrationReportDTO;

@Repository
public class ShgRegistrationReportRepository {

    @Autowired
    private NamedParameterJdbcTemplate jdbcTemplate;

    public Page<ShgRegistrationReportDTO> fetchShgRegistrationReport(
            Integer fyId,
            String shgName,
            Integer districtId,
            Integer blockId,
            String status,
            Pageable pageable,
            String compQuery //compquery
    ) {

        MapSqlParameterSource params = new MapSqlParameterSource();
        StringBuilder sql = new StringBuilder();

        sql.append(" SELECT ");
        sql.append("   sr.shg_group_code AS shgId, ");
        sql.append("   sr.shg_group_name AS shgName, ");
        sql.append("   d_dist.demography_name_eng AS district, ");
        sql.append("   d_blk.demography_name_eng AS block, ");
        //sql.append("   sr.registration_date AS registrationDate, ");
        sql.append(" DATE(sr.registration_date) AS registrationDate, ");
        sql.append("   sr.mobile_holder_name AS contactPerson, ");
        sql.append("   COALESCE(sr.mobile_no, sr.alt_mobile_no) AS mobileNumber, ");

        sql.append("   CASE ");
        sql.append("     WHEN sr.is_approved_by_block = 1 AND sr.is_approved_by_district = 1 AND sr.is_approved_by_state = 1 THEN 'Approved' ");
        sql.append("     WHEN sr.is_approved_by_block = 2 AND sr.is_approved_by_district = 0 AND sr.is_approved_by_state = 0 THEN 'Rejected by Block' ");
        sql.append("     WHEN sr.is_approved_by_block = 1 AND sr.is_approved_by_district = 2 AND sr.is_approved_by_state = 0 THEN 'Rejected by District' ");
        sql.append("     WHEN sr.is_approved_by_block = 1 AND sr.is_approved_by_district = 1 AND sr.is_approved_by_state = 2 THEN 'Rejected by State' ");
        sql.append("     WHEN sr.is_approved_by_block = 0 AND sr.is_approved_by_district = 0 AND sr.is_approved_by_state = 0 THEN 'Pending at Block' ");
        sql.append("     WHEN sr.is_approved_by_block = 1 AND sr.is_approved_by_district = 0 AND sr.is_approved_by_state = 0 THEN 'Pending at District' ");
        sql.append("     WHEN sr.is_approved_by_block = 1 AND sr.is_approved_by_district = 1 AND sr.is_approved_by_state = 0 THEN 'Pending at State' ");
        sql.append("   END AS status, ");

        sql.append("   sr.approved_by_state_date AS onboardingCompletionDate, ");
        sql.append("   COALESCE(prod.total_products_published, 0) AS totalProductPublished, ");
        sql.append("   COALESCE(ord.total_orders_received, 0) AS totalOrderReceived, ");
        sql.append("   COALESCE(ordi.total_revenue, 0) AS totalRevenue ");

        sql.append(" FROM tbl_shg_registration_details sr ");
        sql.append(" LEFT JOIN demography d_dist ON sr.district_id = d_dist.demographyid");
        sql.append(" LEFT JOIN demography d_blk ON sr.block_id = d_blk.demographyid");
        //sql.append(" LEFT JOIN (SELECT supplier_id, COUNT(*) AS total_products_published FROM trade_product_supplier_mapping GROUP BY supplier_id) prod ON prod.supplier_id = sr.shg_group_code ");
        sql.append(" LEFT JOIN (SELECT supplier_id, COUNT(*) AS total_products_published FROM trade_product_supplier_mapping WHERE status = '7' GROUP BY supplier_id) prod ON prod.supplier_id = sr.shg_group_code ");
        //sql.append(" LEFT JOIN (SELECT seller_id, COUNT(*) AS total_orders_received, SUM(total_price) AS total_revenue FROM tbl_order_items GROUP BY seller_id) ord ON ord.seller_id = sr.shg_group_code ");
        sql.append(" LEFT JOIN (SELECT seller_id, COUNT(*) AS total_orders_received FROM tbl_order_items where item_status_id in(2,6) GROUP BY seller_id) ord ON ord.seller_id = sr.shg_group_code ");
        sql.append(" LEFT JOIN (SELECT seller_id,  SUM(total_price) AS total_revenue FROM tbl_order_items where item_status_id in (2,6) GROUP BY seller_id) ordi ON ordi.seller_id = sr.shg_group_code ");
        sql.append(" WHERE 1=1 ");
       //****************************************************** 
        if (compQuery != null && !compQuery.isEmpty()) {
            sql.append(compQuery);
        }
      //*******************************************************
        if (fyId != null) {
            sql.append(" AND sr.fy_id = :fyId ");
            params.addValue("fyId", fyId);
        }
        if (shgName != null && !shgName.trim().isEmpty()) {
            sql.append(" AND LOWER(sr.shg_group_name) LIKE :shgName ");
            params.addValue("shgName", "%" + shgName.toLowerCase() + "%");
        }
        if (districtId != null) {
            sql.append(" AND sr.district_id = :districtId ");
            params.addValue("districtId", districtId);
        }
        if (blockId != null) {
            sql.append(" AND sr.block_id = :blockId ");
            params.addValue("blockId", blockId);
        }
        if (status != null && !"All".equalsIgnoreCase(status)) {
            sql.append(" AND ( ");
            sql.append("   (:status = 'Approved' AND sr.is_approved_by_block = 1 AND sr.is_approved_by_district = 1 AND sr.is_approved_by_state = 1) ");
            sql.append(" OR (:status = 'Pending at Block' AND sr.is_approved_by_block = 0 AND sr.is_approved_by_district = 0 AND sr.is_approved_by_state = 0) ");
            sql.append(" OR (:status = 'Pending at District' AND sr.is_approved_by_block = 1 AND sr.is_approved_by_district = 0 AND sr.is_approved_by_state = 0) ");
            sql.append(" OR (:status = 'Pending at State' AND sr.is_approved_by_block = 1 AND sr.is_approved_by_district = 1 AND sr.is_approved_by_state = 0) ");
            sql.append(" OR (:status = 'Rejected by Block' AND sr.is_approved_by_block = 2 AND sr.is_approved_by_district = 0 AND sr.is_approved_by_state = 0) ");
            sql.append(" OR (:status = 'Rejected by District' AND sr.is_approved_by_block = 1 AND sr.is_approved_by_district = 2 AND sr.is_approved_by_state = 0) ");
            sql.append(" OR (:status = 'Rejected by State' AND sr.is_approved_by_block = 1 AND sr.is_approved_by_district = 1 AND sr.is_approved_by_state = 2) ");
            sql.append(" ) ");
            params.addValue("status", status);
        }

        // --- PAGINATION ---
        sql.append(" ORDER BY sr.shg_group_code ");
        sql.append(" LIMIT :limit OFFSET :offset ");
        params.addValue("limit", pageable.getPageSize());
        params.addValue("offset", pageable.getOffset());

        List<ShgRegistrationReportDTO> content = jdbcTemplate.query(
                sql.toString(),
                params,
                new BeanPropertyRowMapper<>(ShgRegistrationReportDTO.class)
        );

        // --- total count ---
        //StringBuilder countSql = new StringBuilder("SELECT COUNT(*) FROM tbl_shg_registration_details sr WHERE 1=1 ");
        StringBuilder countSql = new StringBuilder();
        countSql.append("SELECT COUNT(*) FROM tbl_shg_registration_details sr ");
        countSql.append(" LEFT JOIN demography d_dist ON sr.district_id = d_dist.demographyid ");
        countSql.append(" LEFT JOIN demography d_blk ON sr.block_id = d_blk.demographyid ");
        //countSql.append(" LEFT JOIN (SELECT supplier_id, COUNT(*) AS total_products_published FROM trade_product_supplier_mapping GROUP BY supplier_id) prod ON prod.supplier_id = sr.shg_group_code ");
        countSql.append(" LEFT JOIN (SELECT supplier_id, COUNT(*) AS total_products_published FROM trade_product_supplier_mapping WHERE status = '7' GROUP BY supplier_id) prod ON prod.supplier_id = sr.shg_group_code ");
        countSql.append(" LEFT JOIN (SELECT seller_id, COUNT(*) AS total_orders_received, SUM(total_price) AS total_revenue FROM tbl_order_items where item_status_id in (2,6) GROUP BY seller_id) ord ON ord.seller_id = sr.shg_group_code ");
        countSql.append(" WHERE 1=1 ");
        
        //**************************************************
        if (compQuery != null && !compQuery.isEmpty()) {
            countSql.append(compQuery);
        }
        //**************************************************
        // add same filters as above for fyId, shgName, districtId, blockId, status
        if (fyId != null) countSql.append(" AND sr.fy_id = :fyId ");
        if (shgName != null && !shgName.trim().isEmpty()) countSql.append(" AND LOWER(sr.shg_group_name) LIKE :shgName ");
        if (districtId != null) countSql.append(" AND sr.district_id = :districtId ");
        if (blockId != null) countSql.append(" AND sr.block_id = :blockId ");
        if (status != null && !"All".equalsIgnoreCase(status)) {
            countSql.append(" AND ( ");
            countSql.append("   (:status = 'Approved' AND sr.is_approved_by_block = 1 AND sr.is_approved_by_district = 1 AND sr.is_approved_by_state = 1) ");
            countSql.append(" OR (:status = 'Pending at Block' AND sr.is_approved_by_block = 0 AND sr.is_approved_by_district = 0 AND sr.is_approved_by_state = 0) ");
            countSql.append(" OR (:status = 'Pending at District' AND sr.is_approved_by_block = 1 AND sr.is_approved_by_district = 0 AND sr.is_approved_by_state = 0) ");
            countSql.append(" OR (:status = 'Pending at State' AND sr.is_approved_by_block = 1 AND sr.is_approved_by_district = 1 AND sr.is_approved_by_state = 0) ");
            countSql.append(" OR (:status = 'Rejected by Block' AND sr.is_approved_by_block = 2 AND sr.is_approved_by_district = 0 AND sr.is_approved_by_state = 0) ");
            countSql.append(" OR (:status = 'Rejected by District' AND sr.is_approved_by_block = 1 AND sr.is_approved_by_district = 2 AND sr.is_approved_by_state = 0) ");
            countSql.append(" OR (:status = 'Rejected by State' AND sr.is_approved_by_block = 1 AND sr.is_approved_by_district = 1 AND sr.is_approved_by_state = 2) ");
            countSql.append(" ) ");
        }

        long total = jdbcTemplate.queryForObject(countSql.toString(), params, Long.class);

        return new PageImpl<>(content, pageable, total);
    }
}
