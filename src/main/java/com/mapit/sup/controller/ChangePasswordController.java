package com.mapit.sup.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mapit.sup.dto.ChangePasswordRequest;
import com.mapit.sup.entity.Users;
import com.mapit.sup.service.UserService;
import com.mapit.sup.trade.dto.ApiResponse;

@RestController
@RequestMapping("/api/user")
public class ChangePasswordController {

	private static final Logger logger = LoggerFactory.getLogger(ChangePasswordController.class);

	@Autowired
	private UserService userService;
	
	@PostMapping("/changepassword")
	public ResponseEntity<ApiResponse<Object>> changePassword(@RequestBody ChangePasswordRequest request) {

		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		if (auth == null || auth.getName() == null || !auth.isAuthenticated()
				|| "anonymousUser".equalsIgnoreCase(auth.getName())) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
					.body(new ApiResponse<>(false, "Not authenticated", null));
		}

		Users principal = userService.findByUserName(auth.getName());
		if (principal == null) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
					.body(new ApiResponse<>(false, "User not found", null));
		}

		// Ignore client-supplied userId — always change password for the authenticated principal.
		if (request.getUserId() != null && !request.getUserId().isBlank()
				&& !String.valueOf(principal.getId()).equals(request.getUserId().trim())) {
			logger.warn("[AUTH] changepassword IDOR attempt principalId={} bodyUserId={}",
					principal.getId(), request.getUserId());
		}

		boolean success = userService.changePassword(principal.getId(), request.getOldPassword(),
				request.getNewPassword());

		if (!success) {
			return ResponseEntity.badRequest()
					.body(new ApiResponse<>(false, "Old password incorrect", null));
		}

		return ResponseEntity.ok(new ApiResponse<>(true, "Password updated successfully", null));
	}
}
