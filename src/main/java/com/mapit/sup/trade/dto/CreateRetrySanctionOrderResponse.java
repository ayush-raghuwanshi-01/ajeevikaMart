package com.mapit.sup.trade.dto;

import java.math.BigDecimal;

public class CreateRetrySanctionOrderResponse {
    private final Long originalSanctionOrderNumber;
    private final Long retrySanctionOrderNumber;
    private final Integer retrySequence;
    private final Integer beneficiaryCount;
    private final BigDecimal totalAmount;
    private final String status;
    private final String message;

    public CreateRetrySanctionOrderResponse(Long originalSanctionOrderNumber,
            Long retrySanctionOrderNumber, Integer retrySequence,
            Integer beneficiaryCount, BigDecimal totalAmount,
            String status, String message) {
        this.originalSanctionOrderNumber = originalSanctionOrderNumber;
        this.retrySanctionOrderNumber = retrySanctionOrderNumber;
        this.retrySequence = retrySequence;
        this.beneficiaryCount = beneficiaryCount;
        this.totalAmount = totalAmount;
        this.status = status;
        this.message = message;
    }

    public Long getOriginalSanctionOrderNumber() { return originalSanctionOrderNumber; }
    public Long getRetrySanctionOrderNumber() { return retrySanctionOrderNumber; }
    public Integer getRetrySequence() { return retrySequence; }
    public Integer getBeneficiaryCount() { return beneficiaryCount; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public String getStatus() { return status; }
    public String getMessage() { return message; }
}
