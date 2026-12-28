package com.mapit.sup.trade.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mapit.sup.trade.entity.OrderStatus;

/**
 * 
     * @author Manoj Sethiya
 */
@Repository
public interface OrderStatusRepository extends JpaRepository<OrderStatus, Long> {
	
	 Optional<OrderStatus> findByStatusId(Long statusId);

	 OrderStatus findByStatusName(String statusName);
}
