package com.mapit.sup.config;

import java.util.Map;

import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

import com.mapit.sup.bean.ResponseObject;
import com.mapit.sup.trade.dto.ApiResponse;

@ControllerAdvice
public class LocalizedResponseAdvice implements ResponseBodyAdvice<Object> {

	private final ApiMessageTranslator messageTranslator;

	public LocalizedResponseAdvice(ApiMessageTranslator messageTranslator) {
		this.messageTranslator = messageTranslator;
	}

	@Override
	public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
		return true;
	}

	@Override
	public Object beforeBodyWrite(Object body, MethodParameter returnType, MediaType selectedContentType,
			Class<? extends HttpMessageConverter<?>> selectedConverterType, ServerHttpRequest request,
			ServerHttpResponse response) {
		if (!RequestLanguage.isHindi() || body == null) {
			return body;
		}
		if (body instanceof ApiResponse<?> apiResponse) {
			apiResponse.setMessage(translate(apiResponse.getMessage()));
			return apiResponse;
		}
		if (body instanceof ResponseObject responseObject) {
			responseObject.setMessage(translate(responseObject.getMessage()));
			responseObject.setSuccessMessage(translate(responseObject.getSuccessMessage()));
			responseObject.setErrorMessage(translate(responseObject.getErrorMessage()));
			return responseObject;
		}
		if (body instanceof Map<?, ?> map) {
			translateMapMessage(map, "message");
			translateMapMessage(map, "successMessage");
			translateMapMessage(map, "errorMessage");
		}
		return body;
	}

	@SuppressWarnings("unchecked")
	private void translateMapMessage(Map<?, ?> map, String key) {
		Object value = map.get(key);
		if (value instanceof String text) {
			((Map<Object, Object>) map).put(key, translate(text));
		}
	}

	private String translate(String message) {
		if (message == null || message.isBlank()) {
			return message;
		}
		return messageTranslator.translate(message);
	}
}
