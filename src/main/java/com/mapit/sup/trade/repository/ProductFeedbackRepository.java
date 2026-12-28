package com.mapit.sup.trade.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mapit.sup.trade.entity.ProductFeedback;

@Repository
public interface ProductFeedbackRepository 
        extends JpaRepository<ProductFeedback, Long> {
	
	
	Optional<ProductFeedback> findByUser_IdAndOrderItem_OrderItemId(Long userId, Long orderItemId);

    List<ProductFeedback> findByInventory_Id(Long productId);
    
    //List<ProductFeedback> findByProductId(Long productId);
    

    // Custom query to get feedback by product_master_id from inventory
    @Query("SELECT pf FROM ProductFeedback pf WHERE pf.inventory.productMasterId = :productMasterId")
    List<ProductFeedback> findByProductMasterId(@Param("productMasterId") Long productMasterId);
    
    @Query("SELECT pf.inventory.id as inventoryId, " +
    	       "COALESCE(AVG(pf.rating),0), COUNT(pf.id) " +
    	       "FROM ProductFeedback pf " +
    	       "WHERE pf.inventory.id IN :inventoryIds " +
    	       "GROUP BY pf.inventory.id")
    	List<Object[]> findRatingsByInventoryIds(@Param("inventoryIds") List<Long> inventoryIds);


    	@Query("SELECT COALESCE(AVG(pf.rating),0), COUNT(pf.id) " +
    		       "FROM ProductFeedback pf " +
    		       "WHERE pf.inventory.id = :inventoryId")
    		List<Object[]> findRatingByInventoryId(@Param("inventoryId") Long inventoryId);

    	
    

}
