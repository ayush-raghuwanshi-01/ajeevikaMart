package com.mapit.sup.mapitEkyc.ekyc.controller.client;

import com.mapit.sup.mapitEkyc.ekyc.Meta;
import com.mapit.sup.mapitEkyc.ekyc.Uses;

public class AuthModel {
	private Uses uses;
	private Meta meta;
	private String uid;
	private String tid;
	private String vid;

	public String getVid() {
		return vid;
	}

	public void setVid(String vid) {
		this.vid = vid;
	}

	private String domainId;
	private String transactionId;
	private String sa;
	private String lk;
	private String requestType;
	/*
	 * private String encHmac; private String encPid;
	 */
	private String consent;
	private String deptCode;
	/*
	 * private String encTs; private String skey;
	 */

	private PidData pidData;
	private String txnType;
	private String txn;
	private String ra;
	private String mec;

	private String refKey;

	public PidData getPidData() {
		return pidData;
	}

	public void setPidData(PidData pidData) {
		this.pidData = pidData;
	}

	private String disclosureInfo;

	public Uses getUses() {
		return uses;
	}

	public void setUses(Uses uses) {
		this.uses = uses;
	}

	public Meta getMeta() {
		return meta;
	}

	public void setMeta(Meta meta) {
		this.meta = meta;
	}

	public String getUid() {
		return uid;
	}

	public void setUid(String uid) {
		this.uid = uid;
	}

	public String getTid() {
		return tid;
	}

	public void setTid(String tid) {
		this.tid = tid;
	}

	public String getDomainId() {
		return domainId;
	}

	public void setDomainId(String domainId) {
		this.domainId = domainId;
	}

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public String getSa() {
		return sa;
	}

	public void setSa(String sa) {
		this.sa = sa;
	}

	public String getLk() {
		return lk;
	}

	public void setLk(String lk) {
		this.lk = lk;
	}

	public String getDisclosureInfo() {
		return disclosureInfo;
	}

	public void setDisclosureInfo(String disclosureInfo) {
		this.disclosureInfo = disclosureInfo;
	}

	public String getRequestType() {
		return requestType;
	}

	public void setRequestType(String requestType) {
		this.requestType = requestType;
	}

	@Override
	public String toString() {
		return "AuthModel [uses=" + uses + ", meta=" + meta + ", uid=" + uid + ", tid=" + tid + ", domainId=" + domainId
				+ ", transactionId=" + transactionId + ", sa=" + sa + ", lk=" + lk + "]";
	}

	public String getConsent() {
		return consent;
	}

	public void setConsent(String consent) {
		this.consent = consent;
	}

	public String getDeptCode() {
		return deptCode;
	}

	public void setDeptCode(String deptCode) {
		this.deptCode = deptCode;
	}

	public String getTxnType() {
		return txnType;
	}

	public void setTxnType(String txnType) {
		this.txnType = txnType;
	}

	public String getTxn() {
		return txn;
	}

	public String getRefKey() {
		return refKey;
	}

	public void setRefKey(String refKey) {
		this.refKey = refKey;
	}

	public String getRa() {
		return ra;
	}

	public void setRa(String ra) {
		this.ra = ra;
	}

	public void setTxn(String txn) {
		this.txn = txn;
	}

	public String getMec() {
		return mec;
	}

	public void setMec(String mec) {
		this.mec = mec;
	}

}
