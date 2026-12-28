package com.mapit.sup.trade.bean;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

public class CartBeanDto {

	private String inventoryId;
	private Integer quantity;

	@JsonInclude(JsonInclude.Include.NON_NULL)
	private List<CartItemRequest> items; // only for guest cart

	public String getInventoryId() {
		return inventoryId;
	}

	public void setInventoryId(String inventoryId) {
		this.inventoryId = inventoryId;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public List<CartItemRequest> getItems() {
		return items;
	}

	public void setItems(List<CartItemRequest> items) {
		this.items = items;
	}

}
