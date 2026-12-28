package com.mapit.sup.filter;

import java.io.IOException;
import java.util.Locale;

import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Browser refresh of a React admin route is a document GET with no Bearer token.
 * Forward that HTML navigation to the packaged SPA so security does not answer
 * with the API 401 JSON. JSON API calls keep their own Accept header and stay
 * on the authenticated chain.
 */
public class SpaAdminPageFilter extends OncePerRequestFilter {

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		if (isAdminHtmlNavigation(request)) {
			request.getRequestDispatcher("/index.html").forward(request, response);
			return;
		}
		filterChain.doFilter(request, response);
	}

	private boolean isAdminHtmlNavigation(HttpServletRequest request) {
		if (!"GET".equalsIgnoreCase(request.getMethod())) {
			return false;
		}
		String accept = request.getHeader("Accept");
		if (accept == null || !accept.toLowerCase(Locale.ROOT).contains("text/html")) {
			return false;
		}
		String path = request.getServletPath();
		if (path == null || path.isEmpty()) {
			return false;
		}
		return "/admin".equals(path) || path.startsWith("/admin/");
	}
}
