package com.mapit.sup.json;

import java.util.List;

import com.mapit.sup.bean.SbiFileDetailBean;


public class PaymentFileForViewJson {
	
	long iTotalRecords;

    long iTotalDisplayRecords;

    String sEcho;

    String sColumns;
    
    List<SbiFileDetailBean> aaData;

	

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

	public List<SbiFileDetailBean> getAaData() {
		return aaData;
	}

	public void setAaData(List<SbiFileDetailBean> aaData) {
		this.aaData = aaData;
	}



}
