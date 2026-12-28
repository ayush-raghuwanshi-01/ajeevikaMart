package com.mapit.sup.json;

import java.util.List;

import com.mapit.sup.bean.SchoolMasterBean;
import com.mapit.sup.bean.UploadPDFResponseAdvancePaymentFlagBean;



public class SchoolMasterJson {
	
	long iTotalRecords;

    long iTotalDisplayRecords;

    String sEcho;

    String sColumns;
    
    List<SchoolMasterBean> aaData;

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

	public List<SchoolMasterBean> getAaData() {
		return aaData;
	}

	public void setAaData(List<SchoolMasterBean> aaData) {
		this.aaData = aaData;
	}

}
