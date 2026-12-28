package com.mapit.sup.ws;

import java.math.BigDecimal;
import java.util.List;

public class SchoolOrderResponseBean {
	
	private Long index;
	private Long id;
	private String orderId;
	private String orderDate;
	private String shgName;
	private String shgMobile;
	private String shgGroupCode;
	private ShgDepartmentResponseBean shgDepartment;
	private Long schoolCode;
	private String schoolName;
	private Long isUrban;
	private Long boyStudentCount;
	private Long girlStudentCount;
	private Long totalCount;
	private BigDecimal unitPrice;
	private Long totalOrderQty;
	private BigDecimal totalOrderAmount;
	private Long orderStatus;
	private String orderStatusStr;
	private LocationResponseBean schoolLocation;
	private List<SchoolClassDetailsResponseBean> schoolClassDetails;
	private SchoolUniformColorResponseBean schoolUniformColor;
	private List<PartialOrderDeliveryResponseBean> partialDeliveryDetails;
	private Long totalDeliveredQty;
	private Long rejectedQty;
	private BigDecimal paidAmount;
	
	public Long getIndex() {
		return index;
	}
	public void setIndex(Long index) {
		this.index = index;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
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
	public String getShgGroupCode() {
		return shgGroupCode;
	}
	public void setShgGroupCode(String shgGroupCode) {
		this.shgGroupCode = shgGroupCode;
	}
	public ShgDepartmentResponseBean getShgDepartment() {
		return shgDepartment;
	}
	public void setShgDepartment(ShgDepartmentResponseBean shgDepartment) {
		this.shgDepartment = shgDepartment;
	}
	public Long getSchoolCode() {
		return schoolCode;
	}
	public void setSchoolCode(Long schoolCode) {
		this.schoolCode = schoolCode;
	}
	public String getSchoolName() {
		return schoolName;
	}
	public void setSchoolName(String schoolName) {
		this.schoolName = schoolName;
	}
	public Long getIsUrban() {
		return isUrban;
	}
	public void setIsUrban(Long isUrban) {
		this.isUrban = isUrban;
	}
	public Long getBoyStudentCount() {
		return boyStudentCount;
	}
	public void setBoyStudentCount(Long boyStudentCount) {
		this.boyStudentCount = boyStudentCount;
	}
	public Long getGirlStudentCount() {
		return girlStudentCount;
	}
	public void setGirlStudentCount(Long girlStudentCount) {
		this.girlStudentCount = girlStudentCount;
	}
	public Long getTotalCount() {
		return totalCount;
	}
	public void setTotalCount(Long totalCount) {
		this.totalCount = totalCount;
	}
	public BigDecimal getUnitPrice() {
		return unitPrice;
	}
	public void setUnitPrice(BigDecimal unitPrice) {
		this.unitPrice = unitPrice;
	}
	public Long getTotalOrderQty() {
		return totalOrderQty;
	}
	public void setTotalOrderQty(Long totalOrderQty) {
		this.totalOrderQty = totalOrderQty;
	}
	public BigDecimal getTotalOrderAmount() {
		return totalOrderAmount;
	}
	public void setTotalOrderAmount(BigDecimal totalOrderAmount) {
		this.totalOrderAmount = totalOrderAmount;
	}
	public Long getOrderStatus() {
		return orderStatus;
	}
	public void setOrderStatus(Long orderStatus) {
		this.orderStatus = orderStatus;
	}
	public String getOrderStatusStr() {
		return orderStatusStr;
	}
	public void setOrderStatusStr(String orderStatusStr) {
		this.orderStatusStr = orderStatusStr;
	}
	public LocationResponseBean getSchoolLocation() {
		return schoolLocation;
	}
	public void setSchoolLocation(LocationResponseBean schoolLocation) {
		this.schoolLocation = schoolLocation;
	}
	public List<SchoolClassDetailsResponseBean> getSchoolClassDetails() {
		return schoolClassDetails;
	}
	public void setSchoolClassDetails(List<SchoolClassDetailsResponseBean> schoolClassDetails) {
		this.schoolClassDetails = schoolClassDetails;
	}
	
	public Long getRejectedQty() {
		return rejectedQty;
	}
	public void setRejectedQty(Long rejectedQty) {
		this.rejectedQty = rejectedQty;
	}
	public BigDecimal getPaidAmount() {
		return paidAmount;
	}
	public void setPaidAmount(BigDecimal paidAmount) {
		this.paidAmount = paidAmount;
	}
	public SchoolUniformColorResponseBean getSchoolUniformColor() {
		return schoolUniformColor;
	}
	public void setSchoolUniformColor(SchoolUniformColorResponseBean schoolUniformColor) {
		this.schoolUniformColor = schoolUniformColor;
	}
	public Long getTotalDeliveredQty() {
		return totalDeliveredQty;
	}
	public void setTotalDeliveredQty(Long totalDeliveredQty) {
		this.totalDeliveredQty = totalDeliveredQty;
	}
	public List<PartialOrderDeliveryResponseBean> getPartialDeliveryDetails() {
		return partialDeliveryDetails;
	}
	public void setPartialDeliveryDetails(List<PartialOrderDeliveryResponseBean> partialDeliveryDetails) {
		this.partialDeliveryDetails = partialDeliveryDetails;
	}
	public String getShgMobile() {
		return shgMobile;
	}
	public void setShgMobile(String shgMobile) {
		this.shgMobile = shgMobile;
	}
	
	
		
}
