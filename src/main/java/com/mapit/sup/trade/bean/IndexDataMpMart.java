package com.mapit.sup.trade.bean;

import java.math.BigDecimal;

public class IndexDataMpMart {
	
	Long noOfProducts;
	Long noOfProductsMapped;
	Long noOfRegisteredBuyers;
	Long productPurchaseRequest;
	BigDecimal productPurchaseAmount;
	
	
	public Long getNoOfProducts() {
		return noOfProducts;
	}
	public void setNoOfProducts(Long noOfProducts) {
		this.noOfProducts = noOfProducts;
	}
	public Long getNoOfRegisteredBuyers() {
		return noOfRegisteredBuyers;
	}
	public void setNoOfRegisteredBuyers(Long noOfRegisteredBuyers) {
		this.noOfRegisteredBuyers = noOfRegisteredBuyers;
	}
	public Long getProductPurchaseRequest() {
		return productPurchaseRequest;
	}
	public void setProductPurchaseRequest(Long productPurchaseRequest) {
		this.productPurchaseRequest = productPurchaseRequest;
	}
	public BigDecimal getProductPurchaseAmount() {
		return productPurchaseAmount;
	}
	public void setProductPurchaseAmount(BigDecimal productPurchaseAmount) {
		this.productPurchaseAmount = productPurchaseAmount;
	}
	public Long getNoOfProductsMapped() {
		return noOfProductsMapped;
	}
	public void setNoOfProductsMapped(Long noOfProductsMapped) {
		this.noOfProductsMapped = noOfProductsMapped;
	}

}
