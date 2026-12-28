package com.mapit.sup.trade.service;

import java.util.List;

import com.mapit.sup.bean.ResponseObject;
import com.mapit.sup.trade.bean.CartInfoBean;
import com.mapit.sup.trade.entity.CartInfoEntity;

public interface CartInfoService {
	/*
	 * Method for fetching list of CartInfoBean by providing customer id
	 **/
	List<CartInfoBean> fetchCartByCustomer(Long customerId);
	
	List<CartInfoBean> fetchCartByCustomerOnlyInProcess(Long customerId);
	/*
	 * Method for fetching list of CartInfoBean by providing cart id
	 **/
	CartInfoBean getCustomerCart(Long cartId);
	
	/*
	 * Method for converting CartInforEntity to CartInfoBean by providing CartInfoEntity as parameter
	 **/
	public CartInfoBean convertEntityToBean(CartInfoEntity entity);
	
	CartInfoEntity convertBeanToEntity(CartInfoBean bean);
	CartInfoEntity saveCustomerCart(String cartInfoBean, String pId);
	ResponseObject updateItemQuantity(String cartInfoId, String qty, String desc);
	ResponseObject deleteItemQuantity(String cID);
}
