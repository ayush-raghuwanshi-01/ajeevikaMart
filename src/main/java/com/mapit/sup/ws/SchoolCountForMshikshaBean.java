package com.mapit.sup.ws;

public class SchoolCountForMshikshaBean {
	
	private String currentYear;

	private String schoolName;
	private String orderId;
	private String orderDate;
	private String shgName;
	private int totalOrderQty;
	private int total;
	/*
	 * private int totalBoys; private int totalGirls; private int total;
	 */
	private String classes;
	private int classTypeId;
	private int totalCount;
	private int boysCount;
	private int girlsCount;
	
	
	public String getCurrentYear() {
		return currentYear;
	}
	public void setCurrentYear(String currentYear) {
		this.currentYear = currentYear;
	}
	public String getSchoolName() {
		return schoolName;
	}
	public void setSchoolName(String schoolName) {
		this.schoolName = schoolName;
	}
	public String getOrderId() {
		return orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}
	public String getOrderDate() {
		return orderDate;
	}
	public void setOrderDate(String orderDate) {
		this.orderDate = orderDate;
	}
	public String getShgName() {
		return shgName;
	}
	public void setShgName(String shgName) {
		this.shgName = shgName;
	}
	public int getTotalOrderQty() {
		return totalOrderQty;
	}
	public void setTotalOrderQty(int totalOrderQty) {
		this.totalOrderQty = totalOrderQty;
	}

	public int getTotal() {
		return total;
	}

	public void setTotal(int total) {
		this.total = total;
	}

	/*
	 * public int getTotalBoys() { return totalBoys; } public void setTotalBoys(int
	 * totalBoys) { this.totalBoys = totalBoys; } public int getTotalGirls() {
	 * return totalGirls; } public void setTotalGirls(int totalGirls) {
	 * this.totalGirls = totalGirls; } public int getTotal() { return total; }
	 * public void setTotal(int total) { this.total = total; }
	 */
	public String getClasses() {
		return classes;
	}
	public void setClasses(String classes) {
		this.classes = classes;
	}
	
	public int getClassTypeId() {
		return classTypeId;
	}
	public void setClassTypeId(int classTypeId) {
		this.classTypeId = classTypeId;
	}
	public int getTotalCount() {
		return totalCount;
	}
	public void setTotalCount(int totalCount) {
		this.totalCount = totalCount;
	}
	public int getBoysCount() {
		return boysCount;
	}
	public void setBoysCount(int boysCount) {
		this.boysCount = boysCount;
	}
	public int getGirlsCount() {
		return girlsCount;
	}
	public void setGirlsCount(int girlsCount) {
		this.girlsCount = girlsCount;
	}
	
}
