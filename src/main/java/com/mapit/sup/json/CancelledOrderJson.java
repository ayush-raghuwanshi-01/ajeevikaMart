package com.mapit.sup.json;

import java.util.List;

import com.mapit.sup.bean.CancelledOrderResponseBean;

public class CancelledOrderJson {
	long iTotalRecords;
	long iTotalDisplayRecords;
	String sEcho;
	String sColumns;
	List<CancelledOrderResponseBean> aaData;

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

	public List<CancelledOrderResponseBean> getAaData() {
		return aaData;
	}

	public void setAaData(List<CancelledOrderResponseBean> aaData) {
		this.aaData = aaData;
	}

	 

}
