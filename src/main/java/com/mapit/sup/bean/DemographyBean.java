package com.mapit.sup.bean;

public class DemographyBean {
	
private Long demoGraphyId;
	
	
	private Long demoGraphyTypeId;
	
	
	private Long parentDemoGraphyTypeId;
	
	
	private String demoGraphyNameEnglish;
	
	
	private String demoGraphyNameHindi;
	
	private String lgdCode;
	
	private String latitude;
	
	private String longitude;

	
	private DemographyTypeBean demographyTypeBean;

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

	public DemographyTypeBean getDemographyTypeBean() {
		return demographyTypeBean;
	}

	public void setDemographyTypeBean(DemographyTypeBean demographyTypeBean) {
		this.demographyTypeBean = demographyTypeBean;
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
