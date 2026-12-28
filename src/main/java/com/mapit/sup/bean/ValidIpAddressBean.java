package com.mapit.sup.bean;

/********************************
@author		: Narendra Maravi
String   	: 18-NOV-2020
Class  		: ValidIpAddressBean.java
**********************************/
public class ValidIpAddressBean  {

    private Integer index;

    private Long id;

    private String ipAddress;

    private String isEnabled;

	public Integer getIndex() {
		return index;
	}

	public void setIndex(Integer index) {
		this.index = index;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	public String getIsEnabled() {
		return isEnabled;
	}

	public void setIsEnabled(String isEnabled) {
		this.isEnabled = isEnabled;
	}

}
