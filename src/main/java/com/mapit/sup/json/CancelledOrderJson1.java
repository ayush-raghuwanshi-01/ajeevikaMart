package com.mapit.sup.json;

import java.util.List;

import com.mapit.sup.bean.CancelledOrderResponseBean1;

public class CancelledOrderJson1 {
	long iTotalRecords;
	long iTotalDisplayRecords;
	String sEcho;
	String sColumns;
	List<CancelledOrderResponseBean1> aaData;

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

	public List<CancelledOrderResponseBean1> getAaData() {
		return aaData;
	}

	public void setAaData(List<CancelledOrderResponseBean1> aaData) {
		this.aaData = aaData;
	}

	 

}
