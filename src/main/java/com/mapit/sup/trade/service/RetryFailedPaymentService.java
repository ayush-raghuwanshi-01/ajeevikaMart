package com.mapit.sup.trade.service;

import java.util.List;

import com.mapit.sup.trade.dto.CreateRetrySanctionOrderRequest;
import com.mapit.sup.trade.dto.CreateRetrySanctionOrderResponse;
import com.mapit.sup.trade.dto.FailedRetryPaymentDto;

public interface RetryFailedPaymentService {
    List<FailedRetryPaymentDto> getEligibleFailedPayments();
    CreateRetrySanctionOrderResponse createRetrySanctionOrder(CreateRetrySanctionOrderRequest request);
}
