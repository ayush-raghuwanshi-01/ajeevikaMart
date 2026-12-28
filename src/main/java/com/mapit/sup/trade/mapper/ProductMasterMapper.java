package com.mapit.sup.trade.mapper;

import com.mapit.sup.trade.dto.ProductMasterDTO;
import com.mapit.sup.trade.entity.ProductMaster;

public class ProductMasterMapper {

    public static ProductMasterDTO toDTO(ProductMaster e) {

        if (e == null) {
            return null;
        }

        ProductMasterDTO d = new ProductMasterDTO();

        d.setId(e.getId());
        d.setProductCode(e.getProductCode());
        d.setProductName(e.getProductName());
        d.setHindiName(e.getProductNameHindi());

        // Category Mapping (Null-safe)
        if (e.getCategory() != null) {
            d.setCategoryId(e.getCategory().getId());
            d.setCategoryName(e.getCategory().getCategoryName());
            d.setCategoryNameHindi(e.getCategory().getCategoryNameHindi());
        } else {
            d.setCategoryId(null);
        }

        d.setMetaTitle(e.getMetaTitle());
        d.setMetaDescription(e.getMetaDescription());
        d.setMetaKeywords(e.getMetaKeywords());
        d.setIsEnabled(e.getIsEnabled());

        d.setDefaultAmount(e.getDefaultAmount());
        d.setIsShg(e.getIsSHG());

        // Auditable fields
        d.setCreatedBy(e.getCreatedBy());
        d.setModifiedBy(e.getModifiedBy());

        if (e.getCreatedDate() != null) {
            d.setCreatedDate(e.getCreatedDate().toString());
        }

        if (e.getModifiedDate() != null) {
            d.setModifiedDate(e.getModifiedDate().toString());
        }

        return d;
    }
}
