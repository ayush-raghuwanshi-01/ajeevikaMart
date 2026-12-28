package com.mapit.sup.json;

import java.util.List;

import com.mapit.sup.bean.OrderDescriptionBean;
import com.mapit.sup.bean.ProfileBean;

public class OrderDescriptionDetailsJson {
	
	long iTotalRecords;

    long iTotalDisplayRecords;

    String sEcho;

    String sColumns;
    
	/* OrderDescription orderDescription; */
    
    ProfileBean userProfileBean ;
    
    List<OrderDescriptionBean> aaData;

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

	

	


	/*
	 * public OrderDescription getOrderDescription() { return orderDescription; }
	 * 
	 * public void setOrderDescription(OrderDescription orderDescription) {
	 * this.orderDescription = orderDescription; }
	 */
	public List<OrderDescriptionBean> getAaData() {
		return aaData;
	}

	public void setAaData(List<OrderDescriptionBean> aaData) {
		this.aaData = aaData;
	}

	public void setUserProfileBean(ProfileBean userProfileBean) {
		this.userProfileBean = userProfileBean;
	}

}
