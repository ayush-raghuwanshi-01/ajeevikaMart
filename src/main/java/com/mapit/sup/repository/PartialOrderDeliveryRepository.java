package com.mapit.sup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mapit.sup.entity.PartialOrderDelivery;

public interface PartialOrderDeliveryRepository extends JpaRepository<PartialOrderDelivery, Long>{

	List<PartialOrderDelivery> findByOrderId(String orderId);
}
