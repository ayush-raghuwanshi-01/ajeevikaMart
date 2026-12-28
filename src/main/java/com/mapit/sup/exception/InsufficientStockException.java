package com.mapit.sup.exception;

public class InsufficientStockException extends RuntimeException {
	
	private static final long serialVersionUID = 1L;
	  private Long inventoryId;
	    private Long productMappingId;
	    private int availableQty;

	    public InsufficientStockException(Long inventoryId, Long productMappingId, int availableQty) {
	        super("Insufficient stock");
	        this.inventoryId = inventoryId;
	        this.productMappingId = productMappingId;
	        this.availableQty = availableQty;
	    }

	    public Long getInventoryId() { return inventoryId; }
	    public Long getProductMappingId() { return productMappingId; }
	    public int getAvailableQty() { return availableQty; }
	

}
