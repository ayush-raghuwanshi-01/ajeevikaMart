package com.mapit.sup.bean;

/****************************************************************
@author: Narendra Maravi
String   : 24-OCT-2020
Class  : SBIAckStatusMasterBean.java
******************************************************************/
public class SBIAckStatusMasterBean  {

    private Long id;

    private String ackErrorCode;

    private String description;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getAckErrorCode() {
		return ackErrorCode;
	}

	public void setAckErrorCode(String ackErrorCode) {
		this.ackErrorCode = ackErrorCode;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

}
