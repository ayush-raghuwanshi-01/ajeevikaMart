package com.mapit.sup.srlmOnWheels.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.math.BigDecimal;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ServiceDetailsDto {

    private Long serviceId;
    private String serviceName;
    private String serviceDescription;
    private String status;

    private Long categoryId;
    private String categoryName;
    private String categoryNameHi;
    private BigDecimal categoryPrice;
    private BigDecimal categorySgst;
    private BigDecimal categoryCgst;
    private BigDecimal categoryIgst;

    private Long subcategoryId;
    private String subcategoryName;
    private String subcategoryNameHi;
    private BigDecimal subcategoryPrice;
    private BigDecimal subcategorySgst;
    private BigDecimal subcategoryCgst;
    private BigDecimal subcategoryIgst;
    private Double serviceSubscriptionAmount;
    private Double serviceGstPercent;


    public ServiceDetailsDto() {}

 
    public ServiceDetailsDto(
            Long serviceId,
            String serviceName,
            String serviceDescription,
            String status,
            Double serviceSubscriptionAmount,
            Double serviceGstPercent,

            Long categoryId,
            String categoryName,
            String categoryNameHi,
            BigDecimal categoryPrice,
            BigDecimal categorySgst,
            BigDecimal categoryCgst,
            BigDecimal categoryIgst,

            Long subcategoryId,
            String subcategoryName,
            String subcategoryNameHi,
            BigDecimal subcategoryPrice,
            BigDecimal subcategorySgst,
            BigDecimal subcategoryCgst,
            BigDecimal subcategoryIgst
    ) {

        this.serviceId = serviceId;
        this.serviceName = serviceName;
        this.serviceDescription = serviceDescription;
        this.status = status;

        this.serviceSubscriptionAmount = serviceSubscriptionAmount;
        this.serviceGstPercent = serviceGstPercent;

        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.categoryNameHi = categoryNameHi;
        this.categoryPrice = categoryPrice;
        this.categorySgst = categorySgst;
        this.categoryCgst = categoryCgst;
        this.categoryIgst = categoryIgst;

        this.subcategoryId = subcategoryId;
        this.subcategoryName = subcategoryName;
        this.subcategoryNameHi = subcategoryNameHi;
        this.subcategoryPrice = subcategoryPrice;
        this.subcategorySgst = subcategorySgst;
        this.subcategoryCgst = subcategoryCgst;
        this.subcategoryIgst = subcategoryIgst;
    }

	//getter and setters-


    public Long getServiceId() {
        return serviceId;
    }

    public Double getServiceSubscriptionAmount() {
		return serviceSubscriptionAmount;
	}


	public void setServiceSubscriptionAmount(Double serviceSubscriptionAmount) {
		this.serviceSubscriptionAmount = serviceSubscriptionAmount;
	}


	public Double getServiceGstPercent() {
		return serviceGstPercent;
	}


	public void setServiceGstPercent(Double serviceGstPercent) {
		this.serviceGstPercent = serviceGstPercent;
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

    public String getServiceDescription() {
        return serviceDescription;
    }

    public void setServiceDescription(String serviceDescription) {
        this.serviceDescription = serviceDescription;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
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

    public String getCategoryNameHi() {
        return categoryNameHi;
    }

    public void setCategoryNameHi(String categoryNameHi) {
        this.categoryNameHi = categoryNameHi;
    }

    public BigDecimal getCategoryPrice() {
        return categoryPrice;
    }

    public void setCategoryPrice(BigDecimal categoryPrice) {
        this.categoryPrice = categoryPrice;
    }

    public BigDecimal getCategorySgst() {
        return categorySgst;
    }

    public void setCategorySgst(BigDecimal categorySgst) {
        this.categorySgst = categorySgst;
    }

    public BigDecimal getCategoryCgst() {
        return categoryCgst;
    }

    public void setCategoryCgst(BigDecimal categoryCgst) {
        this.categoryCgst = categoryCgst;
    }

    public BigDecimal getCategoryIgst() {
        return categoryIgst;
    }

    public void setCategoryIgst(BigDecimal categoryIgst) {
        this.categoryIgst = categoryIgst;
    }

    public Long getSubcategoryId() {
        return subcategoryId;
    }

    public void setSubcategoryId(Long subcategoryId) {
        this.subcategoryId = subcategoryId;
    }

    public String getSubcategoryName() {
        return subcategoryName;
    }

    public void setSubcategoryName(String subcategoryName) {
        this.subcategoryName = subcategoryName;
    }

    public String getSubcategoryNameHi() {
        return subcategoryNameHi;
    }

    public void setSubcategoryNameHi(String subcategoryNameHi) {
        this.subcategoryNameHi = subcategoryNameHi;
    }

    public BigDecimal getSubcategoryPrice() {
        return subcategoryPrice;
    }

    public void setSubcategoryPrice(BigDecimal subcategoryPrice) {
        this.subcategoryPrice = subcategoryPrice;
    }

    public BigDecimal getSubcategorySgst() {
        return subcategorySgst;
    }

    public void setSubcategorySgst(BigDecimal subcategorySgst) {
        this.subcategorySgst = subcategorySgst;
    }

    public BigDecimal getSubcategoryCgst() {
        return subcategoryCgst;
    }

    public void setSubcategoryCgst(BigDecimal subcategoryCgst) {
        this.subcategoryCgst = subcategoryCgst;
    }

    public BigDecimal getSubcategoryIgst() {
        return subcategoryIgst;
    }

    public void setSubcategoryIgst(BigDecimal subcategoryIgst) {
        this.subcategoryIgst = subcategoryIgst;
    }


}
