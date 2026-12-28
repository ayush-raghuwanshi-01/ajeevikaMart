package com.mapit.sup.trade.mapper;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.mapit.sup.trade.dto.InventoryDTO;
import com.mapit.sup.trade.entity.Inventory;
import com.mapit.sup.trade.serviceimpl.InventoryServiceImpl;

public class InventoryMapper {
	
	public static final Logger logger = LoggerFactory.getLogger(InventoryMapper.class);

	public static InventoryDTO toDTO(Inventory e) {
		
		  logger.info("InventoryMapper started for inventory id={}", e.getId());

		    if (e.getFinancialYear() == null) {
		        logger.error("Financial Year is NULL for inventory id={}", e.getId());
		    } else {
		        logger.info("Financial Year ID={}", e.getFinancialYear().getId());
		    } 
		    
		    
		InventoryDTO d = new InventoryDTO();
		d.id = e.getId();
		d.warehouseId = e.getWarehouseId();
		d.productMasterId = e.getProductMasterId();
		d.productMappingId = e.getProductMappingId();
		d.categoryId = e.getCategoryId();
		d.subCategoryId = e.getSubCategoryId();
		d.supplierId = e.getSupplierId();
		d.supplierEntityType = e.getSupplierEntityType();
		d.uomId = e.getUomId();
		d.batchNo = e.getBatchNo();
		d.hsnCode = e.getHsnCode();
		d.gstSgstPercent = e.getGstSgstPercent();
		d.gstCgstPercent = e.getGstCgstPercent();
		d.gstIgstPercent = e.getGstIgstPercent();
		d.mrp = e.getMrp();
		d.msp = e.getMsp();
		d.salePrice = e.getSalePrice();
		d.discountPercent = e.getDiscountPercent();
		d.quantityTotal = e.getQuantityTotal();
		d.minQuantity = e.getMinQuantity();
		d.maxQuantity = e.getMaxQuantity();
		d.quantityReserved = e.getQuantityReserved();
		Double available = e.getQuantityAvailable() == null ? 0d : e.getQuantityAvailable();
		d.quantityAvailable = available < 0 ? 0d : available;
		
		 d.discountAmount = e.getDiscountAmount();
	        d.gstCgstAmount = e.getGstCgstAmount();
	        d.gstSgstAmount = e.getGstSgstAmount();
	        d.gstIgstAmount = e.getGstIgstAmount();
	        d.gstTotalAmount = e.getGstTotalAmount();
		
		d.imageUrl1 = e.getImageUrl1();
		d.imageUrl2 = e.getImageUrl2();
		d.imageUrl3 = e.getImageUrl3();
		d.imageUrl4 = e.getImageUrl4();
		d.imageUrl5 = e.getImageUrl5();

		d.packageLength = e.getPackageLength();
		d.packageWidth = e.getPackageWidth();
		d.packageHeight = e.getPackageHeight();
		d.packageWeight = e.getPackageWeight();
		d.dimensionUnit = e.getDimensionUnit();
		d.weightUnit = e.getWeightUnit();
		d.flipkartProductLink = e.getFlipkartProductLink();
		d.amazonProductLink = e.getAmazonProductLink();
		d.otherEcommerceLink = e.getOtherEcommerceLink();
		
		logger.info("Financial year: {}", e.getFinancialYear());
		d.financialYearId = e.getFinancialYear().getId();
		d.financialYear = e.getFinancialYear().getFinancialYear();
		return d;
	}
	
	
	public static InventoryDTO toDTOData(Inventory e) {
		
		  logger.info("InventoryMapper started for inventory id={}", e.getId());

		    if (e.getFinancialYear() == null) {
		        logger.error("Financial Year is NULL for inventory id={}", e.getId());
		    } else {
		        logger.info("Financial Year ID={}", e.getFinancialYear().getId());
		    } 
		    
		    
		InventoryDTO d = new InventoryDTO();
		d.id = e.getId();
		d.warehouseId = e.getWarehouseId();
		d.productMasterId = e.getProductMasterId();
		d.productMappingId = e.getProductMappingId();
		d.categoryId = e.getCategoryId();
		d.subCategoryId = e.getSubCategoryId();
		d.supplierId = e.getSupplierId();
		d.supplierEntityType = e.getSupplierEntityType();
		d.uomId = e.getUomId();
		d.batchNo = e.getBatchNo();
		d.hsnCode = e.getHsnCode();
		d.gstSgstPercent = e.getGstSgstPercent();
		d.gstCgstPercent = e.getGstCgstPercent();
		d.gstIgstPercent = e.getGstIgstPercent();
		d.mrp = e.getMrp();
		d.msp = e.getMsp();
		d.salePrice = e.getSalePrice();
		d.discountPercent = e.getDiscountPercent();
		d.quantityTotal = e.getQuantityTotal();
		d.minQuantity = e.getMinQuantity();
		d.maxQuantity = e.getMaxQuantity();
		d.quantityReserved = e.getQuantityReserved();
		Double available = e.getQuantityAvailable() == null ? 0d : e.getQuantityAvailable();
		d.quantityAvailable = available < 0 ? 0d : available;
		
		 d.discountAmount = e.getDiscountAmount();
	        d.gstCgstAmount = e.getGstCgstAmount();
	        d.gstSgstAmount = e.getGstSgstAmount();
	        d.gstIgstAmount = e.getGstIgstAmount();
	        d.gstTotalAmount = e.getGstTotalAmount();
		
		d.imageUrl1 = e.getImageUrl1();
		d.imageUrl2 = e.getImageUrl2();
		d.imageUrl3 = e.getImageUrl3();
		d.imageUrl4 = e.getImageUrl4();
		d.imageUrl5 = e.getImageUrl5();

		d.packageLength = e.getPackageLength();
		d.packageWidth = e.getPackageWidth();
		d.packageHeight = e.getPackageHeight();
		d.packageWeight = e.getPackageWeight();
		d.dimensionUnit = e.getDimensionUnit();
		d.weightUnit = e.getWeightUnit();
		d.flipkartProductLink = e.getFlipkartProductLink();
		d.amazonProductLink = e.getAmazonProductLink();
		d.otherEcommerceLink = e.getOtherEcommerceLink();
		
		logger.info("Financial year: {}", e.getFinancialYear());
		d.financialYearId = e.getFinancialYear().getId();
		d.financialYear = e.getFinancialYear().getFinancialYear();
		return d;
	}
}
