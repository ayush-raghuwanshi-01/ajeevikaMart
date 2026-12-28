package com.mapit.sup.ws;

public class SchoolClassDetailsResponseBean {
	
	private Long classTypeId;
	private Long girls;
	private Long boys;
	private Long totalCount;
	private String displayClass;
	public Long getClassTypeId() {
		return classTypeId;
	}
	public void setClassTypeId(Long classTypeId) {
		this.classTypeId = classTypeId;
	}
	public Long getGirls() {
		return girls;
	}
	public void setGirls(Long girls) {
		this.girls = girls;
	}
	public Long getBoys() {
		return boys;
	}
	public void setBoys(Long boys) {
		this.boys = boys;
	}
	public Long getTotalCount() {
		return totalCount;
	}
	public void setTotalCount(Long totalCount) {
		this.totalCount = totalCount;
	}
	public String getDisplayClass() {
		return displayClass;
	}
	public void setDisplayClass(String displayClass) {
		this.displayClass = displayClass;
	}

}
