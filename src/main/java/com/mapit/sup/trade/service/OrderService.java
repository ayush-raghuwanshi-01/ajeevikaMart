package com.mapit.sup.trade.service;

import java.math.BigDecimal;
import java.util.List;

import com.mapit.sup.trade.dto.ConversionDTO;
import com.mapit.sup.trade.dto.OrderDetailDTO;
import com.mapit.sup.trade.dto.OrderRequestDTO;
import com.mapit.sup.trade.dto.OrderResponseDTO;
import com.mapit.sup.trade.dto.ShgDashboardSummaryCountsDto;
import com.mapit.sup.trade.entity.Order;
import com.mapit.sup.trade.entity.OrderItem;


public interface OrderService {
	OrderResponseDTO placeOrder(OrderRequestDTO request);

	OrderResponseDTO getOrder(Long orderId);

	//OrderItem updateOrderStatus(OrderItem orderItem);

	List<OrderResponseDTO> listOrdersByUser(Long userId);

	OrderResponseDTO updateOrderStatus(Long orderId, Long toStatusId, Long changedBy);

	void cancelOrder(Long orderId, String reason, Long cancelledBy);

    List<Order> getAllOrders();
    
    List<OrderItem> getAllOrderItems(Long warehouseId);

	OrderItem updateOrderItemStatus(OrderItem orderItem);


	// ********************rakesh code starts
	Long countTotalConfirmedOrder(Long CONFIRMED_ORDER_STATUS_ID);
	

	BigDecimal getTotalSaleAmount(Long cONFIRMED_ORDER_STATUS_ID1,Long cONFIRMED_ORDER_STATUS_ID2, String compQuery);

	List<Order> getConfirmOrders(Long cONFIRMED_ORDER_STATUS_ID);

	List<ConversionDTO> getConversionStats(String compQuery);

	List<OrderDetailDTO> getReturnedOrders(String compQuery);

	List<OrderDetailDTO> getCancelledOrders(String compQuery);

	List<OrderDetailDTO> getTotalOrders(String compQuery);

	ShgDashboardSummaryCountsDto getShgSpecificDashboardCounts();

//	BigDecimal getSHGTotalSaleAmount(Long cONFIRMED_ORDER_STATUS_ID, Long sHGCODE);
	BigDecimal getSHGTotalSaleAmount(Long sHGCODE);

	List<ConversionDTO> getSHGConversionStats(Long sHGCODE);

	List<OrderDetailDTO> getShgTotalOrders(Long sHGCODE);

	List<OrderDetailDTO> getShgReturnedOrders(Long sHGCODE);

	List<OrderDetailDTO> getShgCancelledOrders(Long sHGCODE);
	// **************************************v2***************************************************

	OrderItem updateOrderItemStatus(Long orderItemId, Long statusId, Long systemUserId);

	

}
