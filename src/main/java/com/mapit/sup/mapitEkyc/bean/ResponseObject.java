package com.mapit.sup.mapitEkyc.bean;

import java.util.List;


	public class ResponseObject {

		private String errorMessage;
		private String successMessage;
		private long id;
		private String number;
		String value;
		private List<String> errorMsgList;

		public String getValue() {
			return value;
		}

		public void setValue(String value) {
			this.value = value;
		}

		public List<String> getErrorMsgList() {
			return errorMsgList;
		}

		public void setErrorMsgList(List<String> errorMsgList) {
			this.errorMsgList = errorMsgList;
		}

		public String getErrorMessage() {
			return errorMessage;
		}

		public void setErrorMessage(String errorMessage) {
			this.errorMessage = errorMessage;
		}

		public String getSuccessMessage() {
			return successMessage;
		}

		public void setSuccessMessage(String successMessage) {
			this.successMessage = successMessage;
		}

		public long getId() {
			return id;
		}

		public void setId(long id) {
			this.id = id;
		}

		public String getNumber() {
			return number;
		}

		public void setNumber(String number) {
			this.number = number;
		}

	}

