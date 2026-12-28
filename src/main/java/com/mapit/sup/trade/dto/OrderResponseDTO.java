package com.mapit.sup.trade.dto;

import java.math.BigDecimal;
import java.util.List;

public class OrderResponseDTO {
	private Long orderId;
	private String orderNumber;
	private String orderDate;
	private Long orderStatusId;
	private BigDecimal totalAmount;
	private String message;
	private String orderStatusName;
	private String paymentMethodId;


	public String getPaymentMethodId() {
		return paymentMethodId;
	}

	public void setPaymentMethodId(String paymentMethodId) {
		this.paymentMethodId = paymentMethodId;
	}

	public String getOrderStatusName() {
		return orderStatusName;
	}

	public void setOrderStatusName(String orderStatusName) {
		this.orderStatusName = orderStatusName;
	}

	private List<OrderItemDTO> items;

	// Getters and setters
	public Long getOrderId() {
		return orderId;
	}

	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}

	public String getOrderNumber() {
		return orderNumber;
	}

	public void setOrderNumber(String orderNumber) {
		this.orderNumber = orderNumber;
	}

	public String getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(String orderDate) {
		this.orderDate = orderDate;
	}

	public Long getOrderStatusId() {
		return orderStatusId;
	}

	public void setOrderStatusId(Long orderStatusId) {
		this.orderStatusId = orderStatusId;
	}

	public BigDecimal getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public List<OrderItemDTO> getItems() {
		return items;
	}

	public void setItems(List<OrderItemDTO> items) {
		this.items = items;
	}

	@Override
	public String toString() {
		return "OrderResponseDTO [orderId=" + orderId + ", orderNumber=" + orderNumber + ", orderDate=" + orderDate
				+ ", orderStatusId=" + orderStatusId + ", totalAmount=" + totalAmount + ", message=" + message
				+ ", items=" + items + "]";
	}
}
