package com.mapit.sup.trade.dto;

import java.util.List;

public class CategoryWiseInventoryProductsDto {
    public Long categoryId;
    public String categoryName;
    public String categoryNameHindi;

    public int page;
    public int size;
    public long totalElements;
    public int totalPages;

    public List<InventoryProductDTO> products;
}
