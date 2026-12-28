package com.mapit.sup.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="mst_department")
public class Department {
	
	@Id
	@Column(name="department_id")
	@GeneratedValue(strategy=GenerationType.AUTO)
	private Long departmentId;
	
	@Column(name="department_name_eng")
	private String departmentNameEnglish;
	
	@Column(name="department_name_hi")
	private String departmentNameHindi;

	@Column(name="short_code")
	private String shortCode;
	

	public String getDepartmentNameEnglish() {
		return departmentNameEnglish;
	}

	public void setDepartmentNameEnglish(String departmentNameEnglish) {
		this.departmentNameEnglish = departmentNameEnglish;
	}

	public String getDepartmentNameHindi() {
		return departmentNameHindi;
	}

	public void setDepartmentNameHindi(String departmentNameHindi) {
		this.departmentNameHindi = departmentNameHindi;
	}

	public Long getDepartmentId() {
		return departmentId;
	}

	public void setDepartmentId(Long departmentId) {
		this.departmentId = departmentId;
	}

	public String getShortCode() {
		return shortCode;
	}

	public void setShortCode(String shortCode) {
		this.shortCode = shortCode;
	}
	

}
