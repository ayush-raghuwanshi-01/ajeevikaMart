//upgradefix
package com.mapit.sup.config;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.intercept.AuthorizationFilter;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.header.writers.StaticHeadersWriter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.mapit.sup.authToken.CustomTokenAuthenticationFilter;
import com.mapit.sup.filter.JsonUsernamePasswordAuthenticationFilter;
import com.mapit.sup.filter.SpaAdminPageFilter;
import com.mapit.sup.handler.JsonAuthenticationFailureHandler;
import com.mapit.sup.handler.JsonAuthenticationSuccessHandler;
import com.mapit.sup.handler.RestAccessDeniedHandler;
import com.mapit.sup.handler.RestAuthenticationEntryPoint;

@Configuration
@EnableWebSecurity
public class SpringSecurityConfig {

	@Autowired
	@Qualifier("securityUserDetailsService")
	private UserDetailsService userDetailsService;

	@Autowired
	private JsonAuthenticationSuccessHandler jsonSuccessHandler;
	
	@Autowired
	private JsonAuthenticationFailureHandler jsonFailureHandler;
	
	@Autowired
	private RestAuthenticationEntryPoint restAuthEntryPoint;

	@Autowired
	private RestAccessDeniedHandler restAccessDeniedHandler;

	@Autowired
	private CustomTokenAuthenticationFilter customTokenAuthenticationFilter;

	private static final String[] SWAGGER_WHITELIST = {
		"/swagger-resources/**", "/swagger-ui.html", "/webjars/**", "/v2/api-docs",
	};

	@Autowired
    private PasswordEncoder passwordEncoder;
	
//	/**
//	 * HYBRID PasswordEncoder
//	 */
//	@Bean
//	public PasswordEncoder passwordEncoder() {
//		final BCryptPasswordEncoder bcrypt = new BCryptPasswordEncoder();
//
//		return new PasswordEncoder() {
//			@Override
//			public String encode(CharSequence rawPassword) {
//				return "{bcrypt}" + bcrypt.encode(rawPassword);
//			}
//
//			@Override
//			public boolean matches(CharSequence rawPassword, String encodedPassword) {
//				if (encodedPassword == null)
//					return false;
//
//				String stored = encodedPassword.startsWith("{bcrypt}") 
//					? encodedPassword.substring("{bcrypt}".length())
//					: encodedPassword;
//
//				if (bcrypt.matches(rawPassword, stored))
//					return true;
//
//				try {
//					String legacySha = SHAHashingUtil.encryptPassword(rawPassword.toString()).toString();
//					if (bcrypt.matches(legacySha, stored))
//						return true;
//				} catch (Exception ignore) {
//				}
//
//				return false;
//			}
//		};
//	}

	/**
	 * ✅ CORRECTED: AuthenticationManager bean for Spring Security 6.x
	 * Fixed: DaoAuthenticationProvider constructor and method names
	 */
	@Bean
	public AuthenticationManager authenticationManager() {
//		DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
//		authProvider.setUserDetailsService(userDetailsService);
		DaoAuthenticationProvider authProvider =
		        new DaoAuthenticationProvider(userDetailsService);
		authProvider.setPasswordEncoder(passwordEncoder);
		
		System.out.println("[AUTH] Configuring AuthenticationManager with HYBRID encoder");
		
		return new ProviderManager(authProvider);
	}

	/**
	 * CORS Configuration
	 */
	@Bean
	public CorsConfigurationSource corsConfigurationSource() {
		CorsConfiguration cfg = new CorsConfiguration();

		cfg.setAllowedOrigins(Arrays.asList(
			"https://raman-coe.mp.gov.in",
			"https://sarabhai-coe.mapit.gov.in",
			"https://react.aajiveekamart.in",
			"http://localhost:3000",
			"http://localhost:5173",
			"https://chambal.mp.gov.in",
			 "https://mpsrlmaajeevikamart.mp.gov.in"
		));

		cfg.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
		cfg.setAllowedHeaders(Arrays.asList(
			"Origin", "Content-Type", "Accept", "Accept-Language", "Authorization", "X-Requested-With", "Referer"
		));
		cfg.setExposedHeaders(Arrays.asList("Authorization"));
		cfg.setAllowCredentials(true);
		cfg.setMaxAge(3600L);

		CorsConfiguration unipayCfg = new CorsConfiguration();
		unipayCfg.addAllowedOrigin("*");
		unipayCfg.addAllowedMethod("POST");
		unipayCfg.addAllowedMethod("OPTIONS");
		unipayCfg.addAllowedHeader("*");
		unipayCfg.setAllowCredentials(false);
		unipayCfg.setMaxAge(3600L);

		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/api/payments/unipay/response", unipayCfg);
		source.registerCorsConfiguration("/srlm-on-wheels/unipay/response", unipayCfg);
		
		
//		source.registerCorsConfiguration("/api/**", cfg);
//		source.registerCorsConfiguration("/mpmart/**", cfg);
//		source.registerCorsConfiguration("/mpmartv/**", cfg);
//		source.registerCorsConfiguration("/fetchOdopData/**", cfg);
//		source.registerCorsConfiguration("/home/**", cfg);
//		source.registerCorsConfiguration("/feedback/**", cfg);
//		source.registerCorsConfiguration("/department/**", cfg);
//		source.registerCorsConfiguration("/admin1/**", cfg);
//		source.registerCorsConfiguration("/reports/**", cfg);
//		source.registerCorsConfiguration("/productPublished/**", cfg);
//		source.registerCorsConfiguration("/warehouse/**", cfg);
//		source.registerCorsConfiguration("/setpassword/**", cfg);
		
		source.registerCorsConfiguration("/**", cfg);
//		source.registerCorsConfiguration("/aajiveekamart/api/**", cfg);
//		source.registerCorsConfiguration("/aajiveekamart/mpmart/**", cfg);
//		source.registerCorsConfiguration("/aajiveekamart/home/**", cfg);
//		source.registerCorsConfiguration("/aajiveekamart/mpmartv/**", cfg);
//		source.registerCorsConfiguration("/aajiveekamart/fetchOdopData/**", cfg);
//		source.registerCorsConfiguration("/aajiveekamart/feedback/**", cfg);
//		source.registerCorsConfiguration("/aajiveekamart/department/**", cfg);
//		source.registerCorsConfiguration("/aajiveekamart/admin1/**", cfg);
//		source.registerCorsConfiguration("/aajiveekamart/reports/**", cfg);
//		source.registerCorsConfiguration("/aajiveekamart/productPublished/**", cfg);
//		source.registerCorsConfiguration("/aajiveekamart/warehouse/**", cfg);
//		source.registerCorsConfiguration("/aajiveekamart/setpassword/**", cfg);

		return source;
	}

	/**
	 * ✅ CORRECTED: SecurityFilterChain bean for Spring Security 6.x
	 */
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		
		JsonUsernamePasswordAuthenticationFilter jsonFilter =
			new JsonUsernamePasswordAuthenticationFilter(authenticationManager());

		jsonFilter.setFilterProcessesUrl("/api/auth/user-login");
		jsonFilter.setAuthenticationSuccessHandler(jsonSuccessHandler);
		jsonFilter.setAuthenticationFailureHandler(jsonFailureHandler);

		http
			.addFilterBefore(new SpaAdminPageFilter(), AuthorizationFilter.class)
			.cors(cors -> cors.configurationSource(corsConfigurationSource()))
			.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
			.exceptionHandling(exception -> exception
					.authenticationEntryPoint(restAuthEntryPoint)
					.accessDeniedHandler(restAccessDeniedHandler))
			.authorizeHttpRequests(authz -> authz
				// Public exceptions must stay ahead of the private rules below.
				.requestMatchers(
					"/api/auth/user-login", "/api/auth/logout", "/api/auth/me",
					"/api/auth/verify-2fa", "/api/auth/resend-2fa", "/api/auth/login-with-otp",
					"/api/auth/forgot-password/reset",
					"/captcha", "/welcome/**",
					"/api/payments/unipay/response",
					"/srlm-on-wheels/unipay/response",
					"/api/cancellation/cancellation-reasons",
					"/api/cancellation/return-reasons",
					"/feedback/product/review/**",
					"/feedback/inventory/review/**",
					"/department/pincode/**",
					"/department/fetchBlockByDistrictSRLM/**"
				).permitAll()
				// Storefront (guest) reads inventory listing and single item; writes stay private under /api/**.
				.requestMatchers(HttpMethod.GET, "/api/inventory", "/api/inventory/*").permitAll()
				.requestMatchers(SWAGGER_WHITELIST).permitAll()
				.requestMatchers(
					"/", "/index.html", "/static/**", "/assets/**", "/css/**", "/js/**", "/images/**",
					"/favicon.ico", "/manifest.json", "/asset-manifest.json", "/logo192.png", "/logo512.png"
				).permitAll()
				// Private customer paths. These must precede the broad /mpmart/** and /mpmartv/** permitAll.
				.requestMatchers(
					"/mpmart/mergeCart",
					"/mpmart/addToCart",
					"/mpmart/cart",
					"/mpmart/cart/clear",
					"/mpmart/cart/updateQuantity",
					"/mpmart/cart/increment",
					"/mpmart/cart/decrement",
					"/mpmart/cart/remove",
					"/mpmart/createOrderFromCart/**",
					"/mpmart/buyNow/createOrder",
					"/mpmart/removeFromCart",
					"/mpmart/updateCartQuantityAndPrice/**",
					"/mpmart/validateInventory",
					"/mpmart/buyNow/validateInventory",
					"/mpmart/saveCartBeforeCheckout",
					"/mpmartv/getCustomerDetailsForEditPage",
					"/mpmartv/updateCustomerDetailsForEditPage",
					"/customer/**",
					"/feedback/submitFeedback",
					"/feedback/order-item/**"
				).authenticated()
				// Admin / ops mutations — must be authenticated (ahead of broad permitAll).
				.requestMatchers(
					"/department/**",
					"/admin/**",
					"/warehouse/**"
				).authenticated()
				.requestMatchers(
					"/mpmart/updateOdopData/**"
				).authenticated()
				.requestMatchers(
					"/srlm-on-wheels/changePassword",
					"/srlm-on-wheels/sp/**",
					"/srlm-on-wheels/getProviderProfile",
					"/srlm-on-wheels/getLoggedInSpServicesList",
					"/srlm-on-wheels/addProviderServices"
				).authenticated()
				.requestMatchers(
					"/mpmartv/**",
					"/srlm-on-wheels/unipay/**",
					"/mpmart/**"
				).permitAll()
				.requestMatchers("/reports/**").authenticated()
				.requestMatchers("/api/**").authenticated()
				.anyRequest().permitAll()
			)
			.addFilterAt(jsonFilter, UsernamePasswordAuthenticationFilter.class)
			.addFilterAfter(customTokenAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
			.formLogin(form -> form.disable())
			.logout(logout -> logout.disable())
			.csrf(csrf -> csrf.disable());

		// Headers configuration
		http.headers(headers -> headers
			.cacheControl(cache -> {})
			.contentTypeOptions(cto -> {})
			.addHeaderWriter(new StaticHeadersWriter("X-Frame-Options", "DENY"))
			.addHeaderWriter(new StaticHeadersWriter("Referrer-Policy", "no-referrer"))
			.addHeaderWriter(new StaticHeadersWriter("X-XSS-Protection", "1; mode=block"))
			.addHeaderWriter(new StaticHeadersWriter("X-Download-Options", "noopen"))
			.addHeaderWriter(new StaticHeadersWriter("X-Permitted-Cross-Domain-Policies", "none"))
			.addHeaderWriter(new StaticHeadersWriter(
			        "Content-Security-Policy",
			        "default-src 'self'; " +
			        "base-uri 'self'; " +
			        "object-src 'none'; " +
			        "frame-ancestors 'none'; " +
			        "img-src 'self' data: blob: https://chambal.mp.gov.in; " +
			        "style-src 'self' 'unsafe-inline'; " +
			        "script-src 'self' 'unsafe-inline' 'unsafe-eval' https://chambal.mp.gov.in; " +
			        "connect-src 'self' https: http:; " +
			        "font-src 'self' data:; " +
			        "form-action 'self' https://chambal.mp.gov.in https://raman-coe.mp.gov.in; " +
			        "frame-src https://chambal.mp.gov.in https://raman-coe.mp.gov.in;"
			))
		);

		return http.build();
	}

	/**
	 * ✅ CORRECTED: Use lambda for ignoring paths (no WebSecurityCustomizer interface needed)
	 */
	@Bean
	public WebSecurityCustomizer webSecurityCustomizer() {
		return web -> web.ignoring()
			.requestMatchers(
				"/css/**", "/js/**", "/img/**", "/angular/**", "/index.html", "/favicon.ico",
				"/manifest.json", "/asset-manifest.json", "/static/**", "/assets/**", "/images/**"
				//, "/aajiveekamart/**"
			)
			.requestMatchers(SWAGGER_WHITELIST);
	}
}

