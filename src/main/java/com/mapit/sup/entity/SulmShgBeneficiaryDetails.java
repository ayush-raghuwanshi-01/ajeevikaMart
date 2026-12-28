/*
 * package com.mapit.sup.entity;
 * 
 * import java.util.Date;
 * 
 * import jakarta.persistence.Column; import jakarta.persistence.Entity; import
 * javax.persistence.GeneratedValue; import jakarta.persistence.GenerationType;
 * import jakarta.persistence.Id; import jakarta.persistence.Table;
 * 
 * import org.hibernate.annotations.Where;
 * 
 * @Where(clause = "is_deleted=0")
 * 
 * @Entity
 * 
 * @Table(name="sulm_shg_beneficary_details") public class
 * SulmShgBeneficiaryDetails {
 * 
 * @Id
 * 
 * @GeneratedValue(strategy=GenerationType.AUTO)
 * 
 * @Column(name="id") private Long id;
 * 
 * @Column(name="beneficiary_code") private String beneficiaryCode;
 * 
 * @Column(name="application_no") private String applicationNumber;
 * 
 * @Column(name="name") private String name;
 * 
 * @Column(name="fname") private String fName;
 * 
 * @Column(name="mname") private String mName;
 * 
 * @Column(name="minority_status") private String minorityStatus;
 * 
 * @Column(name="minority") private String minority;
 * 
 * @Column(name="qualification") private Long qualification;
 * 
 * @Column(name="aadhaar_no") private String aadharnumber;
 * 
 * @Column(name="bpl") private String bpl;
 * 
 * @Column(name="bpl_no") private String bplNo;
 * 
 * @Column(name="pwd") private String pwd;
 * 
 * @Column(name="ration_no") private String rationNo;
 * 
 * @Column(name="email_id") private String emailId;
 * 
 * @Column(name="photo_name") private String photoName;
 * 
 * @Column(name="sex") private String sex;
 * 
 * @Column(name="dob") private Date dob;
 * 
 * @Column(name="voter_card_no") private String voterCardNumber;
 * 
 * @Column(name="dl_no") private String dlNumber;
 * 
 * @Column(name="caste") private String cast;
 * 
 * @Column(name="area") private String area;
 * 
 * @Column(name="mobile_no") private String mobileNumber;
 * 
 * @Column(name="address") private String address;
 * 
 * @Column(name="ward_no") private Long wardNo;
 * 
 * @Column(name="phone_no") private String phoneNumber;
 * 
 * @Column(name="account_no") private String accountNumber;
 * 
 * @Column(name="bank_code") private String bankCode;
 * 
 * @Column(name="branch_code") private String branchCode;
 * 
 * @Column(name="acc_opening_date") private Date accOpeningDate;
 * 
 * @Column(name="acc_opened_by") private String accOpenedBy;
 * 
 * @Column(name="acc_openedby_ro_co_id") private Long accOpnByRoCoId;
 * 
 * @Column(name="is_insurance") private Long isInsurance;
 * 
 * @Column(name="insurance_through_id") private Long insuranceThroughId;
 * 
 * @Column(name="scheme_name") private String schemeName;
 * 
 * @Column(name="is_street_vendor") private Long isStreetVendor;
 * 
 * @Column(name="is_home_less") private Long isHomeless;
 * 
 * @Column(name="trade_code") private String tradeCode;
 * 
 * @Column(name="co_id") private Long coId;
 * 
 * @Column(name="ulb_code") private Long ulbCode;
 * 
 * @Column(name="district_code") private Long districtCode;
 * 
 * @Column(name="state_code") private Long stateCode;
 * 
 * @Column(name="doe") private Date doe;
 * 
 * @Column(name="status") private Long status;
 * 
 * @Column(name="created_by") private String createdBy;
 * 
 * @Column(name="is_deleted") private Long isDeleted;
 * 
 * @Column(name="nic_status") private String nicStatus;
 * 
 * @Column(name="nic_date") private Date nicDate;
 * 
 * @Column(name="name_as_per_aadhar") private String nameAsPerAdhar;
 * 
 * @Column(name="pwd_type") private Long pwdType;
 * 
 * @Column(name="passport_no") private String passportNumber;
 * 
 * @Column(name="pan_card_no") private String panCardNumber;
 * 
 * @Column(name="aadhaar_token") private String aadharToken;
 * 
 * @Column(name="isstreetvender") private String isStreetVender;
 * 
 * @Column(name="ismoeless") private String ismoeless;
 * 
 * @Column(name="demographyid") private Long demographicId;
 * 
 * @Column(name="is_samagra") private String isSamagra;
 * 
 * @Column(name="is_adhaar") private String isAdhhar;
 * 
 * public Long getId() { return id; }
 * 
 * public void setId(Long id) { this.id = id; }
 * 
 * public String getBeneficiaryCode() { return beneficiaryCode; }
 * 
 * public void setBeneficiaryCode(String beneficiaryCode) { this.beneficiaryCode
 * = beneficiaryCode; }
 * 
 * public String getApplicationNumber() { return applicationNumber; }
 * 
 * public void setApplicationNumber(String applicationNumber) {
 * this.applicationNumber = applicationNumber; }
 * 
 * public String getName() { return name; }
 * 
 * public void setName(String name) { this.name = name; }
 * 
 * public String getfName() { return fName; }
 * 
 * public void setfName(String fName) { this.fName = fName; }
 * 
 * public String getmName() { return mName; }
 * 
 * public void setmName(String mName) { this.mName = mName; }
 * 
 * public String getMinorityStatus() { return minorityStatus; }
 * 
 * public void setMinorityStatus(String minorityStatus) { this.minorityStatus =
 * minorityStatus; }
 * 
 * public String getMinority() { return minority; }
 * 
 * public void setMinority(String minority) { this.minority = minority; }
 * 
 * public Long getQualification() { return qualification; }
 * 
 * public void setQualification(Long qualification) { this.qualification =
 * qualification; }
 * 
 * public String getAadharnumber() { return aadharnumber; }
 * 
 * public void setAadharnumber(String aadharnumber) { this.aadharnumber =
 * aadharnumber; }
 * 
 * public String getBpl() { return bpl; }
 * 
 * public void setBpl(String bpl) { this.bpl = bpl; }
 * 
 * public String getBplNo() { return bplNo; }
 * 
 * public void setBplNo(String bplNo) { this.bplNo = bplNo; }
 * 
 * public String getPwd() { return pwd; }
 * 
 * public void setPwd(String pwd) { this.pwd = pwd; }
 * 
 * public String getRationNo() { return rationNo; }
 * 
 * public void setRationNo(String rationNo) { this.rationNo = rationNo; }
 * 
 * public String getEmailId() { return emailId; }
 * 
 * public void setEmailId(String emailId) { this.emailId = emailId; }
 * 
 * public String getPhotoName() { return photoName; }
 * 
 * public void setPhotoName(String photoName) { this.photoName = photoName; }
 * 
 * public String getSex() { return sex; }
 * 
 * public void setSex(String sex) { this.sex = sex; }
 * 
 * public Date getDob() { return dob; }
 * 
 * public void setDob(Date dob) { this.dob = dob; }
 * 
 * public String getVoterCardNumber() { return voterCardNumber; }
 * 
 * public void setVoterCardNumber(String voterCardNumber) { this.voterCardNumber
 * = voterCardNumber; }
 * 
 * public String getDlNumber() { return dlNumber; }
 * 
 * public void setDlNumber(String dlNumber) { this.dlNumber = dlNumber; }
 * 
 * public String getCast() { return cast; }
 * 
 * public void setCast(String cast) { this.cast = cast; }
 * 
 * public String getArea() { return area; }
 * 
 * public void setArea(String area) { this.area = area; }
 * 
 * public String getMobileNumber() { return mobileNumber; }
 * 
 * public void setMobileNumber(String mobileNumber) { this.mobileNumber =
 * mobileNumber; }
 * 
 * public String getAddress() { return address; }
 * 
 * public void setAddress(String address) { this.address = address; }
 * 
 * public Long getWardNo() { return wardNo; }
 * 
 * public void setWardNo(Long wardNo) { this.wardNo = wardNo; }
 * 
 * public String getPhoneNumber() { return phoneNumber; }
 * 
 * public void setPhoneNumber(String phoneNumber) { this.phoneNumber =
 * phoneNumber; }
 * 
 * public String getAccountNumber() { return accountNumber; }
 * 
 * public void setAccountNumber(String accountNumber) { this.accountNumber =
 * accountNumber; }
 * 
 * public String getBankCode() { return bankCode; }
 * 
 * public void setBankCode(String bankCode) { this.bankCode = bankCode; }
 * 
 * public String getBranchCode() { return branchCode; }
 * 
 * public void setBranchCode(String branchCode) { this.branchCode = branchCode;
 * }
 * 
 * public Date getAccOpeningDate() { return accOpeningDate; }
 * 
 * public void setAccOpeningDate(Date accOpeningDate) { this.accOpeningDate =
 * accOpeningDate; }
 * 
 * public String getAccOpenedBy() { return accOpenedBy; }
 * 
 * public void setAccOpenedBy(String accOpenedBy) { this.accOpenedBy =
 * accOpenedBy; }
 * 
 * public Long getAccOpnByRoCoId() { return accOpnByRoCoId; }
 * 
 * public void setAccOpnByRoCoId(Long accOpnByRoCoId) { this.accOpnByRoCoId =
 * accOpnByRoCoId; }
 * 
 * public Long getIsInsurance() { return isInsurance; }
 * 
 * public void setIsInsurance(Long isInsurance) { this.isInsurance =
 * isInsurance; }
 * 
 * public Long getInsuranceThroughId() { return insuranceThroughId; }
 * 
 * public void setInsuranceThroughId(Long insuranceThroughId) {
 * this.insuranceThroughId = insuranceThroughId; }
 * 
 * public String getSchemeName() { return schemeName; }
 * 
 * public void setSchemeName(String schemeName) { this.schemeName = schemeName;
 * }
 * 
 * public Long getIsStreetVendor() { return isStreetVendor; }
 * 
 * public void setIsStreetVendor(Long isStreetVendor) { this.isStreetVendor =
 * isStreetVendor; }
 * 
 * public Long getIsHomeless() { return isHomeless; }
 * 
 * public void setIsHomeless(Long isHomeless) { this.isHomeless = isHomeless; }
 * 
 * public String getTradeCode() { return tradeCode; }
 * 
 * public void setTradeCode(String tradeCode) { this.tradeCode = tradeCode; }
 * 
 * public Long getCoId() { return coId; }
 * 
 * public void setCoId(Long coId) { this.coId = coId; }
 * 
 * public Long getUlbCode() { return ulbCode; }
 * 
 * public void setUlbCode(Long ulbCode) { this.ulbCode = ulbCode; }
 * 
 * public Long getDistrictCode() { return districtCode; }
 * 
 * public void setDistrictCode(Long districtCode) { this.districtCode =
 * districtCode; }
 * 
 * public Long getStateCode() { return stateCode; }
 * 
 * public void setStateCode(Long stateCode) { this.stateCode = stateCode; }
 * 
 * public Date getDoe() { return doe; }
 * 
 * public void setDoe(Date doe) { this.doe = doe; }
 * 
 * public Long getStatus() { return status; }
 * 
 * public void setStatus(Long status) { this.status = status; }
 * 
 * public String getCreatedBy() { return createdBy; }
 * 
 * public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }
 * 
 * public Long getIsDeleted() { return isDeleted; }
 * 
 * public void setIsDeleted(Long isDeleted) { this.isDeleted = isDeleted; }
 * 
 * public String getNicStatus() { return nicStatus; }
 * 
 * public void setNicStatus(String nicStatus) { this.nicStatus = nicStatus; }
 * 
 * public Date getNicDate() { return nicDate; }
 * 
 * public void setNicDate(Date nicDate) { this.nicDate = nicDate; }
 * 
 * public String getNameAsPerAdhar() { return nameAsPerAdhar; }
 * 
 * public void setNameAsPerAdhar(String nameAsPerAdhar) { this.nameAsPerAdhar =
 * nameAsPerAdhar; }
 * 
 * public Long getPwdType() { return pwdType; }
 * 
 * public void setPwdType(Long pwdType) { this.pwdType = pwdType; }
 * 
 * public String getPassportNumber() { return passportNumber; }
 * 
 * public void setPassportNumber(String passportNumber) { this.passportNumber =
 * passportNumber; }
 * 
 * public String getPanCardNumber() { return panCardNumber; }
 * 
 * public void setPanCardNumber(String panCardNumber) { this.panCardNumber =
 * panCardNumber; }
 * 
 * public String getAadharToken() { return aadharToken; }
 * 
 * public void setAadharToken(String aadharToken) { this.aadharToken =
 * aadharToken; }
 * 
 * public String getIsStreetVender() { return isStreetVender; }
 * 
 * public void setIsStreetVender(String isStreetVender) { this.isStreetVender =
 * isStreetVender; }
 * 
 * public String getIsmoeless() { return ismoeless; }
 * 
 * public void setIsmoeless(String ismoeless) { this.ismoeless = ismoeless; }
 * 
 * public Long getDemographicId() { return demographicId; }
 * 
 * public void setDemographicId(Long demographicId) { this.demographicId =
 * demographicId; }
 * 
 * public String getIsSamagra() { return isSamagra; }
 * 
 * public void setIsSamagra(String isSamagra) { this.isSamagra = isSamagra; }
 * 
 * public String getIsAdhhar() { return isAdhhar; }
 * 
 * public void setIsAdhhar(String isAdhhar) { this.isAdhhar = isAdhhar; }
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * 
 * }
 */