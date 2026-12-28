package com.mapit.sup.entity;

import org.hibernate.annotations.SQLRestriction;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "dept_subrole_feature_mapping")
//@Where(clause = "is_enabled='Y'")
@SQLRestriction( "is_enabled='Y'")
public class DepartmentSubroleFeatureMapping {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "ID")
	private int id;

	@Column(name = "sub_role")
	private String subRole;

	@Column(name = "dept_feature")
	private int deptFeature;

	@Column(name = "is_enabled")
	private String is_enabled;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getSubRole() {
		return subRole;
	}

	public void setSubRole(String subRole) {
		this.subRole = subRole;
	}

	public String getIs_enabled() {
		return is_enabled;
	}

	public void setIs_enabled(String is_enabled) {
		this.is_enabled = is_enabled;
	}

	public int getDeptFeature() {
		return deptFeature;
	}

	public void setDeptFeature(int deptFeature) {
		this.deptFeature = deptFeature;
	}

}
