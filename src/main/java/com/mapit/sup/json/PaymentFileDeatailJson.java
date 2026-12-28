package com.mapit.sup.json;

import java.util.List;

import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.bean.SBIFileMasterBean;
import com.mapit.sup.bean.SbiFileDetailBean;

public class PaymentFileDeatailJson {
	
	long iTotalRecords;

    long iTotalDisplayRecords;

    String sEcho;

    String sColumns;
    
    SBIFileMasterBean sbiFileMasterBean;
    
    ProfileBean userProfileBean ;
    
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

	public SBIFileMasterBean getSbiFileMasterBean() {
		return sbiFileMasterBean;
	}

	public void setSbiFileMasterBean(SBIFileMasterBean sbiFileMasterBean) {
		this.sbiFileMasterBean = sbiFileMasterBean;
	}

	public ProfileBean getUserProfileBean() {
		return userProfileBean;
	}

	public void setUserProfileBean(ProfileBean userProfileBean) {
		this.userProfileBean = userProfileBean;
	}

}
