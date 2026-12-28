package com.mapit.sup.bean;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.mapit.sup.dto.GstDetailsDto;

public class ShgBean {
	private Long index;
	private SulmShgBean sulm;
	private SrlmShgBean srlm;
	private WCDShgBean wcd;
	//List<SulmShgBean> listSulm;
	//List<SrlmShgBean> listSrlm;
	private String isData;
	private String depShortCode;
	private String shgContactNo;
	private String memberId;
	private Long adharNumber;
	private String errorMessage;
	@JsonProperty("newMobileNo")
	private String newMobileNumber;
	private String otp;
	private String shgCode;
	private String mobileNo;
	private String shgOwnerName;
	private String shgOwnerDesignation;
	/** Optional — validated when provided. */
	private String gstNo;
	
	private String panNo;
	private Boolean shgMobileValid;
	private Long sessionId;
	
	private GstDetailsDto fetchedGstDetails;

	public GstDetailsDto getFetchedGstDetails() { 
	    return fetchedGstDetails; 
	}
	public void setFetchedGstDetails(GstDetailsDto fetchedGstDetails) { 
	    this.fetchedGstDetails = fetchedGstDetails; 
	}
	
	public SulmShgBean getSulm() {
		return sulm;
	}
	public void setSulm(SulmShgBean sulm) {
		this.sulm = sulm;
	}
	public SrlmShgBean getSrlm() {
		return srlm;
	}
	public void setSrlm(SrlmShgBean srlm) {
		this.srlm = srlm;
	}
	public String getIsData() {
		return isData;
	}
	public void setIsData(String isData) {
		this.isData = isData;
	}
	public String getDepShortCode() {
		return depShortCode;
	}
	public void setDepShortCode(String depShortCode) {
		this.depShortCode = depShortCode;
	}
	public String getShgContactNo() {
		return shgContactNo;
	}
	public void setShgContactNo(String shgContactNo) {
		this.shgContactNo = shgContactNo;
	}
	public String getMemberId() {
		return memberId;
	}
	public void setMemberId(String memberId) {
		this.memberId = memberId;
	}
	public Long getAdharNumber() {
		return adharNumber;
	}
	public void setAdharNumber(Long adharNumber) {
		this.adharNumber = adharNumber;
	}
	public String getErrorMessage() {
		return errorMessage;
	}
	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}
	public Long getIndex() {
		return index;
	}
	public void setIndex(Long index) {
		this.index = index;
	}
	
	
	public String getNewMobileNumber() {
		return newMobileNumber;
	}
	public void setNewMobileNumber(String newMobileNumber) {
		this.newMobileNumber = newMobileNumber;
	}
	public String getOtp() {
		return otp;
	}
	public void setOtp(String otp) {
		this.otp = otp;
	}
	public String getShgCode() {
		return shgCode;
	}
	public void setShgCode(String shgCode) {
		this.shgCode = shgCode;
	}
	public String getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}
    public String getShgOwnerName() {
        return shgOwnerName;
    }
    public void setShgOwnerName(String shgOwnerName) {
        this.shgOwnerName = shgOwnerName;
    }
    public String getShgOwnerDesignation() {
        return shgOwnerDesignation;
    }
    public void setShgOwnerDesignation(String shgOwnerDesignation) {
        this.shgOwnerDesignation = shgOwnerDesignation;
    }
	public String getGstNo() {
		return gstNo;
	}
	public void setGstNo(String gstNo) {
		this.gstNo = gstNo;
	}
	public String getPanNo() {
		return panNo;
	}
	public void setPanNo(String panNo) {
		this.panNo = panNo;
	}
    public Boolean getShgMobileValid() {
        return shgMobileValid;
    }
    public void setShgMobileValid(Boolean shgMobileValid) {
        this.shgMobileValid = shgMobileValid;
    }
	public WCDShgBean getWcd() {
		return wcd;
	}
	public void setWcd(WCDShgBean wcd) {
		this.wcd = wcd;
	}
	public Long getSessionId() {
		return sessionId;
	}
	public void setSessionId(Long sessionId) {
		this.sessionId = sessionId;
	}

}
