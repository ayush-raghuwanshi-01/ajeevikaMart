package com.mapit.sup.bean;

import java.util.Map;

/********************************
@author: Narendra Maravi
Date   : 18-APR-2020
Class  : BankBean.java
 **********************************/
public class WcdBankBean  {


	private Long id;
	
	

	private String BANK;
	
	private String IFSC;
	
	private String BRANCH;
	
	private Map<String, String> listBranch;
	
	private String ADDRESS;
	
	private String CONTACT;
	
	private String CITY;
	
	private String DISTRICT;
	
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
		return IFSC;
	}

	public void setIFSC(String iFSC) {
		IFSC = iFSC;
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

	public Map<String, String> getListBranch() {
		return listBranch;
	}

	public void setListBranch(Map<String, String> listBranch) {
		this.listBranch = listBranch;
	}



}
