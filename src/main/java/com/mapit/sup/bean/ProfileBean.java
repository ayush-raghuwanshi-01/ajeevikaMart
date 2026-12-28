package com.mapit.sup.bean;

import com.mapit.sup.trade.bean.CustomerBean;

public class ProfileBean {
	
	private UserBean user;
	private ShgBean shgBean;
	
	private UserDepartmentBean userDepartment;
	private CustomerBean CustomerBean;
	
	private OfficeBean office;
	private String designation;
	private String certificate;
	private String isUrban;
	private Boolean declaration;
	private String paymentStatus;
	
	
	public ShgBean getShgBean() {
		return shgBean;
	}

	public void setShgBean(ShgBean shgBean) {
		this.shgBean = shgBean;
	}

	public String getPaymentStatus() {
		return paymentStatus;
	}

	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}

	/*
	 * private String issuerName; private BigInteger serialNumber; private String
	 * certificatesubject; private String certificateissuer;
	 */	public UserBean getUser() {
		return user;
	}

	public void setUser(UserBean user) {
		this.user = user;
	}

	public OfficeBean getOffice() {
		return office;
	}

	public void setOffice(OfficeBean office) {
		this.office = office;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public UserDepartmentBean getUserDepartment() {
		return userDepartment;
	}

	public void setUserDepartment(UserDepartmentBean userDepartment) {
		this.userDepartment = userDepartment;
	}

	public String getCertificate() {
		return certificate;
	}

	public void setCertificate(String certificate) {
		this.certificate = certificate;
	}
	
	public String getIsUrban() {
		return isUrban;
	}
	
	public void setIsUrban(String isUrban) {
		this.isUrban = isUrban;
	}

	public CustomerBean getCustomerBean() {
		return CustomerBean;
	}

	public void setCustomerBean(CustomerBean customerBean) {
		CustomerBean = customerBean;
	}

	public Boolean getDeclaration() {
		return declaration;
	}

	public void setDeclaration(Boolean declaration) {
		this.declaration = declaration;
	}
	


	/*
	 * public String getIssuerName() { return issuerName; }
	 * 
	 * public void setIssuerName(String issuerName) { this.issuerName = issuerName;
	 * }
	 * 
	 * public BigInteger getSerialNumber() { return serialNumber; }
	 * 
	 * public void setSerialNumber(BigInteger serialNumber) { this.serialNumber =
	 * serialNumber; }
	 * 
	 * public String getCertificatesubject() { return certificatesubject; }
	 * 
	 * public void setCertificatesubject(String certificatesubject) {
	 * this.certificatesubject = certificatesubject; }
	 * 
	 * public String getCertificateissuer() { return certificateissuer; }
	 * 
	 * public void setCertificateissuer(String certificateissuer) {
	 * this.certificateissuer = certificateissuer; }
	 */	
}
