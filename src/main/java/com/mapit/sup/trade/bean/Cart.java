package com.mapit.sup.trade.bean;

import java.util.List;

public class Cart {
	
	List<CartInfoBean> cartBeanList;
	Integer totalQuantity;
	Integer processQuantity;
	CustomerBean customerBean;
	
	public List<CartInfoBean> getCartBeanList() {
		return cartBeanList;
	}
	public void setCartBeanList(List<CartInfoBean> cartBeanList) {
		this.cartBeanList = cartBeanList;
	}
	public Integer getTotalQuantity() {
		return totalQuantity;
	}
	public void setTotalQuantity(Integer totalQuantity) {
		this.totalQuantity = totalQuantity;
	}
	public CustomerBean getCustomerBean() {
		return customerBean;
	}
	public void setCustomerBean(CustomerBean customerBean) {
		this.customerBean = customerBean;
	}
	public Integer getProcessQuantity() {
		return processQuantity;
	}
	public void setProcessQuantity(Integer processQuantity) {
		this.processQuantity = processQuantity;
	}

}
