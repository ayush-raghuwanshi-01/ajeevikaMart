package com.mapit.sup.trade.service;

import java.util.List;

import com.mapit.sup.trade.dto.CategorySalesDTO;

public interface SaleService {

	List<CategorySalesDTO> getTopNCategories(String compQuery);

	List<CategorySalesDTO> getSHGTopNCategories(Long sHGCODE);
}
