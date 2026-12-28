package com.mapit.sup.dto;

public class FinalSubmitPaymentStatusDto {
	
	private String orderId;
	
	private String controllerFinanceStatus;
	
	private String checkerRemark;
	
	private Boolean approverFlag;

	public Boolean getApproverFlag() {
		return approverFlag;
	}

	public void setApproverFlag(Boolean approverFlag) {
		this.approverFlag = approverFlag;
	}

	public String getCheckerRemark() {
		return checkerRemark;
	}

	public void setCheckerRemark(String checkerRemark) {
		this.checkerRemark = checkerRemark;
	}

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public String getControllerFinanceStatus() {
		return controllerFinanceStatus;
	}

	public void setControllerFinanceStatus(String controllerFinanceStatus) {
		this.controllerFinanceStatus = controllerFinanceStatus;
	}
	

}
