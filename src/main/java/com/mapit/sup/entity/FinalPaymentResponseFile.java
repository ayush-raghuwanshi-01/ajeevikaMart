/*
 * package com.mapit.sup.entity;
 * 
 * import java.util.Date;
 * 
 * import jakarta.persistence.Column; import jakarta.persistence.Entity; import
 * javax.persistence.GeneratedValue; import jakarta.persistence.GenerationType;
 * import jakarta.persistence.Id; import jakarta.persistence.Table;
 * 
 * @Entity
 * 
 * @Table(name="upload_respose_file_pfms") public class FinalPaymentResponseFile
 * {
 * 
 * 
 * //private static final long serialVersionUID = 1L;
 * 
 * @Id
 * 
 * @GeneratedValue(strategy = GenerationType.IDENTITY)
 * 
 * @Column(name = "sr_no") private Long srNo;
 * 
 * 
 * @Column(name="unique_code") private String uniqueCode;
 * 
 * 
 * @Column(name="vendor_name") private String vendorName;
 * 
 * @Column(name="transaction_key",unique = true) private String transactionKey;
 * 
 * 
 * @Column(name="vendor_name_as_per_bank") private String vendorNameAsPerBank;
 * 
 * @Column(name="bank_name") private String bankName;
 * 
 * @Column(name="account_no") private String accountNo;
 * 
 * @Column(name="ifsc_code") private String ifscCode;
 * 
 * 
 * @Column(name="gross_amount") private String grossAmount;
 * 
 * @Column(name="total_deductions") private String totalDeductions;
 * 
 * @Column(name="net_amount") private String netAmount;
 * 
 * @Column(name="utr_no") private String utrNo;
 * 
 * @Column(name="transaction_credit_date") private String transactionCreditDate;
 * 
 * @Column(name="payment_status") private String paymentStatus;
 * 
 * 
 * @Column(name="payment_type") private String paymentType;
 * 
 * @Column(name="client_ip") private String clientIp;
 * 
 * @Column(name="uploaded_date") private Date uploadedDate;
 * 
 * 
 * public Long getSrNo() { return srNo; }
 * 
 * 
 * public void setSrNo(Long srNo) { this.srNo = srNo; }
 * 
 * 
 * public String getUniqueCode() { return uniqueCode; }
 * 
 * 
 * public void setUniqueCode(String uniqueCode) { this.uniqueCode = uniqueCode;
 * }
 * 
 * 
 * public String getVendorName() { return vendorName; }
 * 
 * 
 * public void setVendorName(String vendorName) { this.vendorName = vendorName;
 * }
 * 
 * 
 * public String getTransactionKey() { return transactionKey; }
 * 
 * 
 * public void setTransactionKey(String transactionKey) { this.transactionKey =
 * transactionKey; }
 * 
 * 
 * public String getVendorNameAsPerBank() { return vendorNameAsPerBank; }
 * 
 * 
 * public void setVendorNameAsPerBank(String vendorNameAsPerBank) {
 * this.vendorNameAsPerBank = vendorNameAsPerBank; }
 * 
 * 
 * public String getBankName() { return bankName; }
 * 
 * 
 * public void setBankName(String bankName) { this.bankName = bankName; }
 * 
 * 
 * public String getAccountNo() { return accountNo; }
 * 
 * 
 * public void setAccountNo(String accountNo) { this.accountNo = accountNo; }
 * 
 * 
 * public String getIfscCode() { return ifscCode; }
 * 
 * 
 * public void setIfscCode(String ifscCode) { this.ifscCode = ifscCode; }
 * 
 * public String getGrossAmount() { return grossAmount; }
 * 
 * 
 * public void setGrossAmount(String grossAmount) { this.grossAmount =
 * grossAmount; }
 * 
 * 
 * public String getTotalDeductions() { return totalDeductions; }
 * 
 * 
 * public void setTotalDeductions(String totalDeductions) { this.totalDeductions
 * = totalDeductions; }
 * 
 * 
 * public String getNetAmount() { return netAmount; }
 * 
 * 
 * public void setNetAmount(String netAmount) { this.netAmount = netAmount; }
 * 
 * 
 * public String getUtrNo() { return utrNo; }
 * 
 * 
 * public void setUtrNo(String utrNo) { this.utrNo = utrNo; }
 * 
 * 
 * public String getTransactionCreditDate() { return transactionCreditDate; }
 * 
 * 
 * public void setTransactionCreditDate(String transactionCreditDate) {
 * this.transactionCreditDate = transactionCreditDate; }
 * 
 * 
 * public String getPaymentStatus() { return paymentStatus; }
 * 
 * 
 * public void setPaymentStatus(String paymentStatus) { this.paymentStatus =
 * paymentStatus; }
 * 
 * 
 * public String getPaymentType() { return paymentType; }
 * 
 * 
 * public String getClientIp() { return clientIp; }
 * 
 * 
 * public void setClientIp(String clientIp) { this.clientIp = clientIp; }
 * 
 * public Date getUploadedDate() { return uploadedDate; }
 * 
 * 
 * public void setUploadedDate(Date uploadedDate) { this.uploadedDate =
 * uploadedDate; }
 * 
 * 
 * public void setPaymentType(String paymentType) { this.paymentType =
 * paymentType; }
 * 
 * 
 * }
 */