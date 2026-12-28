package com.mapit.sup.trade.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mapit.sup.trade.entity.UnipayApiLog;

@Repository
public interface UnipayApiLogRepository extends JpaRepository<UnipayApiLog, Long> {
}
