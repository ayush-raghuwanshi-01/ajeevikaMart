package com.mapit.sup.trade.service;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.bean.ResponseObject;
import com.mapit.sup.trade.bean.CustomerBean;
import com.mapit.sup.trade.dto.OrderCustomerReportDTO;
import com.mapit.sup.trade.entity.Customer;

import jakarta.servlet.http.HttpServletRequest;


public interface CustomerService {

	 


	CustomerBean findByMobileNo(String mobileNo) throws Exception;
	CustomerBean findByCustomerId(Long id);
	ResponseObject addBuyer(HttpServletRequest request, CustomerBean sellerBean) throws Exception; 
	
	Boolean checkCutomerMobileNo(String mobileNo) throws Exception;
	int getCustomerListCount(Pageable pageable, ProfileBean userProfileBean, Map<String, String> requestMap);
	List<CustomerBean> getCustomerList(Pageable pageable, ProfileBean userProfileBean, Map<String, String> requestMap);
	
	String updateCustomerDetailsForEditPage(CustomerBean bean);
	CustomerBean getCustomerDetailsForEditPage(String userId);
	int fetchOrderReportDataCount(int min, int max, Pageable pageable, Map<String, String> filterMap,
			HttpServletRequest request);
	List<OrderCustomerReportDTO> fetchOrderReportData(int min, int max, Pageable pageable,
			Map<String, String> filterMap, HttpServletRequest request);
	List<OrderCustomerReportDTO>  fetchCustomerOrderReport(int min, int max, Pageable pageable,
			Map<String, String> filterMap, HttpServletRequest request);
	int fetchCustomerOrderReportCount(int min, int max, Pageable pageable, Map<String, String> filterMap,
			HttpServletRequest request);

	Page<Customer> getCustomers(String searchBoxVal, int iDisplayStart, int iDisplayLength);

	
}
