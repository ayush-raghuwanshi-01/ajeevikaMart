package com.mapit.sup.trade.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderCustomerReportDTO {

	 private String orderId;
	    private String customerName;
	    private String productName;
	    private String orderDate;
	    private String statusName;
	    private String paymentMethodId;
	    private String dispatchTime;
	    private String hoursDiff;
	    private String cancellationReason;
	    private String refundStatus;
	    private int returnedQty;
	    private String returnReason;
	    private String returnApprovalStatus;
	    private int numberOfOrders;
	    private double totalAmountSpent;
	    private int repeatPurchaseCount;
	    private double repeatPurchasePercentage;
	
}
