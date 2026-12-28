package com.mapit.sup.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "mst_office_type")
public class OfficeType {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "office_type_id")
private Long officeTypeId;


@Column(name = "office_type")
private String officeType;


@Column(name = "is_active")
private Long isActive;


public OfficeType() {}
 


public Long getOfficeTypeId() {
	return officeTypeId;
}


public void setOfficeTypeId(Long officeTypeId) {
	this.officeTypeId = officeTypeId;
}


public String getOfficeType() {
	return officeType;
}


public void setOfficeType(String officeType) {
	this.officeType = officeType;
}


public Long getIsActive() {
	return isActive;
}


public void setIsActive(Long isActive) {
	this.isActive = isActive;
}
}
