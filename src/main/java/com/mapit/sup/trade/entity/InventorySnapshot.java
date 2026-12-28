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
@Table(name = "tbl_inventory_snapshot")
public class InventorySnapshot {
@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;


@Column(name = "inventory_id", nullable = false)
private Long inventoryId;


@Temporal(TemporalType.DATE)
@Column(name = "snapshot_date", nullable = false)
private Date snapshotDate;


@Column(name = "quantity_total")
private Double quantityTotal;


@Column(name = "quantity_reserved")
private Double quantityReserved;


@Column(name = "quantity_available")
private Double quantityAvailable;


@Temporal(TemporalType.TIMESTAMP)
@Column(name = "created_date", nullable = false)
private Date createdDate;


public InventorySnapshot() {}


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


public Date getSnapshotDate() {
	return snapshotDate;
}


public void setSnapshotDate(Date snapshotDate) {
	this.snapshotDate = snapshotDate;
}


public Double getQuantityTotal() {
	return quantityTotal;
}


public void setQuantityTotal(Double quantityTotal) {
	this.quantityTotal = quantityTotal;
}


public Double getQuantityReserved() {
	return quantityReserved;
}


public void setQuantityReserved(Double quantityReserved) {
	this.quantityReserved = quantityReserved;
}


public Double getQuantityAvailable() {
	return quantityAvailable;
}


public void setQuantityAvailable(Double quantityAvailable) {
	this.quantityAvailable = quantityAvailable;
}


public Date getCreatedDate() {
	return createdDate;
}


public void setCreatedDate(Date createdDate) {
	this.createdDate = createdDate;
}

}