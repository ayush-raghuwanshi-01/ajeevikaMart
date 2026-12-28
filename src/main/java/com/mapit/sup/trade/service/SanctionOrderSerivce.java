package com.mapit.sup.trade.service;

import java.util.List;

import com.mapit.sup.trade.dto.SanctionOrderDetailsDto;
import com.mapit.sup.trade.entity.SanctionOrderMemberDetail;

public interface SanctionOrderSerivce {
    List<SanctionOrderDetailsDto> getSanctionOrders();
    List<SanctionOrderMemberDetail> getSanctionOrderMemberDetailBySONumber(Long soNo);
}
