package com.mapit.sup.trade.dao.impl;

import java.math.BigInteger;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;

import org.springframework.stereotype.Repository;

import com.mapit.sup.trade.dao.InventoryDao;

@Repository
public class InventoryDaoImpl implements InventoryDao {

    @PersistenceContext
    private EntityManager em;

    @SuppressWarnings("unchecked")
    @Override
    public List<Object[]> fetchInventoryProducts(Long categoryId, List<Long> subCategoryIds,List<Long> productMasterIds ,int page, int size) {

        boolean hasSub = (subCategoryIds != null && !subCategoryIds.isEmpty());

        String sql =
            "SELECT " +
            "  i.id AS inventoryId, " +
            "  i.product_master_id AS productMasterId, " +
            "  pm.product_name AS productName, " +
            "  pm.hindi_name AS hindiName, " +
            "  i.category_id AS categoryId, " +
            "  c.name AS categoryName, " +
            "  c.name_hindi AS categoryNameHindi, " +
            "  i.sub_category_id AS subCategoryId, " +
            "  sc.name AS subCategoryName, " +
            "  sc.name_hindi AS subCategoryNameHindi, " +
            "  i.sale_price AS salePrice, " +
            "  (i.quantity_available) AS quantityAvailable, " +
            
    "  i.msp AS msp, " +
    "  i.mrp AS mrp, " +
    "  i.discount_amount AS discountAmount, " +
    "  i.gst_cgst_amount AS gstCgstAmount, " +
    "  i.gst_sgst_amount AS gstSgstAmount, " +
    "  i.gst_igst_amount AS gstIgstAmount, " +
    "  i.gst_total_amount AS gstTotalAmount, " +
   " i.discount_percent AS discountPercent,"+

            
            "  i.supplier_id AS supplierId, " +
            "  i.image_url_1 AS imageUrl1, " +
            "  i.image_url_2 AS imageUrl2, " +
            "  i.image_url_3 AS imageUrl3, " +
            "  i.image_url_4 AS imageUrl4, " +
            "  i.image_url_5 AS imageUrl5, " +
            "  shg.group_name AS shgGroupName, " +
            "  shg.district_name AS districtName, " +
            "  i.flipkart_product_link AS flipkartProductLink, " +
            "  i.amazon_product_link AS amazonProductLink, " +
            "  i.other_ecommerce_link AS otherEcommerceLink " +
            "FROM tbl_inventory i " +
            "LEFT JOIN trade_product_master pm ON pm.id = i.product_master_id " +
            "LEFT JOIN trade_category c ON c.id = i.category_id " +
            "LEFT JOIN trade_category sc ON sc.id = i.sub_category_id " +
            "LEFT JOIN srlm_shg_master shg ON shg.shg_group_code = i.supplier_id " +
            "WHERE i.is_enabled = 1 " +
            "  AND i.sale_price IS NOT NULL AND i.sale_price > 0 " +
            "  AND COALESCE(i.quantity_available, 0) > 0 ";

        if (productMasterIds != null && !productMasterIds.isEmpty()) {
            sql += " AND i.product_master_id IN (:productMasterIds) ";
        } else {
            sql += " AND (:categoryId IS NULL OR i.category_id = :categoryId) ";
            if (hasSub) {
                sql += " AND i.sub_category_id IN (:subCategoryIds) ";
            }
        }

        sql += " ORDER BY i.id DESC ";


        Query q = em.createNativeQuery(sql);

        if (productMasterIds != null  && !productMasterIds.isEmpty()) {
            q.setParameter("productMasterIds", productMasterIds);

        } else {
            q.setParameter("categoryId", categoryId);
            if (hasSub) {
                q.setParameter("subCategoryIds", subCategoryIds);
            }
        }


        q.setFirstResult(page * size);
        q.setMaxResults(size);

        return (List<Object[]>) q.getResultList();
    }

    @Override
    public long countInventoryProducts(Long categoryId, List<Long> subCategoryIds,List<Long> productMasterIds) {

        boolean hasSub = (subCategoryIds != null && !subCategoryIds.isEmpty());

        String sql =
            "SELECT COUNT(1) " +
            "FROM tbl_inventory i " +
            "WHERE i.is_enabled = 1 " +
            "  AND i.sale_price IS NOT NULL AND i.sale_price > 0 " +
            "  AND COALESCE(i.quantity_available, 0) > 0 ";


        if (productMasterIds != null && !productMasterIds.isEmpty()) {
            sql += " AND i.product_master_id IN (:productMasterIds) ";
        } else {
            sql += " AND (:categoryId IS NULL OR i.category_id = :categoryId) ";
            if (hasSub) {
                sql += " AND i.sub_category_id IN (:subCategoryIds) ";
            }
        }

        Query q = em.createNativeQuery(sql);

        if (productMasterIds != null  && !productMasterIds.isEmpty()) {
            q.setParameter("productMasterIds", productMasterIds);
        } else {
            q.setParameter("categoryId", categoryId);
            if (hasSub) {
                q.setParameter("subCategoryIds", subCategoryIds);
            }
        }


        Object result = q.getSingleResult();
        if (result instanceof BigInteger) return ((BigInteger) result).longValue();
        if (result instanceof Number) return ((Number) result).longValue();
        return Long.parseLong(String.valueOf(result));
    }
}
