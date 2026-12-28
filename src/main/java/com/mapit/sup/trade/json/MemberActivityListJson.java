package com.mapit.sup.trade.json;

import java.util.List;

import com.mapit.sup.trade.bean.ShgSrlmMemberActivityBean;


public class MemberActivityListJson {
	
	long iTotalRecords;

    long iTotalDisplayRecords;

    String sEcho;

    String sColumns;
    
    List<ShgSrlmMemberActivityBean> aaData;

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

	public List<ShgSrlmMemberActivityBean> getAaData() {
		return aaData;
	}

	public void setAaData(List<ShgSrlmMemberActivityBean> aaData) {
		this.aaData = aaData;
	}

	
}
