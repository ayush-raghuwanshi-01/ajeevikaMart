package com.mapit.sup.json;

import java.util.List;

import com.mapit.sup.bean.InitiateDraftOrderFileBean;


public class InitiateDraftOrderFileJson {
	
	long iTotalRecords;

    long iTotalDisplayRecords;

    String sEcho;

    String sColumns;
    
    List<InitiateDraftOrderFileBean> aaData;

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

	public List<InitiateDraftOrderFileBean> getAaData() {
		return aaData;
	}

	public void setAaData(List<InitiateDraftOrderFileBean> aaData) {
		this.aaData = aaData;
	}

}
