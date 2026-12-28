package com.mapit.sup.trade.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mapit.sup.trade.entity.OrderItemStatus;

@Repository
public interface OrderItemStatusRepository extends JpaRepository<OrderItemStatus, Long> {
	// findById method is inherited from JpaRepository
	
	 OrderItemStatus findByStatusId(Long statusId);

	 OrderItemStatus findByStatusName(String string);
}
