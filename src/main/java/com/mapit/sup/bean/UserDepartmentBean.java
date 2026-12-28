package com.mapit.sup.bean;

import java.util.Map;

public class UserDepartmentBean {
	
	private Long index;
	
	private UserBean user;
	
	private OfficeBean office;	
	private String designation;
	//private String issuerName;
	//private BigInteger serialNumber;
	//private String certificatesubject;
	//private String certificateissuer;
	
	
	String userType;
	Map<String,String> certificateData;
	private String approveCertificate;
	private String approveDate;
	private String certificate;
	private Long signStatus;
	private String signStatusDesciption;
	private String isPermissionToApproveDigitalSing;
	private Long isFinanceUser;
	private String isCreateOrderPermission;
	private Boolean declaration;
	private String declarationFilePath;
	private String serverDateTime;
	private String documentType;
	private String signatureName;
	private String reason;
	private String location;
	private String unsignedBase64;
	private String signedBase64;
	private String unsignedBase64PDF;
	private String signedBase64PDF;
	private String shgName;
	private String allotedAmount;
	private String useAmount;
	private String noOfUniform;
	private String noOfSchools;
	private String allotedSchools;
	private String allotedUniform;
	private String selectedUserType;
	private String shgGroupCode;
	private Long warehouseId;
	private boolean isDistrictLogin;
	
	public boolean getIsDistrictLogin() {
		return isDistrictLogin;
	}
	public void setDistrictLogin(boolean isDistrictLogin) {
		this.isDistrictLogin = isDistrictLogin;
	}
	
	
	
	
	public Long getWarehouseId() {
		return warehouseId;
	}
	public void setWarehouseId(Long warehouseId) {
		this.warehouseId = warehouseId;
	}
	public String getShgGroupCode() {
		return shgGroupCode;
	}
	public void setShgGroupCode(String shgGroupCode) {
		this.shgGroupCode = shgGroupCode;
	}
	
	
	public String getSelectedUserType() {
		return selectedUserType;
	}
	public void setSelectedUserType(String selectedUserType) {
		this.selectedUserType = selectedUserType;
	}
	public Long getIndex() {
		return index;
	}
	public void setIndex(Long index) {
		this.index = index;
	}
	public UserBean getUser() {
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
	/*
	 * public String getIssuerName() { return issuerName; } public void
	 * setIssuerName(String issuerName) { this.issuerName = issuerName; } public
	 * BigInteger getSerialNumber() { return serialNumber; } public void
	 * setSerialNumber(BigInteger serialNumber) { this.serialNumber = serialNumber;
	 * }
	 */
	
	public String getApproveCertificate() {
		return approveCertificate;
	}
	public String getUserType() {
		return userType;
	}
	public void setUserType(String userType) {
		this.userType = userType;
	}
	public void setApproveCertificate(String approveCertificate) {
		this.approveCertificate = approveCertificate;
	}
	public String getApproveDate() {
		return approveDate;
	}
	public void setApproveDate(String approveDate) {
		this.approveDate = approveDate;
	}
	public String getCertificate() {
		return certificate;
	}
	public void setCertificate(String certificate) {
		this.certificate = certificate;
	}
	public Long getSignStatus() {
		return signStatus;
	}
	public void setSignStatus(Long signStatus) {
		this.signStatus = signStatus;
	}
	public Map<String, String> getCertificateData() {
		return certificateData;
	}
	public void setCertificateData(Map<String, String> certificateData) {
		this.certificateData = certificateData;
	}
	public String getIsPermissionToApproveDigitalSing() {
		return isPermissionToApproveDigitalSing;
	}
	public void setIsPermissionToApproveDigitalSing(String isPermissionToApproveDigitalSing) {
		this.isPermissionToApproveDigitalSing = isPermissionToApproveDigitalSing;
	}
	public String getSignStatusDesciption() {
		return signStatusDesciption;
	}
	public void setSignStatusDesciption(String signStatusDesciption) {
		this.signStatusDesciption = signStatusDesciption;
	}
	public String getIsCreateOrderPermission() {
		return isCreateOrderPermission;
	}
	public void setIsCreateOrderPermission(String isCreateOrderPermission) {
		this.isCreateOrderPermission = isCreateOrderPermission;
	}
	public Long getIsFinanceUser() {
		return isFinanceUser;
	}
	public void setIsFinanceUser(Long isFinanceUser) {
		this.isFinanceUser = isFinanceUser;
	}
	public Boolean getDeclaration() {
		return declaration;
	}
	public void setDeclaration(Boolean declaration) {
		this.declaration = declaration;
	}
	public String getDeclarationFilePath() {
		return declarationFilePath;
	}
	public void setDeclarationFilePath(String declarationFilePath) {
		this.declarationFilePath = declarationFilePath;
	}
	public String getServerDateTime() {
		return serverDateTime;
	}
	public void setServerDateTime(String serverDateTime) {
		this.serverDateTime = serverDateTime;
	}
	public String getDocumentType() {
		return documentType;
	}
	public void setDocumentType(String documentType) {
		this.documentType = documentType;
	}
	public String getSignatureName() {
		return signatureName;
	}
	public void setSignatureName(String signatureName) {
		this.signatureName = signatureName;
	}
	public String getReason() {
		return reason;
	}
	public void setReason(String reason) {
		this.reason = reason;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getUnsignedBase64() {
		return unsignedBase64;
	}
	public void setUnsignedBase64(String unsignedBase64) {
		this.unsignedBase64 = unsignedBase64;
	}
	public String getSignedBase64() {
		return signedBase64;
	}
	public void setSignedBase64(String signedBase64) {
		this.signedBase64 = signedBase64;
	}
	public String getUnsignedBase64PDF() {
		return unsignedBase64PDF;
	}
	public void setUnsignedBase64PDF(String unsignedBase64PDF) {
		this.unsignedBase64PDF = unsignedBase64PDF;
	}
	public String getSignedBase64PDF() {
		return signedBase64PDF;
	}
	public void setSignedBase64PDF(String signedBase64PDF) {
		this.signedBase64PDF = signedBase64PDF;
	}
	public String getShgName() {
		return shgName;
	}
	public void setShgName(String shgName) {
		this.shgName = shgName;
	}
	public String getAllotedAmount() {
		return allotedAmount;
	}
	public void setAllotedAmount(String allotedAmount) {
		this.allotedAmount = allotedAmount;
	}
	public String getUseAmount() {
		return useAmount;
	}
	public void setUseAmount(String useAmount) {
		this.useAmount = useAmount;
	}
	public String getNoOfUniform() {
		return noOfUniform;
	}
	public void setNoOfUniform(String noOfUniform) {
		this.noOfUniform = noOfUniform;
	}
	public String getNoOfSchools() {
		return noOfSchools;
	}
	public void setNoOfSchools(String noOfSchools) {
		this.noOfSchools = noOfSchools;
	}
	public String getAllotedSchools() {
		return allotedSchools;
	}
	public void setAllotedSchools(String allotedSchools) {
		this.allotedSchools = allotedSchools;
	}
	public String getAllotedUniform() {
		return allotedUniform;
	}
	public void setAllotedUniform(String allotedUniform) {
		this.allotedUniform = allotedUniform;
	}

	
	
	

}
