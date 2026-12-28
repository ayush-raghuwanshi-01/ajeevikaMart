package com.mapit.sup.trade.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import com.mapit.sup.exception.DataNotFoundException;
import com.mapit.sup.trade.dto.ApiResponse;

import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;

@RestControllerAdvice
public class GlobalExceptionHandler {

	public static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

	private ResponseEntity<ApiResponse<Object>> badRequest(String msg) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.fail(msg));
	}

	private ResponseEntity<ApiResponse<Object>> notFound(String msg) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.fail(msg));
	}

	private ResponseEntity<ApiResponse<Object>> forbidden(String msg) {
		return ResponseEntity.status(HttpStatus.FORBIDDEN).body(ApiResponse.fail(msg));
	}

	private ResponseEntity<ApiResponse<Object>> serverError(String msg) {
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ApiResponse.fail(msg));
	}

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiResponse<Object>> handleResourceNotFound(ResourceNotFoundException ex) {
		logger.warn("Resource not found: {}", ex.getMessage());
		return notFound("Resource not found");
	}

	@ExceptionHandler(DataNotFoundException.class)
	public ResponseEntity<ApiResponse<Object>> handleDataNotFound(DataNotFoundException ex) {
		logger.warn("Data not found: {}", ex.getMessage());
		return notFound("Data not found");
	}

	@ExceptionHandler(EntityNotFoundException.class)
	public ResponseEntity<ApiResponse<Object>> handleEntityNotFound(EntityNotFoundException ex) {
		logger.warn("Entity not found: {}", ex.getMessage());
		return notFound("Resource not found");
	}

	@ExceptionHandler(BadRequestException.class)
	public ResponseEntity<ApiResponse<Object>> handleBadRequestException(BadRequestException ex) {
		logger.warn("Bad request: {}", ex.getMessage());
		return badRequest("Invalid request parameters");
	}

	@ExceptionHandler(RetryPaymentException.class)
	public ResponseEntity<ApiResponse<Object>> handleRetryPaymentException(RetryPaymentException ex) {
		logger.warn("Retry payment request rejected: {}", ex.getMessage());
		return badRequest(ex.getMessage());
	}

	@ExceptionHandler(MethodArgumentTypeMismatchException.class)
	public ResponseEntity<ApiResponse<Object>> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
		logger.warn("Type mismatch param='{}' value='{}' requiredType='{}'",
				ex.getName(),
				ex.getValue(),
				(ex.getRequiredType() != null ? ex.getRequiredType().getSimpleName() : "unknown"));
		return badRequest("Invalid request parameters");
	}

	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<ApiResponse<Object>> handleConstraintViolation(ConstraintViolationException ex) {
		logger.warn("Constraint violation: {}", ex.getMessage());
		return badRequest("Invalid request parameters");
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiResponse<Object>> handleMethodArgumentNotValid(MethodArgumentNotValidException ex) {
		logger.warn("Method argument not valid: {}", ex.getMessage());
		return badRequest("Invalid request parameters");
	}

	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<ApiResponse<Object>> handleNotReadable(HttpMessageNotReadableException ex) {
		logger.warn("Message not readable: {}", ex.getMessage());
		return badRequest("Invalid request body");
	}

	@ExceptionHandler(NumberFormatException.class)
	public ResponseEntity<ApiResponse<Object>> handleNumberFormat(NumberFormatException ex) {
		logger.warn("Number format exception: {}", ex.getMessage());
		return badRequest("Invalid request parameters");
	}

	@ExceptionHandler(LinkValidationException.class)
	public ResponseEntity<ApiResponse<Object>> handleLinkValidation(LinkValidationException ex) {
		logger.warn("Link validation failed: {}", ex.getMessage());
		return badRequest(ex.getMessage());
	}

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<ApiResponse<Object>> handleIllegalArgument(IllegalArgumentException ex) {
		logger.warn("Illegal argument: {}", ex.getMessage());
		return badRequest("Invalid request parameters");
	}

	@ExceptionHandler(AccessDeniedException.class)
	public ResponseEntity<ApiResponse<Object>> handleAccessDenied(AccessDeniedException ex) {
		logger.warn("Access denied: {}", ex.getMessage());
		return forbidden("Access denied");
	}

	@ExceptionHandler(DataAccessException.class)
	public ResponseEntity<ApiResponse<Object>> handleDataAccess(DataAccessException ex) {
		logger.error("Data access exception", ex);
		return serverError("Internal server error");
	}

	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<ApiResponse<Object>> handleRuntimeException(RuntimeException ex) {
		logger.error("Runtime exception occurred", ex);
		return serverError("Internal server error");
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiResponse<Object>> handleException(Exception ex) {
		logger.error("Unhandled exception occurred", ex);
		return serverError("Internal server error");
	}

	@ExceptionHandler(NoResourceFoundException.class)
	public ResponseEntity<?> handleNoResourceFound(
			NoResourceFoundException ex,
			HttpServletRequest request) throws NoResourceFoundException {

		String uri = request.getRequestURI();
		if (uri != null && uri.contains("/images/")) {
			logger.warn("Image not found: {}", uri);
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		throw ex;
	}
}
