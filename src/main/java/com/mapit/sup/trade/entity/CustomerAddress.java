package com.mapit.sup.trade.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;

/**
 * 
 */
@Entity
@Table(name = "tbl_customers_address")
public class CustomerAddress implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @JoinColumn(name = "customer_id")
    private Long customerId;

   
    @JoinColumn(name = "user_id")
    private Long userId;


    @Column(name = "state_id")
    private Long stateId;

    @Column(name = "state_name", length = 150)
    private String stateName;

    @Column(name = "district_id")
    private Long districtId;

    @Column(name = "district_name", length = 150)
    private String districtName;

    @Column(name = "city", length = 150)
    private String city;

    @Column(name = "pin_code", length = 20)
    private String pinCode;

    @Column(name = "postoffice_name", length = 150)
    private String postOfficeName;

    @Column(name = "full_address", length = 255)
    private String fullAddress;

    @Column(name = "is_active")
    private Boolean isActive;
    
    public CustomerAddress() {
    }
  
    
    public Boolean getIsActive() {
		return isActive;
	}




	public void setIsActive(Boolean isActive) {
		this.isActive = isActive;
	}


	public void setId(Long id) {
		this.id = id;
	}




	public Long getId() {
        return id;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long  customerId) {
        this.customerId = customerId;
    }

    public Long  getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getStateId() {
        return stateId;
    }

    public void setStateId(Long stateId) {
        this.stateId = stateId;
    }

    public String getStateName() {
        return stateName;
    }

    public void setStateName(String stateName) {
        this.stateName = stateName;
    }

    public Long getDistrictId() {
        return districtId;
    }

    public void setDistrictId(Long districtId) {
        this.districtId = districtId;
    }

    public String getDistrictName() {
        return districtName;
    }

    public void setDistrictName(String districtName) {
        this.districtName = districtName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPinCode() {
        return pinCode;
    }

    public void setPinCode(String pinCode) {
        this.pinCode = pinCode;
    }

    public String getPostOfficeName() {
        return postOfficeName;
    }

    public void setPostOfficeName(String postOfficeName) {
        this.postOfficeName = postOfficeName;
    }

    public String getFullAddress() {
        return fullAddress;
    }

    public void setFullAddress(String fullAddress) {
        this.fullAddress = fullAddress;
    }
}