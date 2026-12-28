package com.mapit.sup.bean;

import java.util.List;

public class DuplicateRecordList {

	private List<String> duplicateRecords;

	/* private List<FinalPaymentResponseFile> records; */
	
	private List<String> wrongRecords;

	public List<String> getDuplicateRecords() {
		return duplicateRecords;
	}

	public void setDuplicateRecords(List<String> duplicateRecords) {
		this.duplicateRecords = duplicateRecords;
	}

	/*
	 * public List<FinalPaymentResponseFile> getRecords() { return records; }
	 * 
	 * public void setRecords(List<FinalPaymentResponseFile> records) { this.records
	 * = records; }
	 */

	public List<String> getWrongRecords() {
		return wrongRecords;
	}

	public void setWrongRecords(List<String> wrongRecords) {
		this.wrongRecords = wrongRecords;
	}




}