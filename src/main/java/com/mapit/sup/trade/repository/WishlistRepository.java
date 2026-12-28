package com.mapit.sup.trade.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mapit.sup.trade.entity.WishlistEntity;

public interface WishlistRepository extends JpaRepository<WishlistEntity, Long> {

	List<WishlistEntity> findByUserIdOrderByIdDesc(Long userId);

	Optional<WishlistEntity> findByUserIdAndInventoryId(Long userId, Long inventoryId);

	void deleteByUserIdAndInventoryId(Long userId, Long inventoryId);

	@Query("SELECT w.inventoryId FROM WishlistEntity w WHERE w.userId = :userId")
	List<Long> findInventoryIdsByUserId(@Param("userId") Long userId);
}
