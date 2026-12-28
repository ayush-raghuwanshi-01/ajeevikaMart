package com.mapit.sup.trade.service;

import jakarta.servlet.http.HttpServletRequest;

import com.mapit.sup.bean.ResponseObject;
import com.mapit.sup.trade.bean.RequirementBean;


public interface RequirementService {
	
	ResponseObject addRequirement(HttpServletRequest request, RequirementBean requirementBean) throws Exception; 
	
	ResponseObject placeOrder(String customerId, HttpServletRequest request);

}
