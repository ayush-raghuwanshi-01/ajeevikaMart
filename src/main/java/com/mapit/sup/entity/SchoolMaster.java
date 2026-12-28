package com.mapit.sup.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tbl_school_master")
public class SchoolMaster  extends Auditable implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name = "id")
	private Long schoolId ;
	
	@Column(name = "data_district_name") 
	private String dataDistrictName ; 
	
	@Column(name = "data_block_name") 
	private String dataBlockName ; 
	 
	@Column(name = "jsk_code")
	private Long  jskCode  ;
	 
	@Column(name = "jsk_name")
	private String jskName  ;
	 
	@Column(name = "school_name")
	private String schoolName  ;
	 
	@Column(name = "sch_code")
	private Long schCode  ;
	
	@Column(name = "data_localbody") 
	private String dataLocalbody  ;
	
	@Column(name = "data_zone_panchayat")
	private String dataZonePanchayat  ;
	 
	@Column(name = "data_village_ward")
	private String dataVillageWard ; 

	@Column(name = "rural_urban")
	private String ruralUrban  ;
	 
	@Column(name = "category")
	private String category  ;
	 
	 @Column(name = "demography_id")
	 private Long demographyId  ;
	 
	 @Column(name = "state_demography_id")
	 private Long stateDemographyId  ;
	 
	 @Column(name = "district_demography_id")
	 private Long districtDemographyId  ;
	 
	 @Column(name = "block_demography_id")
	 private Long blockDemographyId  ;
	 
	 @Column(name = "educationblock_demography_id")
	 private Long educationblockDemographyId  ;
	 
	 @Column(name = "localbody_demography_id")
	 private Long localbodyDemographyId  ;
	 
	 @Column(name = "is_urban")
	 private Long isUrban  ;
	 
	 @Column(name = "order_status_2020")
	 private String orderStatus2020;
	 
	 @Column(name = "authorized_person")
     private String authorizedPerson;
	 
	 @Column(name = "authorized_designation")
     private String authorizedDesignation;
	 
	 @Column(name = "authorized_mobile")
     private String authorizedMobile;
	 
	 @Column(name = "school_data_finalized")
     private Boolean schoolDataFinalized;
	 
	 @Column(name = "latitude")
     private Double latitude;
	 
	 @Column(name = "longitude")
     private Double longitude;
	 
	 @Column(name = "total_count")
	 private Long TotalCount;
	 
	 @Column(name = "male_count")
	 private Long MaleCount;
	 
	 @Column(name = "female_count")
	 private Long FemaleCount;

	 @Column(name = "session_id")
	 private Long sessionId;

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

	public Long getDemographyId() {
		return demographyId;
	}

	public void setDemographyId(Long demographyId) {
		this.demographyId = demographyId;
	}

	public Long getDistrictDemographyId() {
		return districtDemographyId;
	}

	public void setDistrictDemographyId(Long districtDemographyId) {
		this.districtDemographyId = districtDemographyId;
	}

	public Long getBlockDemographyId() {
		return blockDemographyId;
	}

	public void setBlockDemographyId(Long blockDemographyId) {
		this.blockDemographyId = blockDemographyId;
	}

	public Long getLocalbodyDemographyId() {
		return localbodyDemographyId;
	}

	public void setLocalbodyDemographyId(Long localbodyDemographyId) {
		this.localbodyDemographyId = localbodyDemographyId;
	}

	public Long getIsUrban() {
		return isUrban;
	}

	public void setIsUrban(Long isUrban) {
		this.isUrban = isUrban;
	}

	public Long getSchoolId() {
		return schoolId;
	}

	public void setSchoolId(Long schoolId) {
		this.schoolId = schoolId;
	}

	public Long getStateDemographyId() {
		return stateDemographyId;
	}

	public void setStateDemographyId(Long stateDemographyId) {
		this.stateDemographyId = stateDemographyId;
	}

	public String getOrderStatus2020() {
		return orderStatus2020;
	}

	public void setOrderStatus2020(String orderStatus2020) {
		this.orderStatus2020 = orderStatus2020;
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

	public Long getEducationblockDemographyId() {
		return educationblockDemographyId;
	}

	public void setEducationblockDemographyId(Long educationblockDemographyId) {
		this.educationblockDemographyId = educationblockDemographyId;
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

	public Long getSessionId() {
		return sessionId;
	}

	public void setSessionId(Long sessionId) {
		this.sessionId = sessionId;
	}
	
}
