package com.mapit.sup.response;

import java.util.List;

public class UploadResponseFileBean {
	private String code;
	private String message;
	private List<String> dupKeys;

	public UploadResponseFileBean(String code, String message, List<String> dupKeys) {
		super();
		this.code = code;
		this.message = message;
		this.dupKeys = dupKeys;
	}

	public UploadResponseFileBean() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public List<String> getDupKeys() {
		return dupKeys;
	}

	public void setDupKeys(List<String> dupKeys) {
		this.dupKeys = dupKeys;
	}

}
