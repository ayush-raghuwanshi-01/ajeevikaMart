package com.mapit.sup.trade.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.mapit.sup.trade.dto.PaymentCollectionDTO;

public interface PaymentCollectionService {
	 public Page<PaymentCollectionDTO> getPaymentCollectionReport(
			    String search,
	            String financialYear,
	            Pageable pageable,
	            String compQuery
	    );

}
