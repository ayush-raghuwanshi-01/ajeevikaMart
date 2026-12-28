package com.mapit.sup.trade.service;

import java.net.MalformedURLException;
import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Pageable;

import com.mapit.sup.trade.bean.CategoryWiseProductBean;
import com.mapit.sup.trade.dto.ProductCatlogReportDTO;
import com.mapit.sup.trade.dto.SHGProductDetailDTO;
import com.mapit.sup.trade.dto.shgUserReportDTO;

import jakarta.servlet.http.HttpServletRequest;

public interface ProductSupplierService {

	
	List<CategoryWiseProductBean> fetchSupplierProducts(Long categoryId, HttpServletRequest request);

	CategoryWiseProductBean fetchSupplierProduct(Long productId, HttpServletRequest request);

	List<CategoryWiseProductBean> fetchSupplierProducts(int minLimit, int maxLimit, Pageable pageable,
			Map<String, String> requestMap, HttpServletRequest request);

	String getURLBase(HttpServletRequest request) throws MalformedURLException;

	List<CategoryWiseProductBean> getAllNewArrivalProduct(HttpServletRequest request);

	int fetchSupplierProductsCount(int min, int max, Pageable pageable, Map<String, String> requestMap,
			HttpServletRequest request);

	List<SHGProductDetailDTO> fetchSupplierProductsDetailed(int minLimit, int maxLimit, Pageable pageable,
			Map<String, String> requestMap, HttpServletRequest request);

	int fetchSupplierProductsDetailedCount(int minLimit, int maxLimit, Pageable pageable,
			Map<String, String> requestMap, HttpServletRequest request);

	List<shgUserReportDTO>  fetchshgUserReportData(int min, int max, Pageable pageable,
			Map<String, String> filterMap, HttpServletRequest request);

	int fetchshgUserReportDataCount(int min, int max, Pageable pageable, Map<String, String> filterMap,
			HttpServletRequest request);

	int fetchProductSupplierReportDataCount(int min, int max, Pageable pageable, Map<String, String> filterMap,
			HttpServletRequest request);

	List<ProductCatlogReportDTO> fetchProductSupplierReportData(int min, int max, Pageable pageable,
			Map<String, String> filterMap, HttpServletRequest request);
	SHGProductDetailDTO fetchSupplierProductDetailByPmsId(Long pmsId);
}
