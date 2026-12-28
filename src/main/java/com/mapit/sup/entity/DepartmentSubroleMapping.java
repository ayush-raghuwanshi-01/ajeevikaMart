package com.mapit.sup.entity;

//import org.hibernate.annotations.Where;
import org.hibernate.annotations.SQLRestriction;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "dept_subrole_mapping")
//@Where
@SQLRestriction("is_enabled='Y'")
public class DepartmentSubroleMapping {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "ID")
	private Long id;

	

	@Column(name = "dept_subrole")
	private String deptSubRole;

	@Column(name = "is_enabled")
	private String is_enabled;
	
	@Column(name="sub_department_id")
	private Long subDepartmentId;
	
	@Column(name="demographytype_id")
	private Long demographytypeId;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	

	public String getIs_enabled() {
		return is_enabled;
	}

	public void setIs_enabled(String is_enabled) {
		this.is_enabled = is_enabled;
	}

	public String getDeptSubRole() {
		return deptSubRole;
	}

	public void setDeptSubRole(String deptSubRole) {
		this.deptSubRole = deptSubRole;
	}

	

	

}
