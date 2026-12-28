package com.mapit.sup.bean;

public class WcdSHGMemberBean {
	private Long id;
	private String shgGroupCode;
	private String shgMemberCode;
	private String  memberName;
	private String memberMobile;
	private String gender;
	private String memberdob;
	private String shgJoiningDate;
	private String education;
	private String isAdhaar;
	private String isSamagra;
	public WcdSHGMemberBean()
	{
		
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getShgGroupCode() {
		return shgGroupCode;
	}
	public void setShgGroupCode(String shgGroupCode) {
		this.shgGroupCode = shgGroupCode;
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
	public String getMemberMobile() {
		return memberMobile;
	}
	public void setMemberMobile(String memberMobile) {
		this.memberMobile = memberMobile;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	
	public String getShgJoiningDate() {
		return shgJoiningDate;
	}
	public void setShgJoiningDate(String shgJoiningDate) {
		this.shgJoiningDate = shgJoiningDate;
	}
	public String getEducation() {
		return education;
	}
	public void setEducation(String education) {
		this.education = education;
	}
	
	public String getIsSamagra() {
		return isSamagra;
	}
	public void setIsSamagra(String isSamagra) {
		this.isSamagra = isSamagra;
	}
	public String getMemberdob() {
		return memberdob;
	}
	public void setMemberdob(String memberdob) {
		this.memberdob = memberdob;
	}
	public String getIsAdhaar() {
		return isAdhaar;
	}
	public void setIsAdhaar(String isAdhaar) {
		this.isAdhaar = isAdhaar;
	}
}
