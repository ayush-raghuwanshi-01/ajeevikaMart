package com.mapit.sup.trade.dto;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.webmvc.error.ErrorController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class ApiErrorController implements ErrorController {

    private static final Logger logger = LoggerFactory.getLogger(ApiErrorController.class);

    private static final String PATH = "/error";

    @RequestMapping(PATH)
    public ResponseEntity<ApiResponse<Object>> handleError(HttpServletRequest request) {

        Object statusObj = request.getAttribute("jakarta.servlet.error.status_code");
        int statusCode = (statusObj instanceof Integer) ? (Integer) statusObj : 500;

        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
        try {
            status = HttpStatus.valueOf(statusCode);
        } catch (Exception ignore) { /* fallback 500 */ }

        // IMPORTANT: don’t return path/URI/message to client (scanner flags it)
        // Log minimal internal info for troubleshooting
        Object uri = request.getAttribute("jakarta.servlet.error.request_uri");
        logger.warn("Error handled at /error status={} uri={}", statusCode, uri);

        String msg;
        if (status == HttpStatus.NOT_FOUND) {
            msg = "Resource not found";
        } else if (status == HttpStatus.METHOD_NOT_ALLOWED) {
            msg = "Method not allowed";
        } else if (status == HttpStatus.BAD_REQUEST) {
            msg = "Bad request";
        } else if (status == HttpStatus.UNAUTHORIZED) {
            msg = "Unauthorized";
        } else if (status == HttpStatus.FORBIDDEN) {
            msg = "Forbidden";
        } else {
            msg = "Internal server error";
        }

        ApiResponse<Object> body = new ApiResponse<>(false, msg, null);
        return ResponseEntity.status(status).body(body);
    }
//
//    @Override
//    public String getErrorPath() {
//        return PATH;
//    }
}

