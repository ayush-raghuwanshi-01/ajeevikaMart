package com.mapit.sup.trade.bean;



public class ProductSHGMemberMappingBean {

	private Long id;
	private Long shgGroupCode;
	private Long productId;
	private Long memberId;
	private String memberName;
	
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
	public String getMemberName() {
		return memberName;
	}
	public void setMemberName(String memberName) {
		this.memberName = memberName;
	}
	
	
}
