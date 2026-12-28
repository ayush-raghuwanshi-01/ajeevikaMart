package com.mapit.sup.entity;

import java.io.Serializable;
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
@Table(name = "tbl_mobile_sharing_rule")
public class MobileSharingRule implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "role_code_a", nullable = false, length = 50)
	private String roleCodeA;

	@Column(name = "role_code_b", nullable = false, length = 50)
	private String roleCodeB;

	@Column(name = "same_mobile_allowed", nullable = false)
	private boolean sameMobileAllowed;

	@Column(name = "remarks", length = 255)
	private String remarks;

	@Column(name = "is_active", nullable = false)
	private boolean active = true;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "created_date", nullable = false)
	private Date createdDate;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "modified_date")
	private Date modifiedDate;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getRoleCodeA() {
		return roleCodeA;
	}

	public void setRoleCodeA(String roleCodeA) {
		this.roleCodeA = roleCodeA;
	}

	public String getRoleCodeB() {
		return roleCodeB;
	}

	public void setRoleCodeB(String roleCodeB) {
		this.roleCodeB = roleCodeB;
	}

	public boolean isSameMobileAllowed() {
		return sameMobileAllowed;
	}

	public void setSameMobileAllowed(boolean sameMobileAllowed) {
		this.sameMobileAllowed = sameMobileAllowed;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public Date getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	public Date getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(Date modifiedDate) {
		this.modifiedDate = modifiedDate;
	}
}
