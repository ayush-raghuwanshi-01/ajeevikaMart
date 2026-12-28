package com.mapit.sup.srlmOnWheels.dto;

public class UniPayIWheelsPaymentResponseDTO {

    @Override
	public String toString() {
		return "UniPayIWheelsPaymentResponseDTO [appCode=" + appCode + ", applicationNumber=" + applicationNumber
				+ ", applicationRefNumber=" + applicationRefNumber + ", respTxnId=" + respTxnId + ", respRefTxnId="
				+ respRefTxnId + ", status=" + status + ", statusDesc=" + statusDesc + ", amount=" + amount
				+ ", txnCharge=" + txnCharge + ", otherParameters=" + otherParameters + ", paymentMode=" + paymentMode
				+ ", raw=" + raw + "]";
	}

	private String appCode;
    private String applicationNumber;
    private String applicationRefNumber;
    private String respTxnId;
    private String respRefTxnId;
    private String status;
    private String statusDesc;
    private String amount;
    private String txnCharge;
    private String otherParameters;
    private String paymentMode;
    private String raw;

    public String getAppCode() {
        return appCode;
    }

    public void setAppCode(String appCode) {
        this.appCode = appCode;
    }

    public String getApplicationNumber() {
        return applicationNumber;
    }

    public void setApplicationNumber(String applicationNumber) {
        this.applicationNumber = applicationNumber;
    }

    public String getApplicationRefNumber() {
        return applicationRefNumber;
    }

    public void setApplicationRefNumber(String applicationRefNumber) {
        this.applicationRefNumber = applicationRefNumber;
    }

    public String getRespTxnId() {
        return respTxnId;
    }

    public void setRespTxnId(String respTxnId) {
        this.respTxnId = respTxnId;
    }

    public String getRespRefTxnId() {
        return respRefTxnId;
    }

    public void setRespRefTxnId(String respRefTxnId) {
        this.respRefTxnId = respRefTxnId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatusDesc() {
        return statusDesc;
    }

    public void setStatusDesc(String statusDesc) {
        this.statusDesc = statusDesc;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getTxnCharge() {
        return txnCharge;
    }

    public void setTxnCharge(String txnCharge) {
        this.txnCharge = txnCharge;
    }

    public String getOtherParameters() {
        return otherParameters;
    }

    public void setOtherParameters(String otherParameters) {
        this.otherParameters = otherParameters;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public String getRaw() {
        return raw;
    }

    public void setRaw(String raw) {
        this.raw = raw;
    }
}
