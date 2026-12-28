package com.mapit.sup.trade.order.dto;

import java.math.BigDecimal;

/**
 * 
 * @author Manoj Sethiya
 */
public class InvoiceDto {

	private String orderId;
	private BigDecimal amount;

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

}
