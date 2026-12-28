 package com.mapit.sup.trade.entity;



 import java.time.LocalDateTime;

 import jakarta.persistence.Column;
 import jakarta.persistence.Entity;
 import jakarta.persistence.GeneratedValue;
 import jakarta.persistence.GenerationType;
 import jakarta.persistence.Id;
 import jakarta.persistence.PrePersist;
 import jakarta.persistence.PreUpdate;
 import jakarta.persistence.Table;

 @Entity
// @Table(name = "customer_return_item_bank_details")
 @Table(name = "tbl_customer_bank_details")
 public class CustomerReturnItemBankDetails {

     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long id;

     @Column(name = "user_id", nullable = false)
     private Long userId;

     @Column(name = "customer_id", nullable = false)
     private Long customerId;

     @Column(name = "bank_name", nullable = false, length = 150)
     private String bankName;

     @Column(name = "ifsc_code", nullable = false, length = 20)
     private String ifscCode;
     @Column(name = "branch_name", nullable = false, length = 150)
     private String branchName;

  

	 @Column(name = "account_no", nullable = false, length = 50)
     private String accountNo;

     @Column(name = "is_default", nullable = false)
     private Boolean isDefault = false;

     @Column(name = "is_active", nullable = false)
     private Boolean isActive = true;

     @Column(name = "created_by", nullable = false)
     private Long createdBy;

     @Column(name = "created_at", nullable = false, updatable = false)
     private LocalDateTime createdAt;

     @Column(name = "updated_by")
     private Long updatedBy;

     @Column(name = "updated_at")
     private LocalDateTime updatedAt;


     @PrePersist
     protected void onCreate() {
         LocalDateTime now = LocalDateTime.now();
         createdAt = now;
         updatedAt = now;
     }

     @PreUpdate
     protected void onUpdate() {
         updatedAt = LocalDateTime.now();
     }


     // Getters and Setters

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

     public Long getCustomerId() {
         return customerId;
     }

     public void setCustomerId(Long customerId) {
         this.customerId = customerId;
     }

     public String getBankName() {
         return bankName;
     }

     public void setBankName(String bankName) {
         this.bankName = bankName;
     }


     public String getIfscCode() {
         return ifscCode;
     }

     public void setIfscCode(String ifscCode) {
         this.ifscCode = ifscCode;
     }

     public String getAccountNo() {
         return accountNo;
     }

     public void setAccountNo(String accountNo) {
         this.accountNo = accountNo;
     }

     public Boolean getIsDefault() {
         return isDefault;
     }

     public void setIsDefault(Boolean isDefault) {
         this.isDefault = isDefault;
     }

     public Boolean getIsActive() {
         return isActive;
     }

     public void setIsActive(Boolean isActive) {
         this.isActive = isActive;
     }

     public Long getCreatedBy() {
         return createdBy;
     }

     public void setCreatedBy(Long createdBy) {
         this.createdBy = createdBy;
     }

     public LocalDateTime getCreatedAt() {
         return createdAt;
     }

     public Long getUpdatedBy() {
         return updatedBy;
     }

     public void setUpdatedBy(Long updatedBy) {
         this.updatedBy = updatedBy;
     }

     public LocalDateTime getUpdatedAt() {
         return updatedAt;
     }
     
     public String getBranchName() {
 		return branchName;
 	}

 	 public void setBranchName(String branchName) {
 		 this.branchName = branchName;
 	 }
 }