package com.mapit.sup.trade.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.mapit.sup.trade.dto.OrderSummaryReportDTO;
import com.mapit.sup.trade.repository.OrderSummaryReportRepository;

@Service
public class OrderSummaryReportService {
	
	 @Autowired
	    private OrderSummaryReportRepository repository;

	    public Page<OrderSummaryReportDTO> getOrderSummaryReport(
	            Integer orderStatus,
	            Integer orderId,
	            String search,
	            Integer fyId ,
	            Pageable pageable,
	            String compQuery
	    ) {
	        return repository.fetchOrderSummaryReport(orderStatus, orderId, search, fyId,pageable ,compQuery);
	    }

}
