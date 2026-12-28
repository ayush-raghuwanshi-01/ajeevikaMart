package com.mapit.sup.trade.service;



import java.util.List;

import com.mapit.sup.trade.dto.CreateSanctionOrderResponse;
import com.mapit.sup.trade.dto.ShgPaymentDetailsReportDto;

public interface ShgPaymentDetailsService {

    List<ShgPaymentDetailsReportDto> getShgPaymentDetailsReport(Long warehouseId);

    List<ShgPaymentDetailsReportDto> getShgPaymentDetailsByOrderItemId(List<Long> orderItemIds);

    CreateSanctionOrderResponse createSanctionOrder(List<Long> orderItemIds);
}
