package com.mapit.sup.trade.repository;

import com.mapit.sup.trade.entity.Receipt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReceiptRepository extends JpaRepository<Receipt,Long> {


    @Query(
            value =
                    "SELECT " +
                            " tpsmm.product_id AS productId, " +
                            " ssm.member_name AS memberName " +
                            "FROM trade_product_shg_member_mapping tpsmm " +
                            "LEFT JOIN srlm_shg_member ssm " +
                            " ON tpsmm.member_id = ssm.shg_member_code " +
                            "WHERE tpsmm.product_id IN (:productIds)",
            nativeQuery = true
    )
    List<Object[]> findMembersByProductIds(
            @Param("productIds") List<Long> productIds
    );


//    @Query(
//            value =
//                    "SELECT " +
//                            " r.supplier_id AS shgCode, " +      // 0
//                            " shg.group_name AS shgName, " +          // 1
//                            " d_block.demography_name_eng AS blockName, " +          // 2
//                            " d_district.demography_name_eng AS districtName, " +       // 3
//                            " pm.product_name AS product_name, " +         // 4
//                            " cat.name AS category, " +                // 5
//                            " subcat.name AS subCategory, " +             // 6
//                            " w.name AS warehouse, " +                  // 7
//                            " u.name AS unit, " +                  // 8
//                            " r.mrp AS itemRate, " +          // 9
//                            " r.received_qty as receivedQty, " +          // 10
//                            "  r.product_mapping_id  As productMappingId," +//11
//                            " r.gst_sgst_percent AS sgst," + //12
//                            " r.gst_cgst_percent AS cgst," +//13
//                            " r.hsn_code AS hscCode," + //14
//                            " r.receipt_no AS  receiptNo, " + // 15
//                            " r.item_amount AS itemAmount, " + // 16
//                            " r.total_amount AS totalAmount," + //17
//                            " r.created_date AS dateReceived, " +  // 18
//                            " r.warehouse_id AS warehouseId " + //19
//                            "FROM trade_receipt r " +
//                            "LEFT JOIN trade_product_master pm ON r.product_master_id = pm.id " +
//                            "LEFT JOIN trade_category cat ON r.category_id = cat.id " +
//                            "LEFT JOIN trade_category subcat ON r.sub_category_id = subcat.id " +
//                            "LEFT JOIN tbl_warehouse w ON r.warehouse_id = w.id " +
//                            "LEFT JOIN trade_product_supplier_mapping tpsm ON tpsm.id = r.product_mapping_id " +
//                            "LEFT JOIN srlm_shg_master shg ON tpsm.supplier_id = shg.shg_group_code " +
//                            "LEFT JOIN trade_mst_unit u ON r.uom_id = u.id" +
//                            " " +
//                            "LEFT JOIN demography d_state ON shg.state_demography_id = d_state.demographyid " +
//                            "LEFT JOIN demography d_district ON shg.district_demography_id = d_district.demographyid " +
//                            "LEFT JOIN demography d_block ON shg.block_demography_id = d_block.demographyid " +
//                            "LEFT JOIN demography d_local ON shg.localbody_demography_id = d_local.demographyid " +
//                            "WHERE (:isWarehouseUser = false OR r.warehouse_id = :warehouseId) " +
//                            "ORDER BY r.created_date DESC ",
//            nativeQuery = true
//    )
//    List<Object[]> getAllReceiptReport(
//            @Param("warehouseId")Long warehouseId , @Param("isWarehouseUser")Boolean isWarehouseUser
//    );

    @Query(value =
            "SELECT " +
                    " r.supplier_id AS shgCode, " + //0
                    " shg.group_name AS shgName, " +
                    " d_block.demography_name_eng AS blockName, " +
                    " d_district.demography_name_eng AS districtName, " +
                    " pm.product_name AS product_name, " +
                    " cat.name AS category, " +
                    " subcat.name AS subCategory, " +
                    " w.name AS warehouse, " +
                    " u.name AS unit, " +
                    " r.mrp AS itemRate, " +
                    " r.received_qty AS receivedQty, " +
                    " r.product_mapping_id AS productMappingId, " +
                    " r.gst_sgst_percent AS sgst, " +
                    " r.gst_cgst_percent AS cgst, " +
                    " r.hsn_code AS hscCode, " +
                    " r.receipt_no AS receiptNo, " +
                    " r.item_amount AS itemAmount, " +
                    " r.total_amount AS totalAmount, " +
                    " r.created_date AS dateReceived, " +
                    " r.warehouse_id AS warehouseId, " + //19
                    " r.product_mapping_id AS productSupplierMappingId ," + //20
                    " srd.gst_no AS gstNo, " +
                    " pm.hindi_name AS productNameHindi, " +
                    " cat.name_hindi AS categoryNameHindi, " +
                    " subcat.name_hindi AS subCategoryNameHindi, " +
                    " offc.office_name_hi AS warehouseNameHindi " +

                    "FROM trade_receipt r " +

                    "INNER JOIN ( " +
                    "   SELECT product_mapping_id, MAX(created_date) AS max_date " +
                    "   FROM trade_receipt " +
                    "   GROUP BY product_mapping_id " +  //psmId
                    ") latest " +
                    "ON r.product_mapping_id = latest.product_mapping_id " +
                    "AND r.created_date = latest.max_date " +

                    "LEFT JOIN trade_product_master pm ON r.product_master_id = pm.id " +
                    "LEFT JOIN trade_category cat ON r.category_id = cat.id " +
                    "LEFT JOIN trade_category subcat ON r.sub_category_id = subcat.id " +
                    "LEFT JOIN tbl_warehouse w ON r.warehouse_id = w.id " +
                    "LEFT JOIN mst_office offc ON offc.office_id = w.office_id " +
                    "LEFT JOIN trade_product_supplier_mapping tpsm ON tpsm.id = r.product_mapping_id " +
                    "LEFT JOIN srlm_shg_master shg ON tpsm.supplier_id = shg.shg_group_code " +
                    "LEFT JOIN trade_mst_unit u ON r.uom_id = u.id " +
                    "LEFT JOIN demography d_state ON shg.state_demography_id = d_state.demographyid " +
                    "LEFT JOIN demography d_district ON shg.district_demography_id = d_district.demographyid " +
                    "LEFT JOIN demography d_block ON shg.block_demography_id = d_block.demographyid " +
                    "LEFT JOIN demography d_local ON shg.localbody_demography_id = d_local.demographyid " +
                    "LEFT JOIN tbl_shg_registration_details srd ON r.supplier_id = srd.shg_group_code " +
                    
                    "WHERE (:isWarehouseUser = false OR r.warehouse_id = :warehouseId) " +

                    "ORDER BY r.created_date DESC",
            nativeQuery = true
    )
    List<Object[]> getLatestReceiptReport(
            @Param("warehouseId")Long warehouseId , @Param("isWarehouseUser")Boolean isWarehouseUser
    );

    @Query(
            value =
                    "SELECT " +
                            " shg.shg_group_code AS shgCode, " +      // 0
                            " shg.group_name AS shgName, " +          // 1
                            " d_block.demography_name_eng AS blockName, " +          // 2
                            " d_district.demography_name_eng AS districtName, " +       // 3
                            " pm.product_name AS product_name, " +         // 4
                            " cat.name AS category, " +                // 5
                            " subcat.name AS subCategory, " +             // 6
                            " w.name AS warehouse, " +                  // 7
                            " u.name AS unit, " +                  // 8
                            " r.mrp AS itemRate, " +          // 9
                            " r.received_qty as receivedQty, " +          // 10
                            "  r.product_mapping_id  As productMappingId, " +//11
                            "  r.gst_sgst_percent AS sgst, " + //12
                            "  r.gst_cgst_percent AS cgst," + //13
                            "  r.hsn_code AS hsnCode ," +//14
                            "  r.receipt_no AS  receiptNo, " + // 15
                            " r.item_amount AS itemAmount, " + // 16
                            " r.total_amount AS totalAmount , " +  // 17
                            " r.created_date AS dateReceived, " +  // 18
                            " r.warehouse_id AS warehouseId, " + //19
                            " r.product_mapping_id AS productSupplierMappingId, " + //20
                            " srd.gst_no AS gstNo, " +
                            " pm.hindi_name AS productNameHindi, " +
                            " cat.name_hindi AS categoryNameHindi, " +
                            " subcat.name_hindi AS subCategoryNameHindi, " +
                    " offc.office_name_hi AS warehouseNameHindi " + // 21
                            
                            "FROM trade_receipt r " +
                            "LEFT JOIN trade_product_master pm ON r.product_master_id = pm.id " +
                            "LEFT JOIN trade_category cat ON r.category_id = cat.id " +
                            "LEFT JOIN trade_category subcat ON r.sub_category_id = subcat.id " +
                            "LEFT JOIN tbl_warehouse w ON r.warehouse_id = w.id " +
                            "LEFT JOIN mst_office offc ON offc.office_id = w.office_id " +
                            "LEFT JOIN trade_product_supplier_mapping tpsm ON tpsm.id = r.product_mapping_id " +
                            "LEFT JOIN srlm_shg_master shg ON tpsm.supplier_id = shg.shg_group_code " +
                            "LEFT JOIN trade_mst_unit u ON r.uom_id = u.id " +
                            " LEFT JOIN demography d_state ON shg.state_demography_id = d_state.demographyid " +
                            "LEFT JOIN demography d_district ON shg.district_demography_id = d_district.demographyid " +
                            "LEFT JOIN demography d_block ON shg.block_demography_id = d_block.demographyid " +
                            "LEFT JOIN demography d_local ON shg.localbody_demography_id = d_local.demographyid "+
                            "LEFT JOIN tbl_shg_registration_details srd ON r.supplier_id = srd.shg_group_code " +
                            " WHERE r.receipt_no = :receiptNo",

            nativeQuery = true
    )
    List<Object[]> getReceiptReportByReceiptNo(
            @Param("receiptNo") Long receiptNo
    );


        @Query(
            value =
                    "SELECT " +
                            " r.supplier_id AS shgCode, " +      // 0
                            " shg.group_name AS shgName, " +          // 1
                            " d_block.demography_name_eng AS blockName, " +          // 2
                            " d_district.demography_name_eng AS districtName, " +       // 3
                            " pm.product_name AS product_name, " +         // 4
                            " cat.name AS category, " +                // 5
                            " subcat.name AS subCategory, " +             // 6
                            " w.name AS warehouse, " +                  // 7
                            " u.name AS unit, " +                  // 8
                            " r.mrp AS itemRate, " +          // 9
                            " r.received_qty as receivedQty, " +          // 10
                            "  r.product_mapping_id  As productMappingId," +//11
                            " r.gst_sgst_percent AS sgst," + //12
                            " r.gst_cgst_percent AS cgst," +//13
                            " r.hsn_code AS hscCode," + //14
                            " r.receipt_no AS  receiptNo, " + // 15
                            " r.item_amount AS itemAmount, " + // 16
                            " r.total_amount AS totalAmount," + //17
                            " r.created_date AS dateReceived, " +  // 18
                            " r.warehouse_id AS warehouseId, " + //19
                            " r.product_mapping_id AS productSupplierMappingId ," + //20
                            " srd.gst_no AS gstNo, " +
                            " pm.hindi_name AS productNameHindi, " +
                            " cat.name_hindi AS categoryNameHindi, " +
                            " subcat.name_hindi AS subCategoryNameHindi, " +
                    " offc.office_name_hi AS warehouseNameHindi " + // 21
                            "FROM trade_receipt r " +
                            "LEFT JOIN trade_product_master pm ON r.product_master_id = pm.id " +
                            "LEFT JOIN trade_category cat ON r.category_id = cat.id " +
                            "LEFT JOIN trade_category subcat ON r.sub_category_id = subcat.id " +
                            "LEFT JOIN tbl_warehouse w ON r.warehouse_id = w.id " +
                            "LEFT JOIN mst_office offc ON offc.office_id = w.office_id " +
                            "LEFT JOIN trade_product_supplier_mapping tpsm ON tpsm.id = r.product_mapping_id " +
                            "LEFT JOIN srlm_shg_master shg ON tpsm.supplier_id = shg.shg_group_code " +
                            "LEFT JOIN trade_mst_unit u ON r.uom_id = u.id" +
                            " " +
                            "LEFT JOIN demography d_state ON shg.state_demography_id = d_state.demographyid " +
                            "LEFT JOIN demography d_district ON shg.district_demography_id = d_district.demographyid " +
                            "LEFT JOIN demography d_block ON shg.block_demography_id = d_block.demographyid " +
                            "LEFT JOIN demography d_local ON shg.localbody_demography_id = d_local.demographyid " +
                            "LEFT JOIN tbl_shg_registration_details srd ON r.supplier_id = srd.shg_group_code " +
                            "WHERE r.warehouse_id = :warehouseId AND r.product_mapping_id = :psmId " +
                            "ORDER BY r.created_date DESC ",
            nativeQuery = true
    )
    List<Object[]> getReceiptReportByPsmId(Long psmId, Long warehouseId);
}
