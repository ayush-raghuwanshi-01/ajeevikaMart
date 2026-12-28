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

import com.mapit.sup.trade.dto.OrderSummaryReportDTO;

@Repository
public class OrderSummaryReportRepository {

    @Autowired
    private NamedParameterJdbcTemplate jdbcTemplate;

    public Page<OrderSummaryReportDTO> fetchOrderSummaryReport(
            Integer orderStatus,
            Integer orderId,
            String search,
            Integer fyId,
            Pageable pageable,
            String compQuery
    ) {

        StringBuilder sql = new StringBuilder();

        sql.append(" SELECT ");
        sql.append(" ordit.order_item_id AS orderItemId, ");//1
        sql.append(" ord.order_id AS orderId, "); //2
        sql.append("   ord.order_number AS orderNumber, ");
        sql.append("   ord.order_date AS orderDate, ");
        // sql.append("   (SELECT usr.name FROM users usr WHERE usr.id = ord.user_id) AS customerName, ");
        sql.append(" usr.name AS customerName, ");
        sql.append("   0 AS district, ");
        //  sql.append("   (SELECT tpm.product_name FROM trade_product_master tpm WHERE tpm.id = ordit.product_id) AS productName, ");
        sql.append("   tpm.product_name AS productName, ");
        sql.append("   tpm.hindi_name AS hindiName, ");
        sql.append("   ordit.quantity AS quantity, ");
        sql.append("   ordit.total_price AS itemAmount, ");//3
        sql.append("   ord.payment_method_id AS paymentMode, ");//4
        sql.append("   mois.status_name AS itemStatus, ");//5
        sql.append("   'unknown' AS refundStatus, ");
        sql.append("   mcr.reason_text AS cancelledReasonreturnReason, ");
        sql.append("   oic.other_reason_text AS otherReason ");//6
        sql.append(" FROM tbl_orders ord ");
        sql.append(" JOIN tbl_order_items ordit ON ord.order_id = ordit.order_id ");
        sql.append(" LEFT JOIN tbl_shg_registration_details sr ON CAST(ordit.seller_id AS CHAR)=sr.shg_group_code");
        sql.append(" LEFT JOIN demography d_dist ON sr.district_id = d_dist.demographyid");
        sql.append(" LEFT JOIN demography d_blk ON sr.block_id = d_blk.demographyid");
        sql.append(" LEFT JOIN mst_order_item_status mois ON ordit.item_status_id = mois.status_id ");
        sql.append(" LEFT JOIN tbl_order_item_cancellation oic ON ordit.order_item_id = oic.order_item_id ");
        sql.append( "LEFT JOIN mst_cancellation_reason mcr ON oic.mst_cancellation_reason_id = mcr.reason_id");
        sql.append(" LEFT JOIN users usr On usr.id = ord.user_id");
        sql.append(" LEFT JOIN trade_product_master tpm ON tpm.id = ordit.product_id ");
        sql.append(" WHERE 1=1 ");

        if (compQuery != null && !compQuery.isEmpty()) {
            sql.append(compQuery);
        }

        MapSqlParameterSource params = new MapSqlParameterSource();

        if (orderStatus != null) {
            sql.append(" AND ord.order_status_id = :orderStatus ");
            params.addValue("orderStatus", orderStatus);
        }

        if (orderId != null) {
            sql.append(" AND ord.order_id = :orderId ");
            params.addValue("orderId", orderId);
        }

        if (search != null && !search.trim().isEmpty()) {
            sql.append(" AND ( ");
            sql.append(" ord.order_number LIKE :search ");
            sql.append(" OR usr.name LIKE :search ");
            sql.append(" OR tpm.product_name LIKE :search ");
            sql.append(" OR mois.status_name LIKE :search ");
            sql.append(" OR CASE ");
            sql.append("      WHEN ord.payment_method_id = 1 THEN 'COD' ");
            sql.append("      WHEN ord.payment_method_id = 2 THEN 'Online' ");
            sql.append("      ELSE '' ");
            sql.append("   END LIKE :search ");
            sql.append(" ) ");

            params.addValue("search", "%" + search + "%");
        }

        if (fyId != null) {
            sql.append(" AND ord.financial_year_id = :fyId ");
            params.addValue("fyId", fyId);
        }

        // Pagination
        sql.append(" ORDER BY ord.order_date DESC ");
        sql.append(" LIMIT :limit OFFSET :offset ");

        params.addValue("limit", pageable.getPageSize());
        params.addValue("offset", pageable.getOffset());

        List<OrderSummaryReportDTO> content = jdbcTemplate.query(
                sql.toString(),
                params,
                new BeanPropertyRowMapper<>(OrderSummaryReportDTO.class)
        );

        // Count Query
        StringBuilder countSql = new StringBuilder();
        countSql.append(" SELECT COUNT(*) ");
        countSql.append(" FROM tbl_orders ord ");
        countSql.append(" JOIN tbl_order_items ordit ON ord.order_id = ordit.order_id ");
        countSql.append(" LEFT JOIN tbl_shg_registration_details sr ON CAST(ordit.seller_id AS CHAR)=sr.shg_group_code");
        countSql.append(" LEFT JOIN demography d_blk ON sr.block_id = d_blk.demographyid");
        countSql.append(" LEFT JOIN demography d_dist ON sr.district_id = d_dist.demographyid");
        countSql.append(" LEFT JOIN mst_order_item_status mois ON ordit.item_status_id = mois.status_id ");
        countSql.append(" LEFT JOIN tbl_order_item_cancellation oic ON ordit.order_item_id = oic.order_item_id ");
        countSql.append(" LEFT JOIN users usr On usr.id = ord.user_id");
        countSql.append(" LEFT JOIN trade_product_master tpm ON tpm.id = ordit.product_id ");
        countSql.append(" WHERE 1=1 ");

        if (compQuery != null && !compQuery.isEmpty()) {
            countSql.append(compQuery);
        }


        if (orderStatus != null) {
            countSql.append(" AND ord.order_status_id = :orderStatus ");
        }
        if (orderId != null) {
            countSql.append(" AND ord.order_id = :orderId ");
        }
        if (search != null && !search.trim().isEmpty()) {
            countSql.append(" AND ( ");
            countSql.append(" ord.order_number LIKE :search ");
            countSql.append(" OR usr.name LIKE :search ");
            countSql.append(" OR tpm.product_name LIKE :search ");
            countSql.append(" OR mois.status_name LIKE :search ");
            countSql.append(" OR CASE ");
            countSql.append("      WHEN ord.payment_method_id = 1 THEN 'COD' ");
            countSql.append("      WHEN ord.payment_method_id = 2 THEN 'Online' ");
            countSql.append("      ELSE '' ");
            countSql.append("   END LIKE :search ");
            countSql.append(" ) ");
        }

        if (fyId != null) {
            countSql.append(" AND ord.financial_year_id = :fyId ");

        }

        System.err.println("Search Value: " + search);
        System.err.println("Final SQL: " + sql.toString());
        System.err.println("Params: " + params.getValues());

        Long total = jdbcTemplate.queryForObject(countSql.toString(), params, Long.class);

        return new PageImpl<>(content, pageable, total);
    }

}
