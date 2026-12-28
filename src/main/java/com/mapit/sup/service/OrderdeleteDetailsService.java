package com.mapit.sup.service;

import com.mapit.sup.entity.OrderDeleteDetails;

import jakarta.servlet.http.HttpServletRequest;

public interface OrderdeleteDetailsService {
	
	public OrderDeleteDetails save(OrderDeleteDetails orderDeleteDetails,HttpServletRequest request);
	
	/*
	 * public String deleteAndUpdateDataByOrderId(OrderIdDetailBean
	 * orderIdDetailBean);
	 */
	
	

}
