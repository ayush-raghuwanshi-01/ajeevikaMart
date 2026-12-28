package com.mapit.sup.config;

import java.util.Locale;

import org.springframework.context.MessageSource;
import org.springframework.stereotype.Component;

/**
 * Translates API message text when the request language is Hindi.
 * Security handlers write JSON directly, so they use this instead of response advice.
 */
@Component
public class ApiMessageTranslator {

	private final MessageSource messageSource;

	public ApiMessageTranslator(MessageSource messageSource) {
		this.messageSource = messageSource;
	}

	public String translate(String message) {
		if (message == null || message.isBlank() || !RequestLanguage.isHindi()) {
			return message;
		}
		return messageSource.getMessage(message, null, message, new Locale("hi"));
	}
}
