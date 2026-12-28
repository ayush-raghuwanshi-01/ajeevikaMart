package com.mapit.sup.trade.dto;

public class CartItemPayload {

	private Long inventoryId;
	private int quantity;
	private double price;

	public CartItemPayload() {
	}

	public Long getInventoryId() {
		return inventoryId;
	}

	public void setInventoryId(Long inventoryId) {
		this.inventoryId = inventoryId;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "CartItemPayload [inventoryId=" + inventoryId + ", quantity=" + quantity + ", price=" + price + "]";
	}
}
