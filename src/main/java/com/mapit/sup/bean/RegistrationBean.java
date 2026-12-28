package com.mapit.sup.bean;

import org.springframework.web.multipart.MultipartFile;

public class RegistrationBean {

    private Long id;

    private String mobileNo;

    private Integer index;

    private String username;
    
    private Long userId;

    private String password;
    private String gender;
    private String genderM;
    private String confirmPassword;

    private String name;
    private String userType;
    private String emailId;



    private String status;

    private String oldStatus;
    private String captchaText;
    private RoleBean role;

    // New Details
    private String aadhaarOrVirtualId;
    
    private String fathersName;
    
    private String dob;
    
    private Long districtId;
    
   
    
    private String address1;
    
    private String address2;
    
    private Long fpsId;
    
    
    private Long supplyCapacity;
    
    private String accountNo;
    
    private String bankName;
    
    private String branchName;
    
    private String ifscCode;
    
    private Long bankId;
    
    
    private Long aadharMob;
    
    private MultipartFile jpgFile;
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String state) {
        this.status = state;
    }

    public RoleBean getRole() {
        return role;
    }

    public void setRole(RoleBean role) {
        this.role = role;
    }

    public String getPassword() {
        return password;
    }


    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    public Integer getIndex() {
        return index;
    }

    public void setIndex(Integer index) {
        this.index = index;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getOldStatus() {
        return oldStatus;
    }

    public void setOldStatus(String oldStatus) {
        this.oldStatus = oldStatus;
    }

    public String getCaptchaText() {
        return captchaText;
    }

    public void setCaptchaText(String captchaText) {
        this.captchaText = captchaText;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }


    public String getFathersName() {
        return fathersName;
    }

    public void setFathersName(String fathersName) {
        this.fathersName = fathersName;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public Long getDistrictId() {
        return districtId;
    }

    public void setDistrictId(Long districtId) {
        this.districtId = districtId;
    }

   

    public String getAddress1() {
        return address1;
    }

    public void setAddress1(String address1) {
        this.address1 = address1;
    }

    public String getAddress2() {
        return address2;
    }

    public void setAddress2(String address2) {
        this.address2 = address2;
    }

    public Long getFpsId() {
        return fpsId;
    }

    public void setFpsId(Long fpsId) {
        this.fpsId = fpsId;
    }

   
    public Long getSupplyCapacity() {
        return supplyCapacity;
    }

    public void setSupplyCapacity(Long supplyCapacity) {
        this.supplyCapacity = supplyCapacity;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public MultipartFile getJpgFile() {
        return jpgFile;
    }

    public void setJpgFile(MultipartFile jpgFile) {
        this.jpgFile = jpgFile;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getIfscCode() {
        return ifscCode;
    }

    public void setIfscCode(String ifscCode) {
        this.ifscCode = ifscCode;
    }

    public String getAadhaarOrVirtualId() {
        return aadhaarOrVirtualId;
    }

    public void setAadhaarOrVirtualId(String aadhaarOrVirtualId) {
        this.aadhaarOrVirtualId = aadhaarOrVirtualId;
    }

    public Long getBankId() {
        return bankId;
    }

    public void setBankId(Long bankId) {
        this.bankId = bankId;
    }

   

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public Long getAadharMob() {
        return aadharMob;
    }

    public void setAadharMob(Long aadharMob) {
        this.aadharMob = aadharMob;
    }

    public String getGenderM() {
        return genderM;
    }

    public void setGenderM(String genderM) {
        this.genderM = genderM;
    }



}
