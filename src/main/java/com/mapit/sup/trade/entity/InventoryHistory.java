package com.mapit.sup.trade.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name = "tbl_inventory_history")
public class InventoryHistory {
@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;


@Column(name = "inventory_id", nullable = false)
private Long inventoryId;


@Column(name = "change_type", nullable = false, length = 20)
private String changeType; // CREATE, UPDATE, RESERVE, RELEASE, ADJUST


@Column(name = "change_qty", nullable = false)
private Double changeQty;


@Column(name = "prev_qty")
private Double prevQty;


@Column(name = "new_qty")
private Double newQty;


@Column(name = "reference_type", length = 100)
private String referenceType; // ORDER, GRN, MANUAL etc.


@Column(name = "reference_id")
private Long referenceId;


@Column(length = 500)
private String remark;


@Column(name = "created_by", length = 255)
private String createdBy;


@Temporal(TemporalType.TIMESTAMP)
@Column(name = "created_date", nullable = false)
private Date createdDate;


public InventoryHistory() {}


public Long getId() {
	return id;
}


public void setId(Long id) {
	this.id = id;
}


public Long getInventoryId() {
	return inventoryId;
}


public void setInventoryId(Long inventoryId) {
	this.inventoryId = inventoryId;
}


public String getChangeType() {
	return changeType;
}


public void setChangeType(String changeType) {
	this.changeType = changeType;
}


public Double getChangeQty() {
	return changeQty;
}


public void setChangeQty(Double changeQty) {
	this.changeQty = changeQty;
}


public Double getPrevQty() {
	return prevQty;
}


public void setPrevQty(Double prevQty) {
	this.prevQty = prevQty;
}


public Double getNewQty() {
	return newQty;
}


public void setNewQty(Double newQty) {
	this.newQty = newQty;
}


public String getReferenceType() {
	return referenceType;
}


public void setReferenceType(String referenceType) {
	this.referenceType = referenceType;
}


public Long getReferenceId() {
	return referenceId;
}


public void setReferenceId(Long referenceId) {
	this.referenceId = referenceId;
}


public String getRemark() {
	return remark;
}


public void setRemark(String remark) {
	this.remark = remark;
}


public String getCreatedBy() {
	return createdBy;
}


public void setCreatedBy(String createdBy) {
	this.createdBy = createdBy;
}


public Date getCreatedDate() {
	return createdDate;
}


public void setCreatedDate(Date createdDate) {
	this.createdDate = createdDate;
}



}