/*
 * package com.mapit.sup.entity;
 * 
 * import java.util.Date;
 * 
 * import jakarta.persistence.Column; import jakarta.persistence.Entity; import
 * javax.persistence.GeneratedValue; import jakarta.persistence.GenerationType;
 * import jakarta.persistence.Id; import jakarta.persistence.Table;
 * 
 * @Entity
 * 
 * @Table(name = "tbl_partial_order_delivery_by_brc") public class
 * PartialOrderDeliveryByBrc {
 * 
 * @Id
 * 
 * @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
 * 
 * @Column(name = "order_id", length = 45) private String orderId;
 * 
 * @Column(name = "delivered_qty") private Long deliveredQty;
 * 
 * @Column(name = "rejected_qty") private Long rejectedQty;
 * 
 * @Column(name = "delivery_type", length = 45) private String deliveryType;
 * 
 * @Column(name = "delivered_by") private Long deliveredBy;
 * 
 * @Column(name = "delivered_by_name", length = 255) private String
 * deliveredByName;
 * 
 * @Column(name = "delivered_by_mobile", length = 45) private String
 * deliveredByMobile;
 * 
 * @Column(name = "created_by", length = 255) private String createdBy;
 * 
 * @Column(name = "created_date") private Date createdDate;
 * 
 * @Column(name = "modified_by", length = 255) private String modifiedBy;
 * 
 * @Column(name = "modified_date") private Date modifiedDate;
 * 
 * @Column(name = "remarks", length = 1000) private String remarks;
 * 
 * @Column(name = "flag_1", length = 255) private String flag1;
 * 
 * @Column(name = "flag_2") private Integer flag2;
 * 
 * public Long getId() { return id; }
 * 
 * public void setId(Long id) { this.id = id; }
 * 
 * public String getOrderId() { return orderId; }
 * 
 * public void setOrderId(String orderId) { this.orderId = orderId; }
 * 
 * public Long getDeliveredQty() { return deliveredQty; }
 * 
 * public void setDeliveredQty(Long deliveredQty) { this.deliveredQty =
 * deliveredQty; }
 * 
 * public Long getRejectedQty() { return rejectedQty; }
 * 
 * public void setRejectedQty(Long rejectedQty) { this.rejectedQty =
 * rejectedQty; }
 * 
 * public String getDeliveryType() { return deliveryType; }
 * 
 * public void setDeliveryType(String deliveryType) { this.deliveryType =
 * deliveryType; }
 * 
 * public Long getDeliveredBy() { return deliveredBy; }
 * 
 * public void setDeliveredBy(Long deliveredBy) { this.deliveredBy =
 * deliveredBy; }
 * 
 * public String getDeliveredByName() { return deliveredByName; }
 * 
 * public void setDeliveredByName(String deliveredByName) { this.deliveredByName
 * = deliveredByName; }
 * 
 * public String getDeliveredByMobile() { return deliveredByMobile; }
 * 
 * public void setDeliveredByMobile(String deliveredByMobile) {
 * this.deliveredByMobile = deliveredByMobile; }
 * 
 * public String getCreatedBy() { return createdBy; }
 * 
 * public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }
 * 
 * public Date getCreatedDate() { return createdDate; }
 * 
 * public void setCreatedDate(Date createdDate) { this.createdDate =
 * createdDate; }
 * 
 * public String getModifiedBy() { return modifiedBy; }
 * 
 * public void setModifiedBy(String modifiedBy) { this.modifiedBy = modifiedBy;
 * }
 * 
 * public Date getModifiedDate() { return modifiedDate; }
 * 
 * public void setModifiedDate(Date modifiedDate) { this.modifiedDate =
 * modifiedDate; }
 * 
 * public String getRemarks() { return remarks; }
 * 
 * public void setRemarks(String remarks) { this.remarks = remarks; }
 * 
 * public String getFlag1() { return flag1; }
 * 
 * public void setFlag1(String flag1) { this.flag1 = flag1; }
 * 
 * public Integer getFlag2() { return flag2; }
 * 
 * public void setFlag2(Integer flag2) { this.flag2 = flag2; }
 * 
 * @Override public String toString() { return "PartialOrderDeliveryByBrc [id="
 * + id + ", orderId=" + orderId + ", deliveredQty=" + deliveredQty +
 * ", rejectedQty=" + rejectedQty + ", deliveryType=" + deliveryType +
 * ", deliveredBy=" + deliveredBy + ", deliveredByName=" + deliveredByName +
 * ", deliveredByMobile=" + deliveredByMobile + ", createdBy=" + createdBy +
 * ", createdDate=" + createdDate + ", modifiedBy=" + modifiedBy +
 * ", modifiedDate=" + modifiedDate + ", remarks=" + remarks + ", flag1=" +
 * flag1 + ", flag2=" + flag2 + "]"; }
 * 
 * }
 */