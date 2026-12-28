package com.mapit.sup.mapitEkyc.ekyc;

public class EkycOtpGenResponse {
	private int ret; // 1:Y(matched) ,0:N(not matched)
	private int srdhErrorCode;
	private String transactionId;
	private String txn;
//
	String auaErrorCode;
	
	public String getAuaErrorCode() {
		return auaErrorCode;
	}

	public void setAuaErrorCode(String auaErrorCode) {
		this.auaErrorCode = auaErrorCode;
	}

	public int getRet() {
		return ret;
	}

	public void setRet(int ret) {
		this.ret = ret;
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

	public String getTxn() {
		return txn;
	}

	public void setTxn(String txn) {
		this.txn = txn;
	}

}
