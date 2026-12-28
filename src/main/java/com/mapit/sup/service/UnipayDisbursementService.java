package com.mapit.sup.service;

import java.util.List;

import com.mapit.sup.trade.dto.PushSanctionOrderResponse;
import com.mapit.sup.trade.dto.UnipayBeneficiaryResponseDto;
import com.mapit.sup.trade.dto.UnipaySsoRedirectResponse;
import com.mapit.sup.trade.dto.UnipaySyncStatusResponse;

public interface UnipayDisbursementService {
    PushSanctionOrderResponse pushSanctionOrderToUnipay(Long sanctionOrderNumber, String pushedBy);
    UnipaySsoRedirectResponse buildUnipaySsoRedirectUrl(Long sanctionOrderNumber, String requestedBy);
    UnipaySyncStatusResponse syncSanctionOrderStatusFromUnipay(Long sanctionOrderNumber, String syncedBy);
    List<UnipayBeneficiaryResponseDto> getUnipayBeneficiaryResponse(Long sanctionOrderNumber, String requestedBy);
}
