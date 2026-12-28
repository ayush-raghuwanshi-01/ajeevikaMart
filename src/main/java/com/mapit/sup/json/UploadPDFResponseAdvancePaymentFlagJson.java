package com.mapit.sup.json;

import java.util.List;

import com.mapit.sup.bean.UploadPDFResponseAdvancePaymentFlagBean;

public class UploadPDFResponseAdvancePaymentFlagJson {
	long iTotalRecords;

	long iTotalDisplayRecords;

	String sEcho;

	String sColumns;

	List<UploadPDFResponseAdvancePaymentFlagBean> aaData;

	public long getiTotalRecords() {
		return iTotalRecords;
	}

	public void setiTotalRecords(long iTotalRecords) {
		this.iTotalRecords = iTotalRecords;
	}

	public long getiTotalDisplayRecords() {
		return iTotalDisplayRecords;
	}

	public void setiTotalDisplayRecords(long iTotalDisplayRecords) {
		this.iTotalDisplayRecords = iTotalDisplayRecords;
	}

	public String getsEcho() {
		return sEcho;
	}

	public void setsEcho(String sEcho) {
		this.sEcho = sEcho;
	}

	public String getsColumns() {
		return sColumns;
	}

	public void setsColumns(String sColumns) {
		this.sColumns = sColumns;
	}

	public List<UploadPDFResponseAdvancePaymentFlagBean> getAaData() {
		return aaData;
	}

	public void setAaData(List<UploadPDFResponseAdvancePaymentFlagBean> aaData) {
		this.aaData = aaData;
	}

}
