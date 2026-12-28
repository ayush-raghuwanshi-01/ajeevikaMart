package com.mapit.sup.trade.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="trade_product_shg_member_mapping")
public class ProductSHGMemberMapping {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id")
	private Long id;
	
	@Column(name="shg_group_code")
	private Long shgGroupCode;
	
	@Column(name="product_id")
	private Long productId;
	
	@Column(name="member_id")
	private Long memberId;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getShgGroupCode() {
		return shgGroupCode;
	}

	public void setShgGroupCode(Long shgGroupCode) {
		this.shgGroupCode = shgGroupCode;
	}

	public Long getProductId() {
		return productId;
	}

	public void setProductId(Long productId) {
		this.productId = productId;
	}

	public Long getMemberId() {
		return memberId;
	}

	public void setMemberId(Long memberId) {
		this.memberId = memberId;
	}
	
	

}
