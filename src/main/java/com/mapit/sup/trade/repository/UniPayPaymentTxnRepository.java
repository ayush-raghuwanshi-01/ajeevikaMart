package com.mapit.sup.trade.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.mapit.sup.trade.entity.UniPayPaymentTxn;

public interface UniPayPaymentTxnRepository extends JpaRepository<UniPayPaymentTxn, Long> {
	 boolean existsByApplicationRefNumber(String appRef);
}