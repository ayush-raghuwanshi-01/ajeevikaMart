package com.mapit.sup.ws;

import java.util.Date;

public class PartialOrderDeliveryBeanMShiksha {

	private String CurrentYear;
	private String SchoolDetail;
	private int ClassId;
	private String order_id;
	private Date orderDate;
	private Date Order_ReceiveDate;
	private Long UCBAccepted;
	private Long UCBRejected;
	private Long UCGAccepted;
	private Long UCGRejected;
	private String IP;
	private String IMEI;
	private String SHGName;

	public String getCurrentYear() {
		return CurrentYear;
	}

	public void setCurrentYear(String currentYear) {
		CurrentYear = currentYear;
	}

	public String getSchoolDetail() {
		return SchoolDetail;
	}

	public void setSchoolDetail(String schoolDetail) {
		SchoolDetail = schoolDetail;
	}

	public int getClassId() {
		return ClassId;
	}

	public void setClassId(int classId) {
		ClassId = classId;
	}

	public String getOrder_id() {
		return order_id;
	}

	public void setOrder_id(String order_id) {
		this.order_id = order_id;
	}

	public Date getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(Date orderDate) {
		this.orderDate = orderDate;
	}

	public Date getOrder_ReceiveDate() {
		return Order_ReceiveDate;
	}

	public void setOrder_ReceiveDate(Date order_ReceiveDate) {
		Order_ReceiveDate = order_ReceiveDate;
	}

	public Long getUCBAccepted() {
		return UCBAccepted;
	}

	public void setUCBAccepted(Long uCBAccepted) {
		UCBAccepted = uCBAccepted;
	}

	public Long getUCBRejected() {
		return UCBRejected;
	}

	public void setUCBRejected(Long uCBRejected) {
		UCBRejected = uCBRejected;
	}

	public Long getUCGAccepted() {
		return UCGAccepted;
	}

	public void setUCGAccepted(Long uCGAccepted) {
		UCGAccepted = uCGAccepted;
	}

	public Long getUCGRejected() {
		return UCGRejected;
	}

	public void setUCGRejected(Long uCGRejected) {
		UCGRejected = uCGRejected;
	}

	public String getIP() {
		return IP;
	}

	public void setIP(String iP) {
		IP = iP;
	}

	public String getIMEI() {
		return IMEI;
	}

	public void setIMEI(String iMEI) {
		IMEI = iMEI;
	}

	public String getSHGName() {
		return SHGName;
	}

	public void setSHGName(String sHGName) {
		SHGName = sHGName;
	}

}
