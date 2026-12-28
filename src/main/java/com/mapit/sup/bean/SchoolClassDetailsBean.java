package com.mapit.sup.bean;

public class SchoolClassDetailsBean {

	private Long index;
	
	private Long classId ;
	
	private Long schoolCode ;
	
	private Long classTypeId ;
	
	private Long totalCount ;
	
	private Long maleCount ;
	
	private Long femaleCount ;
	
	private String displayClass;
	
	private String gender;
	
	private String orderStatus2020;
	
	private String isChecked = "N";
	
	private Long sessionId;

	public String getIsChecked() {
		return isChecked;
	}

	public void setIsChecked(String isChecked) {
		this.isChecked = isChecked;
	}

	public Long getIndex() {
		return index;
	}

	public void setIndex(Long index) {
		this.index = index;
	}

	public Long getClassId() {
		return classId;
	}

	public void setClassId(Long classId) {
		this.classId = classId;
	}

	public Long getSchoolCode() {
		return schoolCode;
	}

	public void setSchoolCode(Long schoolCode) {
		this.schoolCode = schoolCode;
	}

	public Long getClassTypeId() {
		return classTypeId;
	}

	public void setClassTypeId(Long classTypeId) {
		this.classTypeId = classTypeId;
	}

	public Long getTotalCount() {
		return totalCount;
	}

	public void setTotalCount(Long totalCount) {
		this.totalCount = totalCount;
	}

	public Long getMaleCount() {
		return maleCount;
	}

	public void setMaleCount(Long maleCount) {
		this.maleCount = maleCount;
	}

	public Long getFemaleCount() {
		return femaleCount;
	}

	public void setFemaleCount(Long femaleCount) {
		this.femaleCount = femaleCount;
	}

    public String getDisplayClass() {
        return displayClass;
    }

    public void setDisplayClass(String displayClass) {
        this.displayClass = displayClass;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

	public String getOrderStatus2020() {
		return orderStatus2020;
	}

	public void setOrderStatus2020(String orderStatus2020) {
		this.orderStatus2020 = orderStatus2020;
	}

	public Long getSessionId() {
		return sessionId;
	}

	public void setSessionId(Long sessionId) {
		this.sessionId = sessionId;
	}
	
	
}
