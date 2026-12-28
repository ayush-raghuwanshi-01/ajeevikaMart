package com.mapit.sup.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tbl_department_user")
public class UserDepartment {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "sed_id")
	private Long id;

	@Column(name = "user_id")
	private Long userId;

	@Column(name = "demography_id")
	private Long demographyId;

	@Column(name = "designation")
	private String designation;

	@Column(name = "sub_department_id")
	private Long subDepartmentId;

	@Column(name = "office_id")
	private Long officeId;

	@Column(name = "certificate")
	private String certificate;

	@Column(name = "approve_certificate")
	private String approveCertificate;

	@Column(name = "approve_date")
	private Date approveDate;

	@Column(name = "sign_status")
	private Long signStatus;

	@Column(name = "dsc_file_name")
	private String dscFileName;

	@Column(name = "is_create_order_permission")
	private String isCreateOrderPermission;

	@Column(name = "is_finance_user")
	private Long isFinanceUser;

	@Column(name = "declaration")
	private Boolean declaration;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public Long getDemographyId() {
		return demographyId;
	}

	public void setDemographyId(Long demographyId) {
		this.demographyId = demographyId;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designationId) {
		this.designation = designationId;
	}

	public Long getSubDepartmentId() {
		return subDepartmentId;
	}

	public void setSubDepartmentId(Long subDepartmentId) {
		this.subDepartmentId = subDepartmentId;
	}

	public Long getOfficeId() {
		return officeId;
	}

	public void setOfficeId(Long officeId) {
		this.officeId = officeId;
	}

	public String getCertificate() {
		return certificate;
	}

	public void setCertificate(String certificate) {
		this.certificate = certificate;
	}

	public String getApproveCertificate() {
		return approveCertificate;
	}

	public void setApproveCertificate(String approveCertificate) {
		this.approveCertificate = approveCertificate;
	}

	public Date getApproveDate() {
		return approveDate;
	}

	public void setApproveDate(Date approveDate) {
		this.approveDate = approveDate;
	}

	public Long getSignStatus() {
		return signStatus;
	}

	public void setSignStatus(Long signStatus) {
		this.signStatus = signStatus;
	}

	public String getDscFileName() {
		return dscFileName;
	}

	public void setDscFileName(String dscFileName) {
		this.dscFileName = dscFileName;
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

}
