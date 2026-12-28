package com.mapit.sup.trade.order.dto;

import lombok.Data;

/**
 * 
     * @author Manoj Sethiya
 */
@Data
public class ItemCancelDetail {

	private Long orderItemId;
	private Integer qty;
	private String reason;
	private Long inventoryId;
	
	private Long reasonId;
	private String otherReason;


	public Long getReasonId() {
		return reasonId;
	}

	public void setReasonId(Long reasonId) {
		this.reasonId = reasonId;
	}

	public String getOtherReason() {
		return otherReason;
	}

	public void setOtherReason(String otherReason) {
		this.otherReason = otherReason;
	}

	public Long getOrderItemId() {
		return orderItemId;
	}

	public Long getInventoryId() {
		return inventoryId;
	}

	public void setInventoryId(Long inventoryId) {
		this.inventoryId = inventoryId;
	}
	public void setOrderItemId(Long orderItemId) {
		this.orderItemId = orderItemId;
	}

	public Integer getQty() {
		return qty;
	}

	public void setQty(Integer qty) {
		this.qty = qty;
	}

	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}

	@Override
	public String toString() {
		return "ItemCancelDetail [orderItemId=" + orderItemId + ", qty=" + qty + ", reason=" + reason + "]";
	}

}
