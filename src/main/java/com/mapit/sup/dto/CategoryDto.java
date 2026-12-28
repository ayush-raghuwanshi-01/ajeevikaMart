package com.mapit.sup.dto;

import jakarta.validation.constraints.Size;

import jakarta.validation.constraints.NotBlank;

public class CategoryDto {

    private Long categoryId;
    private Long parentCategoryId;

    @NotBlank(message = "Category name is required")
    @Size(min = 3, message = "Category name must be at least 3 characters")
    private String categoryName;

    private String categoryCode;
    private Boolean isActive;
    private Integer displayOrder;
    private String description;

    public CategoryDto() {
    }

	public Long getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(Long categoryId) {
		this.categoryId = categoryId;
	}

	public Long getParentCategoryId() {
		return parentCategoryId;
	}

	public void setParentCategoryId(Long parentCategoryId) {
		this.parentCategoryId = parentCategoryId;
	}

	public String getCategoryName() {
		return categoryName;
	}

	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}

	public String getCategoryCode() {
		return categoryCode;
	}

	public void setCategoryCode(String categoryCode) {
		this.categoryCode = categoryCode;
	}

	public Boolean getIsActive() {
		return isActive;
	}

	public void setIsActive(Boolean isActive) {
		this.isActive = isActive;
	}

	public Integer getDisplayOrder() {
		return displayOrder;
	}

	public void setDisplayOrder(Integer displayOrder) {
		this.displayOrder = displayOrder;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
    
}
