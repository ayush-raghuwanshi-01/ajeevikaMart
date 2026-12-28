package com.mapit.sup.trade.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.mapit.sup.trade.dto.PaymentDisbursementReportDto;

public interface PaymentDisbursementService {

    Page<PaymentDisbursementReportDto> getPaymentDisbursementReport(
            String search,
            Long districtId,
            Long blockId,
            String financialYear,
            Pageable pageable,
            String compQuery
    );
}