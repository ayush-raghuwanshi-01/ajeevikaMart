package com.mapit.sup.entity;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "tbl_shg_gst_details")
public class ShgGstDetails implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "shg_registration_id")
    private Integer shgRegistrationId;

    @Column(name = "gst_number", length = 15)
    private String gstNumber;

    @Column(name = "constitution_of_business")
    private String constitutionOfBusiness;

    @Column(name = "legal_name")
    private String legalName;

    @Column(name = "trade_name")
    private String tradeName;

    @Column(name = "last_updated_date")
    private String lastUpdatedDate;

    @Column(name = "registration_date")
    private String registrationDate;

    @Column(name = "building_name")
    private String buildingName;
    
    @Column(name = "building_number")
    private String buildingNumber;
    
    @Column(name = "district")
    private String district;
    
    @Column(name = "location")
    private String location;
    
    @Column(name = "pincode")
    private String pincode;
    
    @Column(name = "state")
    private String state;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getShgRegistrationId() {
		return shgRegistrationId;
	}

	public void setShgRegistrationId(Integer shgRegistrationId) {
		this.shgRegistrationId = shgRegistrationId;
	}

	public String getGstNumber() {
		return gstNumber;
	}

	public void setGstNumber(String gstNumber) {
		this.gstNumber = gstNumber;
	}

	public String getConstitutionOfBusiness() {
		return constitutionOfBusiness;
	}

	public void setConstitutionOfBusiness(String constitutionOfBusiness) {
		this.constitutionOfBusiness = constitutionOfBusiness;
	}

	public String getLegalName() {
		return legalName;
	}

	public void setLegalName(String legalName) {
		this.legalName = legalName;
	}

	public String getTradeName() {
		return tradeName;
	}

	public void setTradeName(String tradeName) {
		this.tradeName = tradeName;
	}

	public String getLastUpdatedDate() {
		return lastUpdatedDate;
	}

	public void setLastUpdatedDate(String lastUpdatedDate) {
		this.lastUpdatedDate = lastUpdatedDate;
	}

	public String getRegistrationDate() {
		return registrationDate;
	}

	public void setRegistrationDate(String registrationDate) {
		this.registrationDate = registrationDate;
	}

	public String getBuildingName() {
		return buildingName;
	}

	public void setBuildingName(String buildingName) {
		this.buildingName = buildingName;
	}

	public String getBuildingNumber() {
		return buildingNumber;
	}

	public void setBuildingNumber(String buildingNumber) {
		this.buildingNumber = buildingNumber;
	}

	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getPincode() {
		return pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

   
}