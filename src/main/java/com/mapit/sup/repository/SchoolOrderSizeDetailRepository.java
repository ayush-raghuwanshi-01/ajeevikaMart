package com.mapit.sup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mapit.sup.entity.SchoolOrderSizeDetail;

public interface SchoolOrderSizeDetailRepository extends JpaRepository<SchoolOrderSizeDetail, Long> {
	List<SchoolOrderSizeDetail> findByOrderId(String orderId);

}
