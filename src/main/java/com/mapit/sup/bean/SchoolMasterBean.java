package com.mapit.sup.bean;

import java.util.List;

public class SchoolMasterBean {
	private Long index;
	
	private List<SchoolClassDetailsBean> schoolClassDetails;
	private List<SchoolClassSizeDetailsBean> schoolClassSize;
	private Long schoolId ;
	
	private String dataDistrictName ; 
	
	private String dataBlockName ; 
	 
	private Long  jskCode  ;
	 
	private String jskName  ;
	 
	private String schoolName  ;
	 
	private Long schCode  ;
	
	private String dataLocalbody  ;
	
	private String dataZonePanchayat  ;
	 
	private String dataVillageWard ; 
	 
	private String ruralUrban  ;
	 
	private String category  ;
	
    private LocationBean location;	
    
    private Long isUrban  ;
	
    private String orderStatus2020;
    private Long TotalCount;
    private Long MaleCount;
    private Long FemaleCount;
    private String authorizedPerson;
    
    private String authorizedDesignation;
    
    private String authorizedMobile;
    
    private Boolean schoolDataFinalized;
	
    private String isPermissionToPlaceOrder;
    
    private String isPermissionToFinalizeSchool;
    
    private Double latitude;
    private Double longitude;
    
    private String mapLocationTitle;
    private Double distanceFromCenter;
    
    private Long sessionId;
    
    private String sessionName;
    
    private SchoolSessionDetailConfigBean schSsnDtlConfigBean;
    
   // private double isPermissionToFinalizeSchool;
	
	public Long getIndex() {
		return index;
	}
	public void setIndex(Long index) {
		this.index = index;
	}
	public List<SchoolClassDetailsBean> getSchoolClassDetails() {
		return schoolClassDetails;
	}
	public void setSchoolClassDetails(List<SchoolClassDetailsBean> schoolClassDetails) {
		this.schoolClassDetails = schoolClassDetails;
	}
	public Long getSchoolId() {
		return schoolId;
	}
	public void setSchoolId(Long schoolId) {
		this.schoolId = schoolId;
	}
	public String getDataDistrictName() {
		return dataDistrictName;
	}
	public void setDataDistrictName(String dataDistrictName) {
		this.dataDistrictName = dataDistrictName;
	}
	public String getDataBlockName() {
		return dataBlockName;
	}
	public void setDataBlockName(String dataBlockName) {
		this.dataBlockName = dataBlockName;
	}
	public Long getJskCode() {
		return jskCode;
	}
	public void setJskCode(Long jskCode) {
		this.jskCode = jskCode;
	}
	public String getJskName() {
		return jskName;
	}
	public void setJskName(String jskName) {
		this.jskName = jskName;
	}
	public String getSchoolName() {
		return schoolName;
	}
	public void setSchoolName(String schoolName) {
		this.schoolName = schoolName;
	}
	public Long getSchCode() {
		return schCode;
	}
	public void setSchCode(Long schCode) {
		this.schCode = schCode;
	}
	public String getDataLocalbody() {
		return dataLocalbody;
	}
	public void setDataLocalbody(String dataLocalbody) {
		this.dataLocalbody = dataLocalbody;
	}
	public String getDataZonePanchayat() {
		return dataZonePanchayat;
	}
	public void setDataZonePanchayat(String dataZonePanchayat) {
		this.dataZonePanchayat = dataZonePanchayat;
	}
	public String getDataVillageWard() {
		return dataVillageWard;
	}
	public void setDataVillageWard(String dataVillageWard) {
		this.dataVillageWard = dataVillageWard;
	}
	public String getRuralUrban() {
		return ruralUrban;
	}
	public void setRuralUrban(String ruralUrban) {
		this.ruralUrban = ruralUrban;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public LocationBean getLocation() {
		return location;
	}
	public void setLocation(LocationBean location) {
		this.location = location;
	}
	public Long getIsUrban() {
		return isUrban;
	}
	public List<SchoolClassSizeDetailsBean> getSchoolClassSize() {
		return schoolClassSize;
	}
	public void setSchoolClassSize(List<SchoolClassSizeDetailsBean> schoolClassSize) {
		this.schoolClassSize = schoolClassSize;
	}
	public void setIsUrban(Long isUrban) {
		this.isUrban = isUrban;
	}
	public String getOrderStatus2020() {
		return orderStatus2020;
	}
	public void setOrderStatus2020(String orderStatus2020) {
		this.orderStatus2020 = orderStatus2020;
	}
	public Long getTotalCount() {
		return TotalCount;
	}
	public void setTotalCount(Long totalCount) {
		TotalCount = totalCount;
	}
	public Long getMaleCount() {
		return MaleCount;
	}
	public void setMaleCount(Long maleCount) {
		MaleCount = maleCount;
	}
	public Long getFemaleCount() {
		return FemaleCount;
	}
	public void setFemaleCount(Long femaleCount) {
		FemaleCount = femaleCount;
	}
    public String getAuthorizedPerson() {
        return authorizedPerson;
    }
    public void setAuthorizedPerson(String authorizedPerson) {
        this.authorizedPerson = authorizedPerson;
    }
    public String getAuthorizedDesignation() {
        return authorizedDesignation;
    }
    public void setAuthorizedDesignation(String authorizedDesignation) {
        this.authorizedDesignation = authorizedDesignation;
    }
    public String getAuthorizedMobile() {
        return authorizedMobile;
    }
    public void setAuthorizedMobile(String authorizedMobile) {
        this.authorizedMobile = authorizedMobile;
    }
    public Boolean getSchoolDataFinalized() {
        return schoolDataFinalized;
    }
    public void setSchoolDataFinalized(Boolean schoolDataFinalized) {
        this.schoolDataFinalized = schoolDataFinalized;
    }
	public String getIsPermissionToPlaceOrder() {
		return isPermissionToPlaceOrder;
	}
	public void setIsPermissionToPlaceOrder(String isPermissionToPlaceOrder) {
		this.isPermissionToPlaceOrder = isPermissionToPlaceOrder;
	}
	public String getIsPermissionToFinalizeSchool() {
		return isPermissionToFinalizeSchool;
	}
	public void setIsPermissionToFinalizeSchool(String isPermissionToFinalizeSchool) {
		this.isPermissionToFinalizeSchool = isPermissionToFinalizeSchool;
	}
	public Double getLatitude() {
		return latitude;
	}
	public void setLatitude(Double latitude) {
		this.latitude = latitude;
	}
	public Double getLongitude() {
		return longitude;
	}
	public void setLongitude(Double longitude) {
		this.longitude = longitude;
	}
	public String getMapLocationTitle() {
		return mapLocationTitle;
	}
	public void setMapLocationTitle(String mapLocationTitle) {
		this.mapLocationTitle = mapLocationTitle;
	}
	public Double getDistanceFromCenter() {
		return distanceFromCenter;
	}
	public void setDistanceFromCenter(Double distanceFromCenter) {
		this.distanceFromCenter = distanceFromCenter;
	}
	public Long getSessionId() {
		return sessionId;
	}
	public void setSessionId(Long sessionId) {
		this.sessionId = sessionId;
	}
	public SchoolSessionDetailConfigBean getSchSsnDtlConfigBean() {
		return schSsnDtlConfigBean;
	}
	public void setSchSsnDtlConfigBean(SchoolSessionDetailConfigBean schSsnDtlConfigBean) {
		this.schSsnDtlConfigBean = schSsnDtlConfigBean;
	}
	public String getSessionName() {
		return sessionName;
	}
	public void setSessionName(String sessionName) {
		this.sessionName = sessionName;
	}
}
