package com.mapit.sup.trade.dto;

public class CustomerAddressDto {

		
		private Long userId;
		
		private Long customerId;
		
	    private Long stateId;

	
	    private String stateName;


	    private Long districtId;

	  
	    private String districtName;


	    private String city;


	    private String pinCode;

	    private String postofficeName;

	
	    private String fullAddress;



	    public CustomerAddressDto() {
	    }
	    
	    

	    public Long getUserId() {
			return userId;
		}



		public void setUserId(Long userId) {
			this.userId = userId;
		}



		public Long getCustomerId() {
			return customerId;
		}



		public void setCustomerId(Long customerId) {
			this.customerId = customerId;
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

	    public String getPostofficeName() {
	        return postofficeName;
	    }

	    public void setPostofficeName(String postofficeName) {
	        this.postofficeName = postofficeName;
	    }

	    public String getFullAddress() {
	        return fullAddress;
	    }

	    public void setFullAddress(String fullAddress) {
	        this.fullAddress = fullAddress;
	    }
	}

