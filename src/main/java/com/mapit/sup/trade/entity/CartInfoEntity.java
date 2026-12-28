package com.mapit.sup.trade.entity;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import com.mapit.sup.entity.Auditable;

@Entity
@Table(name="cart_info")
//@Where(clause = "txn_status='INPROCESS'")
public class CartInfoEntity extends Auditable implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column(name="cart_info_id")
	private Long cartId;
	
	@ManyToOne
	@JoinColumn(name = "trade_product_id", referencedColumnName = "id")
	private ProductMaster product;
	
	@ManyToOne
	@JoinColumn(name = "trade_mapping_id", referencedColumnName = "id")
	private ProductSupplierMapping productMapping;
	
	@ManyToOne
	@JoinColumn(name = "trade_customer_id", referencedColumnName = "id")
	private Customer customer;
	
	@Column(name="update_date")
	private Date updateDate;
	
	@Column(name="quantity")
	private Integer quantity;
	
	@Column(name="description")
	private String description;
	
	@Column(name="txn_status")
	private String txnStatus;
	
	@Column(name="trade_requirement_id")
	private Long tradeRequirementId;

	public Long getCartId() {
		return cartId;
	}

	public void setCartId(Long cartId) {
		this.cartId = cartId;
	}

	public ProductMaster getProduct() {
		return product;
	}

	public void setProduct(ProductMaster product) {
		this.product = product;
	}

	public Customer getCustomer() {
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	public Date getUpdateDate() {
		return updateDate;
	}

	public void setUpdateDate(Date updateDate) {
		this.updateDate = updateDate;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public ProductSupplierMapping getProductMapping() {
		return productMapping;
	}

	public void setProductMapping(ProductSupplierMapping productMapping) {
		this.productMapping = productMapping;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getTxnStatus() {
		return txnStatus;
	}

	public void setTxnStatus(String txnStatus) {
		this.txnStatus = txnStatus;
	}

	public Long getTradeRequirementId() {
		return tradeRequirementId;
	}

	public void setTradeRequirementId(Long tradeRequirementId) {
		this.tradeRequirementId = tradeRequirementId;
	}
	
	
	
	
}
