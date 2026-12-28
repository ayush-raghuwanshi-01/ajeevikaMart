package com.mapit.sup.filter;

import java.io.IOException;
import java.util.Locale;

import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * React sends Accept-Language: hi or en on every API call.
 * Browser and mobile defaults are ignored so existing English clients stay unchanged.
 */
@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class RequestLanguageFilter extends OncePerRequestFilter {

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		Locale locale = resolveAppLocale(request.getHeader("Accept-Language"));
		org.springframework.context.i18n.LocaleContextHolder.setLocale(locale);
		request.setAttribute("appLanguage", locale.getLanguage());
		try {
			filterChain.doFilter(request, response);
		} finally {
			org.springframework.context.i18n.LocaleContextHolder.resetLocaleContext();
		}
	}

	public static Locale resolveAppLocale(String header) {
		if (header == null) {
			return Locale.ENGLISH;
		}
		String value = header.trim().toLowerCase(Locale.ROOT);
		if (value.isEmpty() || value.contains(",")) {
			return Locale.ENGLISH;
		}
		if ("hi".equals(value) || value.startsWith("hi-")) {
			return new Locale("hi");
		}
		return Locale.ENGLISH;
	}
}
