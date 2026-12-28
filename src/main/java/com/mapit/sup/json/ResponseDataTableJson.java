package com.mapit.sup.json;

import java.util.List;
import java.util.Map;

import com.mapit.sup.bean.ProfileBean;

public class ResponseDataTableJson {

	
	long iTotalRecords;

    long iTotalDisplayRecords;

    String sEcho;

    String sColumns;
    
    ProfileBean userProfileBean ;
    
    List<Map<String, String>> aaData;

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

	
	public ProfileBean getUserProfileBean() {
		return userProfileBean;
	}

	public void setUserProfileBean(ProfileBean userProfileBean) {
		this.userProfileBean = userProfileBean;
	}

	public List<Map<String, String>> getAaData() {
		return aaData;
	}

	public void setAaData(List<Map<String, String>> aaData) {
		this.aaData = aaData;
	}

}
