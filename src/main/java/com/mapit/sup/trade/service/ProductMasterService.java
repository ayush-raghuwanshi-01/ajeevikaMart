package com.mapit.sup.trade.service;

import java.util.List;
import java.util.Map;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.data.domain.Pageable;

import com.mapit.sup.bean.ResponseObject;
import com.mapit.sup.trade.bean.ListBean;
import com.mapit.sup.trade.bean.ProductMappingBean;
import com.mapit.sup.trade.bean.ProductMasterBean;
import com.mapit.sup.trade.bean.ShgSrlmMemberActivityBean;
import com.mapit.sup.trade.dto.CategoryWiseInventoryProductsDto;
import com.mapit.sup.trade.dto.CategoryWiseProductsDto;
import com.mapit.sup.trade.dto.DistrictProductCountDto;
import com.mapit.sup.trade.dto.ProductMasterDTO;

public interface ProductMasterService {

	List<ProductMasterBean> fetchMasterProducts(Long categoryId);

	ProductMasterBean getProductDetails(Long productId);

	List<ProductMasterBean> getProductMasterList(Long subCategoryId, String groupCode);

	String submitSHGProductMapping(ProductMappingBean productMappingBean);

	String submitEditSHGProductMapping(ProductMappingBean productMappingBean);

	String submitSHGMemberActivity(ShgSrlmMemberActivityBean memberActivityBean);

	List<ProductMasterBean> getProductMasterUsingCategoryStr(String categoryStr);

	List<ShgSrlmMemberActivityBean> getViewMemberActivity(String memberCode);

	ListBean getAllProducts(Pageable pageable, String searchBoxVal, String status);

	ResponseObject addProduct(HttpServletRequest request, ProductMasterBean assetBean) throws Exception;

	List<ProductMasterBean> getProductList(List<Map<String, String>> searchMap);

	ProductMasterBean getProduct(String id);

	ResponseObject editProduct(HttpServletRequest request, ProductMasterBean productBean) throws Exception;

	ProductMasterDTO get(Long id);

	CategoryWiseProductsDto getAllProductsOfCategory(String categoryId);

	// *****************************
	public List<ProductMasterBean> getProductListByCategory(Long categoryId);

	// *****************************
    CategoryWiseInventoryProductsDto getInventoryProductsOfCategory(Long categoryId, List<Long> subCategoryIds,List<Long> productMasterId ,int page, int size);
    
  //******************rakesh***************************
  	List<ProductMasterBean> getProductMasterListByCategoryId(Long CategoryId);
  	List<DistrictProductCountDto> getDistrictWiseProductCounts(String userType, Long demoId);

  	List<DistrictProductCountDto> getSHGDistrictWiseProductCounts(Long sHGCODE);

}
