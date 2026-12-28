package com.mapit.sup.trade.dto;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PaymentDisbursementReportDto {

    private String beneficiaryId;
    private String beneficiaryName;

    private String shgMemberId;
    private String shgCode;
    private String shgName;

    private String districtName;
    private String blockName;

    // Bank Details
    private String accountNumber;
    private String ifscCode;
    private String bankName;
    private String branchName;

    private BigDecimal individualAmount;

    // Order Details
    private String orderNumber;
    private String productName;
    private String hindiName;

    // Warehouse Details
    private Long warehouseId;
    private String warehouseName;
    private String warehouseNameHindi;
    private String warehouseAddress;

    private Integer paymentStatusId;

    private String createdBy;
    private LocalDateTime createdDate;

    private Integer paymentYear;

	public String getBeneficiaryId() {
		return beneficiaryId;
	}

	public String getBeneficiaryName() {
		return beneficiaryName;
	}

	public String getShgMemberId() {
		return shgMemberId;
	}

	public String getShgCode() {
		return shgCode;
	}

	public String getShgName() {
		return shgName;
	}

	public String getDistrictName() {
		return districtName;
	}

	public String getBlockName() {
		return blockName;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public String getBankName() {
		return bankName;
	}

	public String getBranchName() {
		return branchName;
	}

	public BigDecimal getIndividualAmount() {
		return individualAmount;
	}

	public String getOrderNumber() {
		return orderNumber;
	}

	public String getProductName() {
		return productName;
	}

	public Long getWarehouseId() {
		return warehouseId;
	}

	public String getWarehouseName() {
		return warehouseName;
	}

	public String getWarehouseNameHindi() {
		return warehouseNameHindi;
	}

	public String getWarehouseAddress() {
		return warehouseAddress;
	}

	public Integer getPaymentStatusId() {
		return paymentStatusId;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public LocalDateTime getCreatedDate() {
		return createdDate;
	}

	public Integer getPaymentYear() {
		return paymentYear;
	}

	public void setBeneficiaryId(String beneficiaryId) {
		this.beneficiaryId = beneficiaryId;
	}

	public void setBeneficiaryName(String beneficiaryName) {
		this.beneficiaryName = beneficiaryName;
	}

	public void setShgMemberId(String shgMemberId) {
		this.shgMemberId = shgMemberId;
	}

	public void setShgCode(String shgCode) {
		this.shgCode = shgCode;
	}

	public void setShgName(String shgName) {
		this.shgName = shgName;
	}

	public void setDistrictName(String districtName) {
		this.districtName = districtName;
	}

	public void setBlockName(String blockName) {
		this.blockName = blockName;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}

	public void setIndividualAmount(BigDecimal individualAmount) {
		this.individualAmount = individualAmount;
	}

	public void setOrderNumber(String orderNumber) {
		this.orderNumber = orderNumber;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getHindiName() {
		return hindiName;
	}

	public void setHindiName(String hindiName) {
		this.hindiName = hindiName;
	}

	public void setWarehouseId(Long warehouseId) {
		this.warehouseId = warehouseId;
	}

	public void setWarehouseName(String warehouseName) {
		this.warehouseName = warehouseName;
	}

	public void setWarehouseNameHindi(String warehouseNameHindi) {
		this.warehouseNameHindi = warehouseNameHindi;
	}

	public void setWarehouseAddress(String warehouseAddress) {
		this.warehouseAddress = warehouseAddress;
	}

	public void setPaymentStatusId(Integer paymentStatusId) {
		this.paymentStatusId = paymentStatusId;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public void setCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}

	public void setPaymentYear(Integer paymentYear) {
		this.paymentYear = paymentYear;
	}
    
    
    
    

   
}
