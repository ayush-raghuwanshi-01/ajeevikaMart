package com.mapit.sup.trade.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import com.mapit.sup.entity.Auditable;

@Entity
@Table(name="srlm_shg_member_activity")
public class ShgSrlmMemberActivity extends Auditable implements Serializable {
	
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name="id")
	private Long id;
	
	@Column(name="shg_group_code")
	private String shgGroupCode;
	
	@Column(name="shg_member_name")
	private String memberName;
	
	@Column(name="shg_member_code")
	private Long memberCode;
	
	@Column(name="activity_id")
	private Long activityId;
	
	@Column(name="activity_pic_1")
	private String activityPic1;
	
	@Column(name="activity_pic_2")
	private String activityPic2;
	
	@Column(name="activity_pic_3")
	private String activityPic3;

	@Column(name="category_id")
	private Long categoryId;
	
	@Column(name="sub_category_id")
	private String subCategoryId;
	
	@Column(name="monthly_income")
	private String monthlyIncome;
	
	@Column(name="description")
	private String description;
	
	@Column(name="remark")
	private String remark;
	
	@Column(name="is_active")
	private String isActive;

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

	public String getActivityPic1() {
		return activityPic1;
	}

	public void setActivityPic1(String activityPic1) {
		this.activityPic1 = activityPic1;
	}

	public String getActivityPic2() {
		return activityPic2;
	}

	public void setActivityPic2(String activityPic2) {
		this.activityPic2 = activityPic2;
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

	public String getMonthlyIncome() {
		return monthlyIncome;
	}

	public void setMonthlyIncome(String monthlyIncome) {
		this.monthlyIncome = monthlyIncome;
	}

	public String getDescription() {
		return description;
	}

	public String getMemberName() {
		return memberName;
	}

	public void setMemberName(String memberName) {
		this.memberName = memberName;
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
	public String getActivityPic3() {
		return activityPic3;
	}

	public String getIsActive() {
		return isActive;
	}

	public void setIsActive(String isActive) {
		this.isActive = isActive;
	}

	public void setActivityPic3(String activityPic3) {
		this.activityPic3 = activityPic3;
	}
	
}
