package com.mapit.sup.trade.dao;

import java.util.List;

public interface InventoryDao {

    List<Object[]> fetchInventoryProducts(
            Long categoryId, List<Long> subCategoryIds,List<Long> productMasterID, int page, int size
    );

    long countInventoryProducts(Long categoryId, List<Long> subCategoryIds,List<Long> productMasterIds);
}
