package com.mapit.sup.trade.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.mapit.sup.trade.dto.PaymentCollectionDTO;
import com.mapit.sup.trade.repository.PaymentCollectionRepository;
import com.mapit.sup.trade.service.PaymentCollectionService;

@Service
public class PaymentCollectionServiceImpl implements PaymentCollectionService {
	
	   @Autowired
	    private PaymentCollectionRepository repository;

	    public Page<PaymentCollectionDTO> getPaymentCollectionReport(
	    		String search,
	            String financialYear,
	            Pageable pageable,
	            String compQuery
	    ) {

	        return repository.fetchPaymentCollectionReport(
//	                orderNumber,
//	                shgCode,
//	                paymentMode,
//	                status,
	        		search,
	                financialYear,
	                pageable,
	                compQuery
	        );
	    }

}
