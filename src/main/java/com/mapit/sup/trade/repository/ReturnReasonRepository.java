package com.mapit.sup.trade.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.mapit.sup.trade.dto.ReturnReasonDTO;
import com.mapit.sup.trade.entity.ReturnReason;

@Repository
public interface ReturnReasonRepository extends JpaRepository<ReturnReason, Long> {

	@Query(value =
	        "SELECT new com.mapit.sup.trade.dto.ReturnReasonDTO(" +
	        "r.reasonId, r.reasonText, r.isOther) " +
	        "FROM ReturnReason r " +
	        "WHERE r.isActive = true " +
	        "ORDER BY r.displayOrder ASC")
	List<ReturnReasonDTO> findAllActiveReasons();

}
