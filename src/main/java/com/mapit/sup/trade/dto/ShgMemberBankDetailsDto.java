package com.mapit.sup.trade.dto;

import java.util.ArrayList;
import java.util.List;

public class ShgMemberBankDetailsDto {

    private String shgMemberCode;
    private String memberName;
    private String gender;
    private String socialCategory;
    private String accountNumber;
    private String bankName;
    private String branchName;
    private String ifscCode;
    private String mobileNo;
    private String emailId;
    private String address;
    private boolean valid = true;
    private List<String> validationErrors = new ArrayList<>();

    public ShgMemberBankDetailsDto() {
    }

    public ShgMemberBankDetailsDto(String shgMemberCode,
                                   String memberName,
                                   String gender,
                                   String socialCategory,
                                   String accountNumber,
                                   String bankName,
                                   String branchName,
                                   String ifscCode) {
        this.shgMemberCode = shgMemberCode;
        this.memberName = memberName;
        this.gender = gender;
        this.socialCategory = socialCategory;
        this.accountNumber = accountNumber;
        this.bankName = bankName;
        this.branchName = branchName;
        this.ifscCode = ifscCode;
    }

    public String getShgMemberCode() {
        return shgMemberCode;
    }

    public void setShgMemberCode(String shgMemberCode) {
        this.shgMemberCode = shgMemberCode;
    }

    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getSocialCategory() {
        return socialCategory;
    }

    public void setSocialCategory(String socialCategory) {
        this.socialCategory = socialCategory;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public String getIfscCode() {
        return ifscCode;
    }

    public void setIfscCode(String ifscCode) {
        this.ifscCode = ifscCode;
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

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public boolean isValid() {
        return valid;
    }

    public void setValid(boolean valid) {
        this.valid = valid;
    }

    public List<String> getValidationErrors() {
        return validationErrors;
    }

    public void setValidationErrors(List<String> validationErrors) {
        this.validationErrors = validationErrors;
    }
}
