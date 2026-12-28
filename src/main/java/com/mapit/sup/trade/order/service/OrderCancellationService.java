package com.mapit.sup.trade.order.service;

/**
 * 
     * @author Manoj Sethiya
 */
import com.mapit.sup.trade.order.dto.CancellationResponseDTO;
import com.mapit.sup.trade.order.dto.CreateOrderCancellationRequest;
import com.mapit.sup.trade.order.dto.PartialCancellationRequest;

public interface OrderCancellationService {

	CancellationResponseDTO cancelOrderItems(PartialCancellationRequest req);

	CancellationResponseDTO cancelFullOrder(CreateOrderCancellationRequest req);

}
