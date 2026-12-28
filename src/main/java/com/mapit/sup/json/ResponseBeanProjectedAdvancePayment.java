package com.mapit.sup.json;

import java.util.List;

import com.mapit.sup.bean.ProjectedAdvancePaymentBean;

public class ResponseBeanProjectedAdvancePayment {

	long iTotalRecords;

	long iTotalDisplayRecords;

	String sEcho;

	String sColumns;

	List<ProjectedAdvancePaymentBean> aaData;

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

	public List<ProjectedAdvancePaymentBean> getResponseData() {
		return aaData;
	}

	public void setResponseData(List<ProjectedAdvancePaymentBean> responseData) {
		this.aaData = responseData;
	}

	public ResponseBeanProjectedAdvancePayment(long iTotalRecords, long iTotalDisplayRecords, String sEcho,
			String sColumns, List<ProjectedAdvancePaymentBean> responseData) {
		super();
		this.iTotalRecords = iTotalRecords;
		this.iTotalDisplayRecords = iTotalDisplayRecords;
		this.sEcho = sEcho;
		this.sColumns = sColumns;
		this.aaData = responseData;
	}

	public ResponseBeanProjectedAdvancePayment() {
		super();
		// TODO Auto-generated constructor stub
	}

}
