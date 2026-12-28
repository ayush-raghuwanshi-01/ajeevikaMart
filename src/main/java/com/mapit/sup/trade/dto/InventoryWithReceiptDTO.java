package com.mapit.sup.trade.dto;

import java.util.List;

public class InventoryWithReceiptDTO {

	private InventoryDTO inventory;
	private Long receiptNo;
	private List<ReceiptResponseDto> receipts;

	public InventoryWithReceiptDTO() {
	}

	public InventoryWithReceiptDTO(InventoryDTO inventory, Long receiptNo, List<ReceiptResponseDto> receipts) {
		this.inventory = inventory;
		this.receiptNo = receiptNo;
		this.receipts = receipts;
	}

	public InventoryDTO getInventory() {
		return inventory;
	}

	public void setInventory(InventoryDTO inventory) {
		this.inventory = inventory;
	}

	public Long getReceiptNo() {
		return receiptNo;
	}

	public void setReceiptNo(Long receiptNo) {
		this.receiptNo = receiptNo;
	}

	public List<ReceiptResponseDto> getReceipts() {
		return receipts;
	}

	public void setReceipts(List<ReceiptResponseDto> receipts) {
		this.receipts = receipts;
	}
}
