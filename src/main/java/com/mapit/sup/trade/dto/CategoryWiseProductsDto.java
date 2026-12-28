package com.mapit.sup.trade.dto;

import java.util.List;

public class CategoryWiseProductsDto {


    private Long categoryId;
    private String categoryName;
    private String categoryNameHindi;

    private List<ProductMasterDTO> products;

    // getters & setters
    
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

    public String getCategoryNameHindi() {
        return categoryNameHindi;
    }
    public void setCategoryNameHindi(String categoryNameHindi) {
        this.categoryNameHindi = categoryNameHindi;
    }

    public List<ProductMasterDTO> getProducts() {
        return products;
    }
    public void setProducts(List<ProductMasterDTO> products) {
        this.products = products;
    }
}

