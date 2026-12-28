package com.mapit.sup.config;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Component;

@Component
public class HttpsFilter implements Filter {

	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws java.io.IOException, ServletException {

		HttpServletRequest req = (HttpServletRequest) request;
		HttpServletResponse res = (HttpServletResponse) response;

		String uri = req.getRequestURI();
		String getProtocol = req.getScheme();
		String getDomain = req.getServerName();
		String getPort = Integer.toString(req.getServerPort());

		if (getProtocol.toLowerCase().equals("http")) {

			// Set response content type
//			response.setContentType("text/html");

			// New location to be redirected
			
			if(getDomain.startsWith("www.")) {
				getDomain = getDomain.replaceAll("www.", "");
			}
			//String httpsPath = "https" + "://" + getDomain + ":" + getPort + uri;
			// String httpsPath = "https" + "://" + getDomain + uri;

			//String site = new String(httpsPath);
			//res.setStatus(HttpServletResponse.SC_MOVED_TEMPORARILY);
			//res.setHeader("Location", site);
		}

		// Pass request back down the filter chain
		chain.doFilter(req, res);

	}

	@Override
	public void init(FilterConfig arg0) throws ServletException {

	}

	@Override
	public void destroy() {

	}

}
