package com.mapit.sup.trade.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UnipayBeneficiaryResponseDto {

    @JsonProperty("SanctionOrderNo")
    private String sanctionOrderNo;

    @JsonProperty("Portal_ReferenceNo")
    private String portalReferenceNo;

    @JsonProperty("UniPayReferenceNo")
    private String uniPayReferenceNo;

    @JsonProperty("Payment_Receiver_Name_En")
    private String paymentReceiverNameEn;

    @JsonProperty("BankTransactionNo")
    private String bankTransactionNo;

    @JsonProperty("CR_Account")
    private String crAccount;

    @JsonProperty("CR_IFSC")
    private String crIfsc;

    @JsonProperty("PaymentStatusID")
    private Integer paymentStatusId;

    @JsonProperty("IsPaymentFailed")
    private Integer isPaymentFailed;

    @JsonProperty("ResponseDate")
    private String responseDate;

    @JsonProperty("FailureReason")
    private String failureReason;

    public String getSanctionOrderNo() {
        return sanctionOrderNo;
    }

    public void setSanctionOrderNo(String sanctionOrderNo) {
        this.sanctionOrderNo = sanctionOrderNo;
    }

    public String getPortalReferenceNo() {
        return portalReferenceNo;
    }

    public void setPortalReferenceNo(String portalReferenceNo) {
        this.portalReferenceNo = portalReferenceNo;
    }

    public String getUniPayReferenceNo() {
        return uniPayReferenceNo;
    }

    public void setUniPayReferenceNo(String uniPayReferenceNo) {
        this.uniPayReferenceNo = uniPayReferenceNo;
    }

    public String getPaymentReceiverNameEn() {
        return paymentReceiverNameEn;
    }

    public void setPaymentReceiverNameEn(String paymentReceiverNameEn) {
        this.paymentReceiverNameEn = paymentReceiverNameEn;
    }

    public String getBankTransactionNo() {
        return bankTransactionNo;
    }

    public void setBankTransactionNo(String bankTransactionNo) {
        this.bankTransactionNo = bankTransactionNo;
    }

    public String getCrAccount() {
        return crAccount;
    }

    public void setCrAccount(String crAccount) {
        this.crAccount = crAccount;
    }

    public String getCrIfsc() {
        return crIfsc;
    }

    public void setCrIfsc(String crIfsc) {
        this.crIfsc = crIfsc;
    }

    public Integer getPaymentStatusId() {
        return paymentStatusId;
    }

    public void setPaymentStatusId(Integer paymentStatusId) {
        this.paymentStatusId = paymentStatusId;
    }

    public Integer getIsPaymentFailed() {
        return isPaymentFailed;
    }

    public void setIsPaymentFailed(Integer isPaymentFailed) {
        this.isPaymentFailed = isPaymentFailed;
    }

    public String getResponseDate() {
        return responseDate;
    }

    public void setResponseDate(String responseDate) {
        this.responseDate = responseDate;
    }

    public String getFailureReason() {
        return failureReason;
    }

    public void setFailureReason(String failureReason) {
        this.failureReason = failureReason;
    }
}
