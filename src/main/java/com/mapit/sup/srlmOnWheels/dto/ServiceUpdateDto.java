package com.mapit.sup.srlmOnWheels.dto;

import lombok.Data;


public class ServiceUpdateDto {

    private Long providerServiceId;

    private String serviceDescription;

    private Double serviceCost;

	public Long getProviderServiceId() {
		return providerServiceId;
	}

	public void setProviderServiceId(Long providerServiceId) {
		this.providerServiceId = providerServiceId;
	}

	public String getServiceDescription() {
		return serviceDescription;
	}

	public void setServiceDescription(String serviceDescription) {
		this.serviceDescription = serviceDescription;
	}

	public Double getServiceCost() {
		return serviceCost;
	}

	public void setServiceCost(Double serviceCost) {
		this.serviceCost = serviceCost;
	}
    
    
}
