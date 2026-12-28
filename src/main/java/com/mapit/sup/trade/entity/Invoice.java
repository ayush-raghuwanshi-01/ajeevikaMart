package com.mapit.sup.trade.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "tbl_invoice")
public class Invoice {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "invoice_id")
	private Long invoiceId;

	@Column(name = "invoice_number", length = 50)
	private String invoiceNumber;

	@Column(name = "order_id")
	private Long orderId;

	@Column(name = "user_id")
	private Long userId;

	@Column(name = "seller_id")
	private Long sellerId;

	@Column(name = "invoice_date")
	private LocalDateTime invoiceDate;

	@Column(name = "order_date")
	private LocalDateTime orderDate;

	@Column(name = "bill_to_name", length = 200)
	private String billToName;

	@Column(name = "bill_to_address", columnDefinition = "TEXT")
	private String billToAddress;

	@Column(name = "bill_to_city", length = 100)
	private String billToCity;

	@Column(name = "bill_to_state", length = 100)
	private String billToState;

	@Column(name = "bill_to_pin", length = 20)
	private String billToPin;

	@Column(name = "bill_to_phone", length = 30)
	private String billToPhone;

	@Column(name = "ship_to_name", length = 200)
	private String shipToName;

	@Column(name = "ship_to_address", columnDefinition = "TEXT")
	private String shipToAddress;

	@Column(name = "ship_to_city", length = 100)
	private String shipToCity;

	@Column(name = "ship_to_state", length = 100)
	private String shipToState;

	@Column(name = "ship_to_pin", length = 20)
	private String shipToPin;

	@Column(name = "ship_to_phone", length = 30)
	private String shipToPhone;

	@Column(name = "seller_gstin", length = 30)
	private String sellerGstin;

	@Column(name = "buyer_gstin", length = 30)
	private String buyerGstin;

	@Column(name = "buyer_pan", length = 30)
	private String buyerPan;

	@Column(name = "total_items")
	private Integer totalItems;

	@Column(name = "subtotal_amount", precision = 12, scale = 2)
	private BigDecimal subtotalAmount;

	@Column(name = "discount_amount", precision = 12, scale = 2)
	private BigDecimal discountAmount;

	@Column(name = "tax_amount", precision = 12, scale = 2)
	private BigDecimal taxAmount;

	@Column(name = "igst_amount", precision = 12, scale = 2)
	private BigDecimal igstAmount;

	@Column(name = "cgst_amount", precision = 12, scale = 2)
	private BigDecimal cgstAmount;

	@Column(name = "sgst_amount", precision = 12, scale = 2)
	private BigDecimal sgstAmount;

	@Column(name = "shipping_charge", precision = 12, scale = 2)
	private BigDecimal shippingCharge;

	@Column(name = "total_amount", precision = 12, scale = 2)
	private BigDecimal totalAmount;

	@Column(name = "notes", columnDefinition = "TEXT")
	private String notes;

//    @Enumerated(EnumType.STRING)
//    @Column(name = "status", columnDefinition = "ENUM('generated','sent','cancelled','refunded')")
//    private InvoiceStatus status;

	@Column(name = "created_date")
	private LocalDateTime createdDate;

	@Column(name = "created_by", length = 45)
	private String createdBy;

	@Column(name = "updated_date")
	private LocalDateTime updatedDate;

	@Column(name = "update_by", length = 45)
	private String updateBy;
	
	 @OneToMany(
		        mappedBy = "invoice",
		        cascade = CascadeType.ALL,
		        orphanRemoval = true
		    )
		    private List<InvoiceItem> invoiceItems = new ArrayList<>();

		    public void addInvoiceItem(InvoiceItem item) {
		        invoiceItems.add(item);
		        item.setInvoice(this);
		    }

	public Long getInvoiceId() {
		return invoiceId;
	}

	public void setInvoiceId(Long invoiceId) {
		this.invoiceId = invoiceId;
	}

	public String getInvoiceNumber() {
		return invoiceNumber;
	}

	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}

	public Long getOrderId() {
		return orderId;
	}

	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public Long getSellerId() {
		return sellerId;
	}

	public void setSellerId(Long sellerId) {
		this.sellerId = sellerId;
	}

	public LocalDateTime getInvoiceDate() {
		return invoiceDate;
	}

	public void setInvoiceDate(LocalDateTime invoiceDate) {
		this.invoiceDate = invoiceDate;
	}

	public LocalDateTime getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(LocalDateTime orderDate) {
		this.orderDate = orderDate;
	}

	public String getBillToName() {
		return billToName;
	}

	public void setBillToName(String billToName) {
		this.billToName = billToName;
	}

	public String getBillToAddress() {
		return billToAddress;
	}

	public void setBillToAddress(String billToAddress) {
		this.billToAddress = billToAddress;
	}

	public String getBillToCity() {
		return billToCity;
	}

	public void setBillToCity(String billToCity) {
		this.billToCity = billToCity;
	}

	public String getBillToState() {
		return billToState;
	}

	public void setBillToState(String billToState) {
		this.billToState = billToState;
	}

	public String getBillToPin() {
		return billToPin;
	}

	public void setBillToPin(String billToPin) {
		this.billToPin = billToPin;
	}

	public String getBillToPhone() {
		return billToPhone;
	}

	public void setBillToPhone(String billToPhone) {
		this.billToPhone = billToPhone;
	}

	public String getShipToName() {
		return shipToName;
	}

	public void setShipToName(String shipToName) {
		this.shipToName = shipToName;
	}

	public String getShipToAddress() {
		return shipToAddress;
	}

	public void setShipToAddress(String shipToAddress) {
		this.shipToAddress = shipToAddress;
	}

	public String getShipToCity() {
		return shipToCity;
	}

	public void setShipToCity(String shipToCity) {
		this.shipToCity = shipToCity;
	}

	public String getShipToState() {
		return shipToState;
	}

	public void setShipToState(String shipToState) {
		this.shipToState = shipToState;
	}

	public String getShipToPin() {
		return shipToPin;
	}

	public void setShipToPin(String shipToPin) {
		this.shipToPin = shipToPin;
	}

	public String getShipToPhone() {
		return shipToPhone;
	}

	public void setShipToPhone(String shipToPhone) {
		this.shipToPhone = shipToPhone;
	}

	public String getSellerGstin() {
		return sellerGstin;
	}

	public void setSellerGstin(String sellerGstin) {
		this.sellerGstin = sellerGstin;
	}

	public String getBuyerGstin() {
		return buyerGstin;
	}

	public void setBuyerGstin(String buyerGstin) {
		this.buyerGstin = buyerGstin;
	}

	public String getBuyerPan() {
		return buyerPan;
	}

	public void setBuyerPan(String buyerPan) {
		this.buyerPan = buyerPan;
	}

	public Integer getTotalItems() {
		return totalItems;
	}

	public void setTotalItems(Integer totalItems) {
		this.totalItems = totalItems;
	}

	public BigDecimal getSubtotalAmount() {
		return subtotalAmount;
	}

	public void setSubtotalAmount(BigDecimal subtotalAmount) {
		this.subtotalAmount = subtotalAmount;
	}

	public BigDecimal getDiscountAmount() {
		return discountAmount;
	}

	public void setDiscountAmount(BigDecimal discountAmount) {
		this.discountAmount = discountAmount;
	}

	public BigDecimal getTaxAmount() {
		return taxAmount;
	}

	public void setTaxAmount(BigDecimal taxAmount) {
		this.taxAmount = taxAmount;
	}

	public BigDecimal getIgstAmount() {
		return igstAmount;
	}

	public void setIgstAmount(BigDecimal igstAmount) {
		this.igstAmount = igstAmount;
	}

	public BigDecimal getCgstAmount() {
		return cgstAmount;
	}

	public void setCgstAmount(BigDecimal cgstAmount) {
		this.cgstAmount = cgstAmount;
	}

	public BigDecimal getSgstAmount() {
		return sgstAmount;
	}

	public void setSgstAmount(BigDecimal sgstAmount) {
		this.sgstAmount = sgstAmount;
	}

	public BigDecimal getShippingCharge() {
		return shippingCharge;
	}

	public void setShippingCharge(BigDecimal shippingCharge) {
		this.shippingCharge = shippingCharge;
	}

	public BigDecimal getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	public LocalDateTime getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public LocalDateTime getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(LocalDateTime updatedDate) {
		this.updatedDate = updatedDate;
	}

	public String getUpdateBy() {
		return updateBy;
	}

	public void setUpdateBy(String updateBy) {
		this.updateBy = updateBy;
	}

}
