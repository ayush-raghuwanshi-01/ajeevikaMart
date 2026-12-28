package com.mapit.sup.trade.dto;

import java.util.List;

public class CartPayload {

	private List<CartItemPayload> items;
	private double total;
	private String status; // example: "order_initiated"

	public CartPayload() {
	}

	public List<CartItemPayload> getItems() {
		return items;
	}

	public void setItems(List<CartItemPayload> items) {
		this.items = items;
	}

	public double getTotal() {
		return total;
	}

	public void setTotal(double total) {
		this.total = total;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "CartPayload [items=" + items + ", total=" + total + ", status=" + status + "]";
	}
}
