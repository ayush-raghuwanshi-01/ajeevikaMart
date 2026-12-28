/*
 * package com.mapit.sup.entity;
 * 
 * import java.io.Serializable; import java.math.BigDecimal;
 * 
 * import jakarta.persistence.Column; import jakarta.persistence.Entity; import
 * javax.persistence.GeneratedValue; import jakarta.persistence.GenerationType;
 * import jakarta.persistence.Id; import jakarta.persistence.Table;
 */ /*
		 * @Entity
		 * 
		 * @Table(name="order_configuration") public class OrderConfiguration implements
		 * Serializable { private static final long serialVersionUID = 1L;
		 * 
		 * @Id	
		 * 
		 * @GeneratedValue(strategy = GenerationType.IDENTITY)
		 * 
		 * @Column(name = "id") private Long id;
		 * 
		 * @Column(name = "sub_department_id") private Long subDepartmentId;
		 * 
		 * @Column(name = "advance_payment_per") private BigDecimal advancePaymentPer;
		 * 
		 * @Column(name = "intermediate_payment_per") private BigDecimal
		 * intermediatePaymentPer;
		 * 
		 * @Column(name = "max_order_limit") private BigDecimal maxOrderLimit;
		 * 
		 * @Column(name = "min_order_limit") private BigDecimal minOrderLimit;
		 * 
		 * public OrderConfiguration() { }
		 * 
		 * public OrderConfiguration(Long id) { this.id = id; }
		 * 
		 * public Long getId() { return id; }
		 * 
		 * public void setId(Long id) { this.id = id; }
		 * 
		 * public Long getSubDepartmentId() { return subDepartmentId; }
		 * 
		 * public void setSubDepartmentId(Long subDepartmentId) { this.subDepartmentId =
		 * subDepartmentId; }
		 * 
		 * public BigDecimal getAdvancePaymentPer() { return advancePaymentPer; }
		 * 
		 * public void setAdvancePaymentPer(BigDecimal advancePaymentPer) {
		 * this.advancePaymentPer = advancePaymentPer; }
		 * 
		 * public BigDecimal getIntermediatePaymentPer() { return
		 * intermediatePaymentPer; }
		 * 
		 * public void setIntermediatePaymentPer(BigDecimal intermediatePaymentPer) {
		 * this.intermediatePaymentPer = intermediatePaymentPer; }
		 * 
		 * public BigDecimal getMaxOrderLimit() { return maxOrderLimit; }
		 * 
		 * public void setMaxOrderLimit(BigDecimal maxOrderLimit) { this.maxOrderLimit =
		 * maxOrderLimit; }
		 * 
		 * public BigDecimal getMinOrderLimit() { return minOrderLimit; }
		 * 
		 * public void setMinOrderLimit(BigDecimal minOrderLimit) { this.minOrderLimit =
		 * minOrderLimit; }
		 * 
		 * }
		 */