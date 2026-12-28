package com.mapit.sup.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="mst_designation")
public class Designation {
@Id
@GeneratedValue(strategy=GenerationType.AUTO)
@Column(name="designation_id")
private Long designationId;

@Column(name="sub_department_id")
private Long subDepartmentId;

@Column(name="designation")
private String designation;

public Long getDesignationId() {
	return designationId;
}

public void setDesignationId(Long designationId) {
	this.designationId = designationId;
}

public Long getSubDepartmentId() {
	return subDepartmentId;
}

public void setSubDepartmentId(Long subDepartmentId) {
	this.subDepartmentId = subDepartmentId;
}

public String getDesignation() {
	return designation;
}

public void setDesignation(String designation) {
	this.designation = designation;
}




}
