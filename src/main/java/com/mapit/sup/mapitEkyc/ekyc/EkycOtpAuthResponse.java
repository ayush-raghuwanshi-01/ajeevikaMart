package com.mapit.sup.mapitEkyc.ekyc;

public class EkycOtpAuthResponse {
	private int srdhErrorCode;
	private String auaErrorCode;
	private String transactionId;
	private String refKey;
	private ResidentDetails residentDetails;
	private int ret;


	public int getRet() {
		return ret;
	}

	public void setRet(int ret) {
		this.ret = ret;
	}

	private String transactionCode;
	public String getRefKey() {
		return refKey;
	}

	public void setRefKey(String refKey) {
		this.refKey = refKey;
	}

	public String getAuaErrorCode() {
		return auaErrorCode;
	}

	public void setAuaErrorCode(String auaErrorCode) {
		this.auaErrorCode = auaErrorCode;
	}

	public int getSrdhErrorCode() {
		return srdhErrorCode;
	}

	public void setSrdhErrorCode(int srdhErrorCode) {
		this.srdhErrorCode = srdhErrorCode;
	}

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public ResidentDetails getResidentDetails() {
		return residentDetails;
	}

	public void setResidentDetails(ResidentDetails residentDetails) {
		this.residentDetails = residentDetails;
	}

	public String getTransactionCode() {
		return transactionCode;
	}

	public void setTransactionCode(String transactionCode) {
		this.transactionCode = transactionCode;
	}

}
