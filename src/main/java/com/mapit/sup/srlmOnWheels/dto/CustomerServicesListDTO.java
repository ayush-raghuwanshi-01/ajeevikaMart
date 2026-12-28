package com.mapit.sup.srlmOnWheels.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({
    "serviceId",
    "serviceName",
    "providerCount",
    "districtId",
    "districtName",
    "categoryId",
    "categoryName",
    "subCategoryId",
    "subCategoryName"
})
public class CustomerServicesListDTO {
	   private Long serviceId;
	    private String serviceName;

	    private Long categoryId;
	    private String categoryName;

	    private Long subCategoryId;
	    private String subCategoryName;

	    private Long providerCount;

	    private Long districtId;
	    private String districtName;



		public Long getServiceId() {
			return serviceId;
		}

		public void setServiceId(Long serviceId) {
			this.serviceId = serviceId;
		}

		public String getServiceName() {
			return serviceName;
		}

		public void setServiceName(String serviceName) {
			this.serviceName = serviceName;
		}

		public Long getCategoryId() {
			return categoryId;
		}

		public void setCategoryId(Long categoryId) {
			this.categoryId = categoryId;
		}

		public String getCategoryName() {
			return categoryName;
		}

		public void setCategoryName(String categoryName) {
			this.categoryName = categoryName;
		}

		public Long getSubCategoryId() {
			return subCategoryId;
		}

		public void setSubCategoryId(Long subCategoryId) {
			this.subCategoryId = subCategoryId;
		}

		public String getSubCategoryName() {
			return subCategoryName;
		}

		public void setSubCategoryName(String subCategoryName) {
			this.subCategoryName = subCategoryName;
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

		public Long getProviderCount() {
			return providerCount;
		}

		public void setProviderCount(Long providerCount) {
			this.providerCount = providerCount;
		}
	    
	    
	    
	    
}
