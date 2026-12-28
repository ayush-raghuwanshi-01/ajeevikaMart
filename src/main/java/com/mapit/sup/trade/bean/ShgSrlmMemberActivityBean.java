package com.mapit.sup.trade.bean;

import org.springframework.web.multipart.MultipartFile;

import com.mapit.sup.bean.LocationBean;

public class ShgSrlmMemberActivityBean {
	private Long id;
	private String  shgGroupCode;
	private Long memberCode;
	private String memberName;

	private Long activityId;
	private MultipartFile img1;
	private MultipartFile img2;
	private MultipartFile img3;
	private String activityName;
	private Long categoryId;
	private String categoryName;
	private String subCategoryName;
	
	private Long index;
	private String subCategoryId;
	private Long  monthlyIncome;
	private String description;
	private String remark;
	private LocationBean location;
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
	public Long getMemberCode() {
		return memberCode;
	}
	public void setMemberCode(Long memberCode) {
		this.memberCode = memberCode;
	}
	public Long getActivityId() {
		return activityId;
	}
	public void setActivityId(Long activityId) {
		this.activityId = activityId;
	}
	
	public MultipartFile getImg1() {
		return img1;
	}
	public void setImg1(MultipartFile img1) {
		this.img1 = img1;
	}
	public MultipartFile getImg2() {
		return img2;
	}
	public void setImg2(MultipartFile img2) {
		this.img2 = img2;
	}
	public MultipartFile getImg3() {
		return img3;
	}
	public void setImg3(MultipartFile img3) {
		this.img3 = img3;
	}
	public Long getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(Long categoryId) {
		this.categoryId = categoryId;
	}
	public String getSubCategoryId() {
		return subCategoryId;
	}
	public void setSubCategoryId(String subCategoryId) {
		this.subCategoryId = subCategoryId;
	}
	public Long getMonthlyIncome() {
		return monthlyIncome;
	}
	public void setMonthlyIncome(Long monthlyIncome) {
		this.monthlyIncome = monthlyIncome;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public String getMemberName() {
		return memberName;
	}
	public void setMemberName(String memberName) {
		this.memberName = memberName;
	}
	public String getActivityName() {
		return activityName;
	}
	public void setActivityName(String activityName) {
		this.activityName = activityName;
	}
	public Long getIndex() {
		return index;
	}
	public void setIndex(Long index) {
		this.index = index;
	}
	
	public String getCategoryName() {
		return categoryName;
	}
	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}
	public String getSubCategoryName() {
		return subCategoryName;
	}
	public void setSubCategoryName(String subCategoryName) {
		this.subCategoryName = subCategoryName;
	}
	public LocationBean getLocation() {
		return location;
	}
	public void setLocation(LocationBean location) {
		this.location = location;
	}
}
