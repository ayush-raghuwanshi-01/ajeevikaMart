package com.mapit.sup.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name = "demography")
public class Demography {
	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name = "demographyid")
	private Long demoGraphyId;
	
	@Column(name = "demographytypeid")
	private Long demoGraphyTypeId;
	
	@Column(name = "parentdemographyid")
	private Long parentDemoGraphyTypeId;
	
	@Column(name = "demography_name_eng")
	private String demoGraphyNameEnglish;
	
	@Column(name = "demography_name_hi")
	private String demoGraphyNameHindi;
	
	@Column(name = "lgd_code")
	private String lgdCode;
	
	@Column(name = "latitude")
	private String latitude;
	
	@Column(name = "longitude")
	private String longitude;

	
	
	
	public Long getDemoGraphyId() {
		return demoGraphyId;
	}

	public void setDemoGraphyId(Long demoGraphyId) {
		this.demoGraphyId = demoGraphyId;
	}

	public Long getDemoGraphyTypeId() {
		return demoGraphyTypeId;
	}

	public void setDemoGraphyTypeId(Long demoGraphyTypeId) {
		this.demoGraphyTypeId = demoGraphyTypeId;
	}

	public Long getParentDemoGraphyTypeId() {
		return parentDemoGraphyTypeId;
	}

	public void setParentDemoGraphyTypeId(Long parentDemoGraphyTypeId) {
		this.parentDemoGraphyTypeId = parentDemoGraphyTypeId;
	}

	public String getDemoGraphyNameEnglish() {
		return demoGraphyNameEnglish;
	}

	public void setDemoGraphyNameEnglish(String demoGraphyNameEnglish) {
		this.demoGraphyNameEnglish = demoGraphyNameEnglish;
	}

	public String getDemoGraphyNameHindi() {
		return demoGraphyNameHindi;
	}

	public void setDemoGraphyNameHindi(String demoGraphyNameHindi) {
		this.demoGraphyNameHindi = demoGraphyNameHindi;
	}

	public String getLgdCode() {
		return lgdCode;
	}

	public void setLgdCode(String lgdCode) {
		this.lgdCode = lgdCode;
	}

	public String getLatitude() {
		return latitude;
	}

	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}

	public String getLongitude() {
		return longitude;
	}

	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}

	
}
