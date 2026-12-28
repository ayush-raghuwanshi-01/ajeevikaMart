package com.mapit.sup.dto;

public class ApprovedPaymentStatusDto {

	private String orderId;

	private String isApprovedByFinance;
	
	private String approveRemark;
	
	private Boolean approverFlag;

	public Boolean getApproverFlag() {
		return approverFlag;
	}

	public void setApproverFlag(Boolean approverFlag) {
		this.approverFlag = approverFlag;
	}

	public String getApproveRemark() {
		return approveRemark;
	}

	public void setApproveRemark(String approveRemark) {
		this.approveRemark = approveRemark;
	}

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public String getIsApprovedByFinance() {
		return isApprovedByFinance;
	}

	public void setIsApprovedByFinance(String isApprovedByFinance) {
		this.isApprovedByFinance = isApprovedByFinance;
	}

}
