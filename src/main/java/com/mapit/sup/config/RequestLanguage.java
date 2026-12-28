package com.mapit.sup.config;

import java.util.Locale;

import org.springframework.context.i18n.LocaleContextHolder;

public final class RequestLanguage {

	private RequestLanguage() {
	}

	public static boolean isHindi() {
		Locale locale = LocaleContextHolder.getLocale();
		return locale != null && "hi".equalsIgnoreCase(locale.getLanguage());
	}

	public static Locale current() {
		return isHindi() ? new Locale("hi") : Locale.ENGLISH;
	}
}
