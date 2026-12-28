package com.mapit.sup.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
/**
 * @author Narendra Maravi
 * @Date 07-DEC-2020 
 * The persistent class for the `tbl_school_session_master_config` database table.
 * 
 */
@Entity
@Table(name="tbl_school_session_master_config")
public class SchoolSessionMasterConfig implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "name")
	private String name;

	@Column(name = "enabled")
	private Short enabled;

	@Column(name = "status")
	private String status;
	
	@Column(name = "isDefaultSession")
	private Long isDefaultSession;

	public SchoolSessionMasterConfig() {
	}

	public SchoolSessionMasterConfig(Long id) {
		this.id = id;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Short getEnabled() {
		return enabled;
	}

	public void setEnabled(Short enabled) {
		this.enabled = enabled;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Long getIsDefaultSession() {
		return isDefaultSession;
	}

	public void setIsDefaultSession(Long isDefaultSession) {
		this.isDefaultSession = isDefaultSession;
	}


}
