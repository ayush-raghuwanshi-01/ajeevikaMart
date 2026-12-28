package com.mapit.sup.trade.dto;

public class UnipaySyncStatusResponse {

    private boolean success;
    private Long sanctionOrderNumber;
    private String sanctionStatus;
    private int totalBeneficiaries;
    private int successCount;
    private int failedCount;
    private String message;
    private String rawStatusResponse;
    private String rawBeneficiaryResponse;

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public Long getSanctionOrderNumber() {
        return sanctionOrderNumber;
    }

    public void setSanctionOrderNumber(Long sanctionOrderNumber) {
        this.sanctionOrderNumber = sanctionOrderNumber;
    }

    public String getSanctionStatus() {
        return sanctionStatus;
    }

    public void setSanctionStatus(String sanctionStatus) {
        this.sanctionStatus = sanctionStatus;
    }

    public int getTotalBeneficiaries() {
        return totalBeneficiaries;
    }

    public void setTotalBeneficiaries(int totalBeneficiaries) {
        this.totalBeneficiaries = totalBeneficiaries;
    }

    public int getSuccessCount() {
        return successCount;
    }

    public void setSuccessCount(int successCount) {
        this.successCount = successCount;
    }

    public int getFailedCount() {
        return failedCount;
    }

    public void setFailedCount(int failedCount) {
        this.failedCount = failedCount;
    }

    public String getMessage() {
        return message;
    }

    public String getRawStatusResponse() {
        return rawStatusResponse;
    }

    public void setRawStatusResponse(String rawStatusResponse) {
        this.rawStatusResponse = rawStatusResponse;
    }

    public String getRawBeneficiaryResponse() {
        return rawBeneficiaryResponse;
    }

    public void setRawBeneficiaryResponse(String rawBeneficiaryResponse) {
        this.rawBeneficiaryResponse = rawBeneficiaryResponse;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
