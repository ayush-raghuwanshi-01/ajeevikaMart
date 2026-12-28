package com.mapit.sup.exception;

public class DataNotFoundException extends RuntimeException {

	private static final long serialVersionUID = 1L;
	private String response;
	
	
	
	public DataNotFoundException(String string) {
		super();
		this.response = string;
	}
	public String getResponse() {
		return response;
	}
	public void setResponse(String response) {
		this.response = response;
	}
}