package com.mapit.sup.trade.serviceimpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.mapit.sup.trade.dto.CategorySalesDTO;
import com.mapit.sup.trade.repository.ProductMasterRepository;
import com.mapit.sup.trade.service.SaleService;

@Service
public class SaleServiceImpl implements SaleService {

    @Autowired
    private ProductMasterRepository productMasterRepository;
    
    @Autowired
	private JdbcTemplate jdbcTemplate;

    //****************this method gives topcategories without user filter******************
 /*   @Override
    public List<CategorySalesDTO> getTopNCategories(String compQuery) {

        List<Object[]> rows = productMasterRepository.findTopCategoriesByTotalSalesNative();

        List<CategorySalesDTO> result = new ArrayList<>();

        for (Object[] row : rows) {
            String categoryName = (String) row[0];
            Long totalOrders = ((Number) row[1]).longValue();
            Double percentage = ((Number) row[2]).doubleValue();

            result.add(new CategorySalesDTO(categoryName, totalOrders, percentage));
        }

        // Optional: apply limit
//        if (limit > 0 && limit < result.size()) {
//            return result.subList(0, limit);
//        }

        return result;
    }
*/
   //************************top categoreies with user specific data****************** 
    @Override
    public List<CategorySalesDTO> getTopNCategories(String compQuery) {

        if (compQuery == null) compQuery = "";

        // Percentage denominator uses the same geo/warehouse scope + product/category joins
        // as the numerator so % values add up among countable items (orphan product_ids are data gaps).
        String scopedDenom =
                        " SELECT COUNT(*) FROM tbl_order_items o2 " +
                        " LEFT JOIN tbl_shg_registration_details shg2 " +
                        "   ON CAST(o2.seller_id AS CHAR) = shg2.shg_group_code " +
                        " LEFT JOIN demography d ON shg2.district_id = d.demographyid " +
                        " LEFT JOIN demography dm ON shg2.block_id = dm.demographyid " +
                        " JOIN trade_product_master pm2 ON o2.product_id = pm2.id " +
                        " JOIN trade_category c2 ON pm2.category_id = c2.id " +
                        " WHERE o2.item_status_id IN (2,6) " +
                        compQuery.replace(" o.", " o2.");

        String sql =
                        "SELECT c.name AS category_name, " +
                        "c.name_hindi AS category_name_hindi, " +
                        "COUNT(o.order_item_id) AS total_orders, " +
                        "ROUND((COUNT(o.order_item_id) * 100.0 / NULLIF((" +
                        scopedDenom +
                        "), 0)), 2) AS percentage " +
                        "FROM tbl_order_items o " +
                        "LEFT JOIN tbl_shg_registration_details shg " +
                        "  ON CAST(o.seller_id AS CHAR) = shg.shg_group_code " +
                        "LEFT JOIN demography d ON shg.district_id = d.demographyid " +
                        "LEFT JOIN demography dm ON shg.block_id = dm.demographyid " +
                        "JOIN trade_product_master pm ON o.product_id = pm.id " +
                        "JOIN trade_category c ON pm.category_id = c.id " +
                        "WHERE o.item_status_id IN (2,6) " +
                        compQuery + " " +
                        "GROUP BY c.name, c.name_hindi " +
                        "ORDER BY total_orders DESC";


        List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql);
        if (rows == null) rows = new ArrayList<>();

        List<CategorySalesDTO> result = new ArrayList<>();
        for (Map<String, Object> row : rows) {
            String categoryName = (String) row.get("category_name");
            String categoryNameHindi = (String) row.get("category_name_hindi");
            Long totalOrders = row.get("total_orders") != null ? ((Number) row.get("total_orders")).longValue() : 0L;
            Double percentage = row.get("percentage") != null ? ((Number) row.get("percentage")).doubleValue() : 0.0;

            CategorySalesDTO dto = new CategorySalesDTO(categoryName, totalOrders, percentage);
            dto.setCategoryNameHindi(categoryNameHindi);
            result.add(dto);
        }

        return result;
    }


	@Override
	public List<CategorySalesDTO> getSHGTopNCategories(Long sHGCODE) {
		  List<Object[]> rows = productMasterRepository.findShgTopCategoriesByTotalSalesNative(sHGCODE);

	        List<CategorySalesDTO> result = new ArrayList<>();

	        for (Object[] row : rows) {
	            String categoryName = (String) row[0];
	            String categoryNameHindi = row.length > 3 ? (String) row[1] : null;
	            Long totalOrders = ((Number) row[row.length > 3 ? 2 : 1]).longValue();
	            Double percentage = ((Number) row[row.length > 3 ? 3 : 2]).doubleValue();

	            CategorySalesDTO dto = new CategorySalesDTO(categoryName, totalOrders, percentage);
	            dto.setCategoryNameHindi(categoryNameHindi);
	            result.add(dto);
	        }



	        return result;
	}
}