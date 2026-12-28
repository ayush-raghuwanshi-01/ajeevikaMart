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

import com.mapit.sup.trade.dto.PaymentCollectionDTO;



@Repository
public class PaymentCollectionRepository {


	
	
	    @Autowired
	    private NamedParameterJdbcTemplate jdbcTemplate;

	    public Page<PaymentCollectionDTO> fetchPaymentCollectionReport(
	    		String search,           
	            String financialYear,
	            Pageable pageable,
	            String compQuery
	    ) {

	        MapSqlParameterSource params = new MapSqlParameterSource();

	        StringBuilder sql = new StringBuilder();

	        sql.append(" SELECT ");

	        // Order Details
	        sql.append("   pr.order_id AS orderId, ");
	        sql.append("   pr.order_number AS orderNumber, ");
	        sql.append("   pr.created_on AS orderDate, ");
	        sql.append("   pr.amount AS orderAmount, ");
	        sql.append("   pr.financial_year AS financialYear, ");

	        // Customer Details
	        sql.append("   pr.customer_name AS customerName, ");
	        sql.append("   pr.mobile AS customerMobile, ");
	        sql.append("   pr.email AS customerEmail, ");

	        // Payment Details
	        sql.append("   pr.response_status AS paymentStatus, ");
	        sql.append("   MAX(pt.payment_mode) AS paymentMode, ");
	        sql.append("   MAX(pt.id) AS paymentTransactionId, ");

	        // SHG
//	        sql.append("   pr.society_code AS shgCode, ");
	        sql.append("   GROUP_CONCAT(DISTINCT oi.seller_id ");
	        sql.append("       ORDER BY oi.seller_id SEPARATOR ', ') AS shgCode, ");

	        sql.append("   GROUP_CONCAT(DISTINCT shg.group_name ");
	        sql.append("       ORDER BY shg.group_name SEPARATOR ', ') AS shgName, ");

	        // Products
	        sql.append("   GROUP_CONCAT(DISTINCT oi.product_name ");
	        sql.append("       ORDER BY oi.product_name SEPARATOR ', ') AS productName, ");
	        sql.append("   ( ");
	        sql.append("     SELECT GROUP_CONCAT( ");
	        sql.append("              IFNULL(NULLIF(TRIM(pmh.hindi_name), ''), names.product_name) ");
	        sql.append("              ORDER BY names.product_name SEPARATOR ', ') ");
	        sql.append("     FROM ( ");
	        sql.append("       SELECT oi2.product_name AS product_name, MIN(oi2.product_id) AS product_id ");
	        sql.append("       FROM tbl_order_items oi2 ");
	        sql.append("       WHERE oi2.order_id = pr.order_id ");
	        sql.append("       GROUP BY oi2.product_name ");
	        sql.append("     ) names ");
	        sql.append("     LEFT JOIN trade_product_master pmh ON pmh.id = names.product_id ");
	        sql.append("   ) AS hindiName, ");

	        sql.append("   GROUP_CONCAT(oi.quantity ");
	        sql.append("       ORDER BY oi.product_name SEPARATOR ', ') AS productQuantity, ");

	        // Warehouse
	        sql.append("   GROUP_CONCAT(DISTINCT oi.warehouse_id ");
	        sql.append("       ORDER BY oi.warehouse_id SEPARATOR ', ') AS warehouseId, ");

	        sql.append("   GROUP_CONCAT(DISTINCT wh.name ");
	        sql.append("       ORDER BY wh.name SEPARATOR ', ') AS warehouseName, ");
	        sql.append("   ( ");
	        sql.append("     SELECT GROUP_CONCAT( ");
	        sql.append("              IFNULL(NULLIF(TRIM(off2.office_name_hi), ''), warehouses.name) ");
	        sql.append("              ORDER BY warehouses.name SEPARATOR ', ') ");
	        sql.append("     FROM ( ");
	        sql.append("       SELECT whx.name AS name, MIN(whx.office_id) AS office_id ");
	        sql.append("       FROM tbl_order_items oix ");
	        sql.append("       LEFT JOIN tbl_warehouse whx ON whx.id = oix.warehouse_id ");
	        sql.append("       WHERE oix.order_id = pr.order_id AND whx.name IS NOT NULL ");
	        sql.append("       GROUP BY whx.name ");
	        sql.append("     ) warehouses ");
	        sql.append("     LEFT JOIN mst_office off2 ON off2.office_id = warehouses.office_id ");
	        sql.append("   ) AS warehouseNameHindi ");

	        // Tables
	        sql.append(" FROM tbl_unipay_payment_request pr ");

	        sql.append(" LEFT JOIN tbl_unipay_payment_txn pt ");
	        sql.append("   ON pt.request_id = pr.id ");

	        sql.append(" LEFT JOIN tbl_orders o ");
	        sql.append("   ON o.order_id = pr.order_id ");

	        sql.append(" LEFT JOIN tbl_order_items oi ");
	        sql.append("   ON oi.order_id = o.order_id ");
	        
	        sql.append(" LEFT JOIN srlm_shg_master shg ");
	        sql.append("   ON shg.shg_group_code = oi.seller_id ");

	        sql.append(" LEFT JOIN demography d_dist ");
	        sql.append("   ON shg.district_demography_id = d_dist.demographyid ");

	        sql.append(" LEFT JOIN demography d_blk ");
	        sql.append("   ON shg.block_demography_id = d_blk.demographyid ");

	        sql.append(" LEFT JOIN tbl_warehouse wh ");
	        sql.append("   ON wh.id = oi.warehouse_id ");

	        sql.append(" WHERE 1=1 ");

	        // compQuery
	        if (compQuery != null && !compQuery.isEmpty()) {
	            sql.append(compQuery);
	        }
        
	        
	        if (search != null && !search.trim().isEmpty()) {

	            sql.append(" AND ( ");
	            sql.append(" pr.order_number LIKE :search ");
	            sql.append(" OR oi.seller_id LIKE :search ");
	            sql.append(" OR pt.payment_mode LIKE :search ");
	            sql.append(" OR pr.response_status LIKE :search ");
	            sql.append(" ) ");

	            params.addValue(
	                    "search",
	                    "%" + search.trim() + "%"
	            );
	        }
	        if (financialYear != null && !financialYear.trim().isEmpty()) {

	            sql.append(" AND pr.financial_year = :financialYear ");

	            params.addValue(
	                    "financialYear",
	                    financialYear
	            );
	        }

	        // One row per order
	        sql.append(" GROUP BY ");
	        sql.append("   pr.order_id, ");
	        sql.append("   pr.order_number, ");
	        sql.append("   pr.created_on, ");
	        sql.append("   pr.amount, ");
	        sql.append("   pr.financial_year, ");
	        sql.append("   pr.customer_name, ");
	        sql.append("   pr.mobile, ");
	        sql.append("   pr.email, ");
	        sql.append("   pr.response_status, ");
	        sql.append("   pr.society_code ");
	        

	        // Pagination
	        sql.append(" ORDER BY pr.created_on DESC ");

	        sql.append(" LIMIT :limit OFFSET :offset ");

	        params.addValue("limit", pageable.getPageSize());
	        params.addValue("offset", pageable.getOffset());

	        List<PaymentCollectionDTO> content =
	                jdbcTemplate.query(
	                        sql.toString(),
	                        params,
	                        new BeanPropertyRowMapper<>(
	                                PaymentCollectionDTO.class
	                        )
	                );

	        // ================= COUNT QUERY =================

	        StringBuilder countSql = new StringBuilder();

	        countSql.append(" SELECT COUNT(DISTINCT pr.order_id) ");

	        countSql.append(" FROM tbl_unipay_payment_request pr ");

	        countSql.append(" LEFT JOIN tbl_unipay_payment_txn pt ");
	        countSql.append("   ON pt.request_id = pr.id ");

	        countSql.append(" LEFT JOIN tbl_orders o ");
	        countSql.append("   ON o.order_id = pr.order_id ");

	        countSql.append(" LEFT JOIN tbl_order_items oi ");
	        countSql.append("   ON oi.order_id = o.order_id ");
	        
	        countSql.append(" LEFT JOIN srlm_shg_master shg ");
	        countSql.append("   ON shg.shg_group_code = oi.seller_id ");

	        countSql.append(" LEFT JOIN demography d_dist ");
	        countSql.append("   ON shg.district_demography_id = d_dist.demographyid ");

	        countSql.append(" LEFT JOIN demography d_blk ");
	        countSql.append("   ON shg.block_demography_id = d_blk.demographyid ");

	        countSql.append(" LEFT JOIN tbl_warehouse wh ");
	        countSql.append("   ON wh.id = oi.warehouse_id ");

	        countSql.append(" WHERE 1=1 ");

	        if (compQuery != null && !compQuery.isEmpty()) {
	            countSql.append(compQuery);
	        }

	        
	        
	        if (search != null && !search.trim().isEmpty()) {

	            countSql.append(" AND ( ");
	            countSql.append(" pr.order_number LIKE :search ");
	            countSql.append(" OR oi.seller_id LIKE :search ");
	            countSql.append(" OR pt.payment_mode LIKE :search ");
	            countSql.append(" OR pr.response_status LIKE :search ");
	            countSql.append(" ) ");
	        }
	        if (financialYear != null && !financialYear.trim().isEmpty()) {

	            countSql.append(
	                    " AND pr.financial_year = :financialYear "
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