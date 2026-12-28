package com.mapit.sup.trade.service;

import java.util.List;

import com.mapit.sup.trade.dto.CancellationReasonDTO;

public interface CancellationReasonService {
	 List<CancellationReasonDTO> getAllActiveReasons();
}
