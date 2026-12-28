package com.mapit.sup.trade.dto;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Standard storefront API envelope: {@code { status, message, data }}.
 * {@code status} is always boolean; {@code data} may be a list, object, or null.
 */
public class ApiResponse<T> {
	private boolean status;
	private String message;
	private T data;

	public ApiResponse() {
	}

	public ApiResponse(boolean status, String message, T data) {
		this.status = status;
		this.message = message;
		this.data = data;
	}

	public static <T> ApiResponse<T> ok(T data) {
		return new ApiResponse<>(true, "Success", data);
	}

	public static <T> ApiResponse<T> ok(String message, T data) {
		return new ApiResponse<>(true, message, data);
	}

	public static <T> ApiResponse<T> fail(String message) {
		return new ApiResponse<>(false, message, null);
	}

	public static <T> ApiResponse<T> fail(String message, T data) {
		return new ApiResponse<>(false, message, data);
	}

	/**
	 * Bridge legacy {@code ResponseObject} into the standard envelope.
	 * Supports both successMessage/errorMessage CUD style and status/message/object style.
	 */
	@SuppressWarnings("unchecked")
	public static ApiResponse<Object> fromResponseObject(com.mapit.sup.bean.ResponseObject response) {
		if (response == null) {
			return fail("Request failed");
		}
		Object data = packResponseObjectData(response);
		if (response.getErrorMessage() != null && !response.getErrorMessage().isBlank()) {
			return fail(response.getErrorMessage(), data);
		}
		if (response.getSuccessMessage() != null && !response.getSuccessMessage().isBlank()) {
			return ok(response.getSuccessMessage(), data);
		}
		String msg = response.getMessage();
		if (response.isStatus()) {
			if (msg == null || msg.isBlank()) {
				msg = "Success";
			}
			return ok(msg, data);
		}
		if (msg != null && !msg.isBlank()) {
			return fail(msg, data);
		}
		return fail("Request failed", data);
	}

	private static Object packResponseObjectData(com.mapit.sup.bean.ResponseObject response) {
		if (response.getObject() != null) {
			return response.getObject();
		}
		if (response.getId() != null
				&& response.getResponseMap() == null
				&& response.getDecision() == null) {
			return response.getId();
		}
		boolean hasExtras = response.getResponseMap() != null
				|| (response.getDecision() != null && !response.getDecision().isBlank())
				|| response.getId() != null
				|| response.isFlag()
				|| (response.getNumber() != null && !response.getNumber().isBlank());
		if (!hasExtras) {
			return null;
		}
		Map<String, Object> data = new LinkedHashMap<>();
		if (response.getId() != null) {
			data.put("id", response.getId());
		}
		if (response.getDecision() != null && !response.getDecision().isBlank()) {
			data.put("decision", response.getDecision());
		}
		if (response.getResponseMap() != null) {
			data.put("responseMap", response.getResponseMap());
		}
		if (response.getNumber() != null && !response.getNumber().isBlank()) {
			data.put("number", response.getNumber());
		}
		if (response.isFlag()) {
			data.put("flag", true);
		}
		return data.isEmpty() ? null : data;
	}

	public boolean isStatus() {
		return status;
	}

	public void setStatus(boolean status) {
		this.status = status;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public T getData() {
		return data;
	}

	public void setData(T data) {
		this.data = data;
	}

}
