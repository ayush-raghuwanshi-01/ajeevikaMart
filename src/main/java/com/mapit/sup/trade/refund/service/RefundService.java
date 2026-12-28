package com.mapit.sup.trade.refund.service;

import java.util.List;

import com.mapit.sup.trade.refund.dto.RefundRequestDTO;
import com.mapit.sup.trade.refund.dto.RefundResponseDTO;

/**
 * 
     * @author Manoj Sethiya
 */
public interface RefundService {

	RefundResponseDTO initiateRefund(RefundRequestDTO request);

	List<RefundResponseDTO> getRefundsForOrder(Long orderId);

	List<RefundResponseDTO> getRefundsForCancellation(Long cancellationId);

	List<RefundResponseDTO> getPartialRefunds();

	List<RefundResponseDTO> getFullRefunds();

}
