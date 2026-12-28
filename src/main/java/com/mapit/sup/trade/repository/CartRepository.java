package com.mapit.sup.trade.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mapit.sup.trade.bean.CartBeanDto;
import com.mapit.sup.trade.entity.CartEntity;

/**
 * 
 * @author Manoj Sethiya
 */
@Repository
public interface CartRepository extends JpaRepository<CartEntity, Long> {

	List<CartEntity> findByUserId(Long userId);

	CartBeanDto findByInventoryId(String inventoryId);
	
	//**************existing qty in cart***************
	@Query("SELECT c.quantity FROM CartEntity c WHERE c.inventoryId = :id") 
	Long findExistingQuantityById(@Param("id") Long Id);
	
	@Query("SELECT COALESCE(SUM(c.quantity),0) FROM CartEntity c WHERE c.inventoryId = :inventoryId AND c.userId = :userId")
	Long findExistingQuantityByInventoryAndCustomer(
	    @Param("inventoryId") Long inventoryId,
	    @Param("userId") Long userId
	);
	
	//***********************************************************


	CartEntity findByUserIdAndProductVariantId(Long userId, Long id);

	List<CartEntity> findAllByUserId(Long userId);

	void deleteById(Long cartId);

	Optional<CartEntity> findById(Long cartId);

	CartEntity findByIdAndInventoryId(Long cartId, Long inventoryId);

	void deleteByUserId(Long userId);

	void deleteAllByUserId(Long userId);

	void deleteByUserIdAndProductVariantId(Long userId, Long productVariantId);

	CartEntity findByUserIdAndInventoryId(Long userId, Long id);

	void deleteByUserIdAndInventoryId(Long userId, Long inventoryId);

}
