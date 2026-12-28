/*
 * package com.mapit.sup.entity;
 * 
 * import java.io.Serializable;
 * 
 * import jakarta.persistence.Column; import jakarta.persistence.Entity; import
 * javax.persistence.GeneratedValue; import jakarta.persistence.GenerationType;
 * import jakarta.persistence.Id; import jakarta.persistence.Table;
 * 
 * @Entity
 * 
 * @Table(name="tbl_partial_order_ready_to_delivery") public class
 * PartialOrderReadyToDelivery extends Auditable implements Serializable {
 * private static final long serialVersionUID = 1L;
 * 
 * @Id
 * 
 * @GeneratedValue(strategy = GenerationType.IDENTITY)
 * 
 * @Column(name = "id") private Long id;
 * 
 * @Column(name="order_id") private String orderId;
 * 
 * @Column(name="delivered_qty") private Long deliveredQty;
 * 
 * @Column(name="rejected_qty") private Long rejectedQty;
 * 
 * @Column(name="stitched_qty") private Long stitchedQty;
 * 
 * @Column(name="delivery_type") private String deliveryType;
 * 
 * @Column(name="delivered_by") private Long deliveredBy;
 * 
 * @Column(name="delivered_by_name") private String deliveredByName;
 * 
 * @Column(name="delivered_by_mobile") private String deliveredByMobile;
 * 
 * 
 * public PartialOrderReadyToDelivery() { }
 * 
 * public PartialOrderReadyToDelivery(Long id) { this.id = id; }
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
 * public Long getStitchedQty() { return stitchedQty; }
 * 
 * public void setStitchedQty(Long stitchedQty) { this.stitchedQty =
 * stitchedQty; }
 * 
 * 
 * 
 * }
 */