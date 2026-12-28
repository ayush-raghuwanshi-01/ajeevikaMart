package com.mapit.sup.trade.entity;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import com.mapit.sup.entity.Auditable;
import com.mapit.sup.entity.Demography;
import com.mapit.sup.entity.Users;

@Entity
@Table(name = "tbl_customer")
public class Customer extends Auditable implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private Users users;

    @ManyToOne
    @JoinColumn(name = "district_demography_id", referencedColumnName = "demographyid")
    private Demography districtDemography;

    @ManyToOne
    @JoinColumn(name = "state_demography_id", referencedColumnName = "demographyid")
    private Demography stateDemography;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "mobile_no", nullable = false)
    private String mobileNo;

    @Column(name = "email_id")
    private String emailId;

    @Column(name = "gender")
    private String gender;

    @Column(name = "dob")
    private Date dob;

    @Column(name = "gstin_no")
    private String gstinNo;

    @Column(name = "status")
    private String status;

    @Column(name = "is_mobile_verified")
    private Boolean isMobileVerified;

    @Column(name = "is_email_verified")
    private Boolean isEmailVerified;

    @Column(name = "customer_type")
    private String customerType;

    @Column(name = "is_approved")
    private Boolean isApproved;

    @Column(name = "approve_by")
    private String approveBy;

    @Column(name = "approve_date")
    private Date approveDate;

    // Present Address
    @Column(name = "present_state_id")
    private Long presentStateId;

    @Column(name = "present_district_id")
    private Long presentDistrictId;

    @Column(name = "present_city")
    private String presentCity;

    @Column(name = "present_pin_code")
    private String presentPinCode;

    @Column(name = "present_full_address")
    private String presentFullAddress;

    // Permanent Address
    @Column(name = "permanent_state_id")
    private Long permanentStateId;

    @Column(name = "permanent_district_id")
    private Long permanentDistrictId;

    @Column(name = "permanent_city")
    private String permanentCity;

    @Column(name = "permanent_pin_code")
    private String permanentPinCode;

    @Column(name = "permanent_full_address")
    private String permanentFullAddress;
    
    @Column(name="present_state_name")
    private String presentStateName;

    @Column(name="present_district_name")
    private String presentDistrictName;

    @Column(name="present_postoffice_name")
    private String presentPostofficeName;

    @Column(name="permanent_state_name")
    private String permanentStateName;

    @Column(name="permanent_district_name")
    private String permanentDistrictName;

    @Column(name="permanent_postoffice_name")
    private String permanentPostofficeName;

	public Long getId() {
		return id;
	}

	public String getPresentStateName() {
		return presentStateName;
	}

	public void setPresentStateName(String presentStateName) {
		this.presentStateName = presentStateName;
	}

	public String getPresentDistrictName() {
		return presentDistrictName;
	}

	public void setPresentDistrictName(String presentDistrictName) {
		this.presentDistrictName = presentDistrictName;
	}

	public String getPresentPostofficeName() {
		return presentPostofficeName;
	}

	public void setPresentPostofficeName(String presentPostofficeName) {
		this.presentPostofficeName = presentPostofficeName;
	}

	public String getPermanentStateName() {
		return permanentStateName;
	}

	public void setPermanentStateName(String permanentStateName) {
		this.permanentStateName = permanentStateName;
	}

	public String getPermanentDistrictName() {
		return permanentDistrictName;
	}

	public void setPermanentDistrictName(String permanentDistrictName) {
		this.permanentDistrictName = permanentDistrictName;
	}

	public String getPermanentPostofficeName() {
		return permanentPostofficeName;
	}

	public void setPermanentPostofficeName(String permanentPostofficeName) {
		this.permanentPostofficeName = permanentPostofficeName;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Users getUsers() {
		return users;
	}

	public void setUsers(Users users) {
		this.users = users;
	}

	public Demography getDistrictDemography() {
		return districtDemography;
	}

	public void setDistrictDemography(Demography districtDemography) {
		this.districtDemography = districtDemography;
	}

	public Demography getStateDemography() {
		return stateDemography;
	}

	public void setStateDemography(Demography stateDemography) {
		this.stateDemography = stateDemography;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public Date getDob() {
		return dob;
	}

	public void setDob(Date dob) {
		this.dob = dob;
	}

	public String getGstinNo() {
		return gstinNo;
	}

	public void setGstinNo(String gstinNo) {
		this.gstinNo = gstinNo;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Boolean getIsMobileVerified() {
		return isMobileVerified;
	}

	public void setIsMobileVerified(Boolean isMobileVerified) {
		this.isMobileVerified = isMobileVerified;
	}

	public Boolean getIsEmailVerified() {
		return isEmailVerified;
	}

	public void setIsEmailVerified(Boolean isEmailVerified) {
		this.isEmailVerified = isEmailVerified;
	}

	public String getCustomerType() {
		return customerType;
	}

	public void setCustomerType(String customerType) {
		this.customerType = customerType;
	}

	public Boolean getIsApproved() {
		return isApproved;
	}

	public void setIsApproved(Boolean isApproved) {
		this.isApproved = isApproved;
	}

	public String getApproveBy() {
		return approveBy;
	}

	public void setApproveBy(String approveBy) {
		this.approveBy = approveBy;
	}

	public Date getApproveDate() {
		return approveDate;
	}

	public void setApproveDate(Date approveDate) {
		this.approveDate = approveDate;
	}

	public Long getPresentStateId() {
		return presentStateId;
	}

	public void setPresentStateId(Long presentStateId) {
		this.presentStateId = presentStateId;
	}

	public Long getPresentDistrictId() {
		return presentDistrictId;
	}

	public void setPresentDistrictId(Long presentDistrictId) {
		this.presentDistrictId = presentDistrictId;
	}

	public String getPresentCity() {
		return presentCity;
	}

	public void setPresentCity(String presentCity) {
		this.presentCity = presentCity;
	}

	public String getPresentPinCode() {
		return presentPinCode;
	}

	public void setPresentPinCode(String presentPinCode) {
		this.presentPinCode = presentPinCode;
	}

	public String getPresentFullAddress() {
		return presentFullAddress;
	}

	public void setPresentFullAddress(String presentFullAddress) {
		this.presentFullAddress = presentFullAddress;
	}

	public Long getPermanentStateId() {
		return permanentStateId;
	}

	public void setPermanentStateId(Long permanentStateId) {
		this.permanentStateId = permanentStateId;
	}

	public Long getPermanentDistrictId() {
		return permanentDistrictId;
	}

	public void setPermanentDistrictId(Long permanentDistrictId) {
		this.permanentDistrictId = permanentDistrictId;
	}

	public String getPermanentCity() {
		return permanentCity;
	}

	public void setPermanentCity(String permanentCity) {
		this.permanentCity = permanentCity;
	}

	public String getPermanentPinCode() {
		return permanentPinCode;
	}

	public void setPermanentPinCode(String permanentPinCode) {
		this.permanentPinCode = permanentPinCode;
	}

	public String getPermanentFullAddress() {
		return permanentFullAddress;
	}

	public void setPermanentFullAddress(String permanentFullAddress) {
		this.permanentFullAddress = permanentFullAddress;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

     
    
    
    
}


