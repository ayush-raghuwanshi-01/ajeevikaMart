package com.mapit.sup.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "m_bank")
public class Bank implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
	private Long id;
	
	@Column(name = "BANK")
	private String BANK;
	
	@Column(name = "IFSC")
	private String ifsc;
	
	@Column(name = "BRANCH")
	private String BRANCH;
	
	@Column(name = "ADDRESS")
	private String ADDRESS;
	
	@Column(name = "CONTACT")
	private String CONTACT;
	
	@Column(name = "CITY")
	private String CITY;
	
	@Column(name = "DISTRICT")
	private String DISTRICT;
	
	@Column(name = "STATE")
	private String STATE;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	

	public String getBANK() {
		return BANK;
	}

	public void setBANK(String bANK) {
		BANK = bANK;
	}

	public String getIFSC() {
		return ifsc;
	}

	public void setIFSC(String ifsc) {
	    this.ifsc = ifsc;
	}

	public String getBRANCH() {
		return BRANCH;
	}

	public void setBRANCH(String bRANCH) {
		BRANCH = bRANCH;
	}

	public String getADDRESS() {
		return ADDRESS;
	}

	public void setADDRESS(String aDDRESS) {
		ADDRESS = aDDRESS;
	}

	public String getCONTACT() {
		return CONTACT;
	}

	public void setCONTACT(String cONTACT) {
		CONTACT = cONTACT;
	}

	public String getDISTRICT() {
		return DISTRICT;
	}

	public void setDISTRICT(String dISTRICT) {
		DISTRICT = dISTRICT;
	}

	public String getSTATE() {
		return STATE;
	}

	public void setSTATE(String sTATE) {
		STATE = sTATE;
	}

	public String getCITY() {
		return CITY;
	}

	public void setCITY(String cITY) {
		CITY = cITY;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	



}
