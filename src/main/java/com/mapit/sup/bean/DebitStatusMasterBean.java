package com.mapit.sup.bean;

/****************************************************************
@author: Narendra Maravi
String   : 24-OCT-2020
Class  : DebitStatusMasterBean.java
******************************************************************/
public class DebitStatusMasterBean {

    private Long id;

    private String statusCode;

    private String statusDescription;


    public DebitStatusMasterBean() {
    }

    public DebitStatusMasterBean(Long id) {
        this.id = id;
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}

	public String getStatusDescription() {
		return statusDescription;
	}

	public void setStatusDescription(String statusDescription) {
		this.statusDescription = statusDescription;
	}

		
}
