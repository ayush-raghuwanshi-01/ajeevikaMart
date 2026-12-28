package com.mapit.sup.trade.serviceimpl;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.mapit.sup.trade.dto.PaymentDisbursementReportDto;
import com.mapit.sup.trade.repository.PaymentDisbursementRepository;
import com.mapit.sup.trade.service.PaymentDisbursementService;

@Service
public class PaymentDisbursementServiceImpl implements PaymentDisbursementService {

    @Autowired
    private PaymentDisbursementRepository repository;

    @Override
    public Page<PaymentDisbursementReportDto> getPaymentDisbursementReport(
            String search,
            Long districtId,
            Long blockId,
            String financialYear,
            Pageable pageable,
            String compQuery
    ) {

        return repository.fetchPaymentDisbursementReport(
                search,
                districtId,
                blockId,
                financialYear,
                pageable,
                compQuery
        );
    }
}