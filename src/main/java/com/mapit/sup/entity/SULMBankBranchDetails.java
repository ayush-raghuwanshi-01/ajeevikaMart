/*
 * package com.mapit.sup.entity;
 * 
 * import jakarta.persistence.Column; import jakarta.persistence.Entity; import
 * javax.persistence.GeneratedValue; import jakarta.persistence.GenerationType;
 * import jakarta.persistence.Id; import jakarta.persistence.JoinColumn; import
 * javax.persistence.OneToOne; import jakarta.persistence.Table;
 * 
 * @Entity
 * 
 * @Table(name = "data_sulm_bank_branch_details") public class
 * SULMBankBranchDetails {
 * 
 * @Id
 * 
 * @GeneratedValue(strategy=GenerationType.AUTO)
 * 
 * @Column(name = "branch_code") private Long branchCode ;
 * 
 * @Column(name = "ifsc_code") private String ifscCode ;
 * 
 * @Column(name = "branch_name") private String branchName ;
 * 
 * @Column(name = "branch_address") private String bankAddress ;
 * 
 * @Column(name = "pin_code") private Long pinCode ;
 * 
 * @Column(name = "ulb_code") private Long ulbCode ;
 * 
 * @Column(name = "district_code") private Long districtCode ;
 * 
 * @Column(name = "state_code") private Long stateCode ;
 * 
 * @Column(name = "status") private Long status ;
 * 
 * @Column(name = "createdby") private String createdBy ;
 * 
 * @Column(name = "doe") private String doe ;
 * 
 * @Column(name = "branchholdertype") private String branchHolderType ;
 * 
 * 
 * 
 * @JoinColumn(name = "Bank_Code", referencedColumnName = "Bank_Code")
 * 
 * @OneToOne private SULMBankMaster sULMBankMaster;
 * 
 * 
 * public Long getBranchCode() { return branchCode; }
 * 
 * public void setBranchCode(Long branchCode) { this.branchCode = branchCode; }
 * 
 * public String getIfsc_Code() { return ifscCode; }
 * 
 * public void setIfsc_Code(String ifsc_Code) { this.ifscCode = ifsc_Code; }
 * 
 * 
 * 
 * public String getBankAddress() { return bankAddress; }
 * 
 * public void setBankAddress(String bankAddress) { this.bankAddress =
 * bankAddress; }
 * 
 * public Long getPinCode() { return pinCode; }
 * 
 * public void setPinCode(Long pinCode) { this.pinCode = pinCode; }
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
 * public Long getStatus() { return status; }
 * 
 * public void setStatus(Long status) { this.status = status; }
 * 
 * public String getCreatedBy() { return createdBy; }
 * 
 * public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }
 * 
 * public String getDoe() { return doe; }
 * 
 * public void setDoe(String doe) { this.doe = doe; }
 * 
 * public String getBranchHolderType() { return branchHolderType; }
 * 
 * public void setBranchHolderType(String branchHolderType) {
 * this.branchHolderType = branchHolderType; }
 * 
 * 
 * public String getBranchName() { return branchName; }
 * 
 * public void setBranchName(String branchName) { this.branchName = branchName;
 * }
 * 
 * public SULMBankMaster getsULMBankMaster() { return sULMBankMaster; }
 * 
 * public void setsULMBankMaster(SULMBankMaster sULMBankMaster) {
 * this.sULMBankMaster = sULMBankMaster; }
 * 
 * 
 * 
 * 
 * 
 * }
 */