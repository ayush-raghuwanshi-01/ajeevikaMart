/*
 * package com.mapit.sup.entity;
 * 
 * import java.io.Serializable;
 * 
 * import jakarta.persistence.Column; import jakarta.persistence.Entity; import
 * javax.persistence.GeneratedValue; import jakarta.persistence.GenerationType;
 * import jakarta.persistence.Id; import jakarta.persistence.Table;
 * 
 * @Entity
 * 
 * @Table(name = "projected_advance_payment_pfms_2023_24") public class
 * ProjectedAdvancePayment implements Serializable {
 * 
 * @Id
 * 
 * @GeneratedValue(strategy = GenerationType.AUTO)
 * 
 * @Column(name="id") private int id;
 * 
 * @Column(name = "district_demography_id") private Integer
 * districtDemographyId;
 * 
 * @Column(name = "shg_group_code") private String shgGroupCode;
 * 
 * @Column(name = "pay_vendor_id") private String payVendorId;
 * 
 * @Column(name = "name") private String name;
 * 
 * @Column(name = "payment_success") private Integer paymentSuccess;
 * 
 * @Column(name = "bank_account") private String bankAccount;
 * 
 * @Column(name = "ifsc_code_credit") private String ifscCodeCredit;
 * 
 * @Column(name = "block_demography_id") private Integer blockDemographyId;
 * 
 * @Column(name = "localbody_demography_id") private Integer
 * localBodyDemographyId;
 * 
 * @Column(name = "educationblock_demography_id") private Integer
 * educationblockDemographyId;
 * 
 * @Column(name = "demography_id") private Integer demographyId;
 * 
 * @Column(name = "is_urban") private String isUrban;
 * 
 * @Column(name = "transaction_key") private String transactionKey;
 * 
 * @Column(name = "session_id") private Integer sessionId;
 * 
 * @Column(name = "is_advance_payment_settle") private String
 * isAdvancePaymentSettle;
 * 
 * public Integer getDistrictDemographyId() { return districtDemographyId; }
 * 
 * public void setDistrictDemographyId(Integer districtDemographyId) {
 * this.districtDemographyId = districtDemographyId; }
 * 
 * public String getShgGroupCode() { return shgGroupCode; }
 * 
 * public void setShgGroupCode(String shgGroupCode) { this.shgGroupCode =
 * shgGroupCode; }
 * 
 * public String getPayVendorId() { return payVendorId; }
 * 
 * public void setPayVendorId(String payVendorId) { this.payVendorId =
 * payVendorId; }
 * 
 * public String getName() { return name; }
 * 
 * public void setName(String name) { this.name = name; }
 * 
 * public Integer getPaymentSuccess() { return paymentSuccess; }
 * 
 * public void setPaymentSuccess(Integer paymentSuccess) { this.paymentSuccess =
 * paymentSuccess; }
 * 
 * public String getBankAccount() { return bankAccount; }
 * 
 * public void setBankAccount(String bankAccount) { this.bankAccount =
 * bankAccount; }
 * 
 * public String getIfscCodeCredit() { return ifscCodeCredit; }
 * 
 * public void setIfscCodeCredit(String ifscCodeCredit) { this.ifscCodeCredit =
 * ifscCodeCredit; }
 * 
 * public Integer getBlockDemographyId() { return blockDemographyId; }
 * 
 * public void setBlockDemographyId(Integer blockDemographyId) {
 * this.blockDemographyId = blockDemographyId; }
 * 
 * 
 * 
 * public int getId() { return id; }
 * 
 * public void setId(int id) { this.id = id; }
 * 
 * public Integer getLocalBodyDemographyId() { return localBodyDemographyId; }
 * 
 * public void setLocalBodyDemographyId(Integer localBodyDemographyId) {
 * this.localBodyDemographyId = localBodyDemographyId; }
 * 
 * public Integer getEducationblockDemographyId() { return
 * educationblockDemographyId; }
 * 
 * public void setEducationblockDemographyId(Integer educationblockDemographyId)
 * { this.educationblockDemographyId = educationblockDemographyId; }
 * 
 * public Integer getDemographyId() { return demographyId; }
 * 
 * public void setDemographyId(Integer demographyId) { this.demographyId =
 * demographyId; }
 * 
 * public String getIsUrban() { return isUrban; }
 * 
 * public void setIsUrban(String isUrban) { this.isUrban = isUrban; }
 * 
 * public String getTransactionKey() { return transactionKey; }
 * 
 * public void setTransactionKey(String transactionKey) { this.transactionKey =
 * transactionKey; }
 * 
 * public Integer getSessionId() { return sessionId; }
 * 
 * public void setSessionId(Integer sessionId) { this.sessionId = sessionId; }
 * 
 * public String getIsAdvancePaymentSettle() { return isAdvancePaymentSettle; }
 * 
 * public void setIsAdvancePaymentSettle(String isAdvancePaymentSettle) {
 * this.isAdvancePaymentSettle = isAdvancePaymentSettle; }
 * 
 * }
 */