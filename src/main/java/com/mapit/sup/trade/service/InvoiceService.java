package com.mapit.sup.trade.service;

import java.math.BigDecimal;

import com.mapit.sup.trade.order.dto.InvoiceResponseDTO;

public interface InvoiceService {

	public InvoiceResponseDTO getInvoice(Long orderId); 
	
	public void createInvoice(String sOrderId, BigDecimal amount);
}
