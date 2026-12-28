package com.mapit.sup.trade.dto;

import java.math.BigDecimal;

public class OrderDetailDTO {
	private Integer sNo;
    private String orderNumber;
    private BigDecimal amount; 
    private String reason;    

    // Constructor for Total Orders (Status 2)
    public OrderDetailDTO(Long sNo, String orderNumber, BigDecimal amount) {
        this.sNo = sNo.intValue();
        this.orderNumber = orderNumber;
        this.amount = amount;
    }

    // Constructor for Cancelled/Returned Orders (Status 6 or 7)
    public OrderDetailDTO(Long sNo, String orderNumber, BigDecimal amount, String reason) {
        this.sNo = sNo.intValue();
        this.orderNumber = orderNumber;
        this.amount = amount;
        this.reason = reason;
    }
    
    // Standard Getters and Setters...

    public Integer getsNo() {
        return sNo;
    }

    public void setsNo(Integer sNo) {
        this.sNo = sNo;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
