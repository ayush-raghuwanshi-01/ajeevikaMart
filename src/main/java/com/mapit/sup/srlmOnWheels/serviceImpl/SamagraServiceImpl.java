
package com.mapit.sup.srlmOnWheels.serviceImpl;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mapit.sup.srlmOnWheels.service.SamagraService;
import com.mapit.sup.trade.config.SamagraConfig;

@Service
public class SamagraServiceImpl implements SamagraService {

	private static final Logger log = LoggerFactory.getLogger(SamagraServiceImpl.class);
	private static final int AES_KEY_LENGTH = 16;
	private final RestTemplate restTemplate;
	private final SamagraConfig config;
	private final ObjectMapper objectMapper;

	public SamagraServiceImpl(RestTemplate restTemplate, SamagraConfig config, ObjectMapper objectMapper) {
		this.restTemplate = restTemplate;
		this.config = config;
		this.objectMapper = objectMapper;
	}

	@Override
	public Map<String, Object> fetchSamagraData(String samagraId) {
		Map<String, Object> result = new LinkedHashMap<>();
		try {
			if (samagraId == null || samagraId.trim().isEmpty()) {
				result.put("success", false);
				result.put("message", "Samagra ID is required");
				return result;
			}

			String memberId = samagraId.trim();

			// =============================================
			// TIMESTAMP
			// =============================================
			String timeStamp = new SimpleDateFormat("ddMMyyyyHHmmss").format(new Date());

			// =============================================
			// TOKEN
			// MD5(TimeStamp + Token Key)
			// =============================================
			String token = calculateMD5Hash(timeStamp + config.getTokenKey());

			// =============================================
			// HEADERS
			// =============================================
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);
			headers.setAccept(java.util.List.of(MediaType.APPLICATION_JSON));

			// =============================================
			// REQUEST BODY
			// =============================================
			Map<String, Object> requestBody = new LinkedHashMap<>();
			requestBody.put("MemberId", memberId);
			requestBody.put("serviceCode", config.getServiceCode());
			requestBody.put("deptCode", config.getDeptCode());
			requestBody.put("TimeStamp", timeStamp);
			requestBody.put("applicationCode", config.getAppCode());
			requestBody.put("Token", token);
			HttpEntity<Map<String, Object>> requestEntity = new HttpEntity<>(requestBody, headers);

			// =============================================
			// SAMAGRA API CALL
			// =============================================

			ResponseEntity<byte[]> apiResponse = restTemplate.exchange(config.getApiUrl(), HttpMethod.POST,
					requestEntity, byte[].class);
			System.out.println("config.getApiUrl(), -" + config.getApiUrl());
			System.out.println("requestEntity->" + requestEntity);
			System.out.println("apiResponse =" + apiResponse);

			// =============================================
			// DECODE API RESPONSE
			// =============================================
			String responseBody = decodeResponseBody(apiResponse.getBody());
			if (!hasText(responseBody)) {
				throw new IllegalStateException("Empty response received from Samagra API");
			}

			// =============================================
			// PARSE JSON
			// =============================================
			JsonNode responseJson = objectMapper.readTree(responseBody);
			System.out.println("responseJson = " + responseJson);
			int status = responseJson.path("Status").asInt(0);
			String errCode = getTextValue(responseJson, "ErrCode");
			String msg = getTextValue(responseJson, "Msg");
			String data = getTextValue(responseJson, "data");
			String requestIP = getTextValue(responseJson, "RequestIP");
			result.put("status", status);
			result.put("errCode", defaultString(errCode));
			result.put("requestIP", defaultString(requestIP));
			log.info("Samagra API response received. " + "memberId={}, status={}, " + "errCode={}, requestIP={}",
					maskSamagraId(memberId), status, errCode, requestIP);

			// =============================================
			// SAMAGRA FAILURE RESPONSE
			// =============================================

			if (status != 1) {
				System.out.println("INSIDE FAUILURE");
				String failureMessage = resolveFailureMessage(msg, data);
				result.put("success", false);
				result.put("message", failureMessage);
				result.put("samagraData", null);
				return result;
			}

			// =============================================
			// GET ENCRYPTED DATA
			// =============================================

			String encryptedPayload = resolveEncryptedPayload(data, msg);
			if (!hasText(encryptedPayload)) {
				throw new IllegalStateException("Encrypted Samagra data not found " + "in API response");
			}

			// =============================================
			// DECRYPT SAMAGRA DATA
			// =============================================
			System.out.println("encryptedPayload" + encryptedPayload);
			String decryptedData = decryptSamagraData(encryptedPayload);
			decryptedData = cleanJsonText(decryptedData);
			if (!hasText(decryptedData)) {
				throw new IllegalStateException("Samagra data decrypted " + "to an empty value");
			}

			// =============================================
			// CONVERT DECRYPTED STRING TO ACTUAL JSON
			// =============================================
			JsonNode samagraData = objectMapper.readTree(decryptedData);

			// =============================================
			// SUCCESS RESPONSE
			// =============================================
			result.put("success", true);
			result.put("message", isEncryptedPayload(msg) ? "Success" : defaultIfBlank(msg, "Success"));
			Object samagraObject = objectMapper.readValue(decryptedData, Object.class);
			result.put("samagraData", samagraObject);
			return result;

		} catch (HttpStatusCodeException ex) {
			log.error("Samagra API HTTP error. statusCode={}", ex.getStatusCode().value(), ex);
			result.clear();
			result.put("success", false);
			result.put("message", "Samagra API returned HTTP error");
			result.put("httpStatus", ex.getStatusCode().value());
			return result;

		} catch (Exception ex) {
			log.error("Error while fetching Samagra data", ex);
			result.clear();
			result.put("success", false);
			result.put("message", "Unable to fetch Samagra details");
			result.put("error", ex.getMessage());
			return result;
		}
	}

	// =====================================================
	// MD5 TOKEN
	// =====================================================

	private String calculateMD5Hash(String input) {
		try {
			MessageDigest md = MessageDigest.getInstance("MD5");

			byte[] hash = md.digest(input.getBytes(StandardCharsets.US_ASCII));
			StringBuilder result = new StringBuilder(hash.length * 2);

			for (byte value : hash) {
				result.append(String.format("%02X", value & 0xFF));
			}
			return result.toString();

		} catch (NoSuchAlgorithmException ex) {
			throw new IllegalStateException("MD5 algorithm is not available", ex);
		}
	}

	private String decryptSamagraData(String encryptedValue) {
		try {
			encryptedValue = encryptedValue.replace(" ", "+");
			byte[] iv = new byte[] { 10, 20, 30, 40, 50, 60, 70, 80 };
			byte[] key = config.getEncryptKey().substring(0, 8).getBytes(StandardCharsets.UTF_8);
			SecretKeySpec secretKey = new SecretKeySpec(key, "DES");
			IvParameterSpec ivSpec = new IvParameterSpec(iv);
			Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
			cipher.init(Cipher.DECRYPT_MODE, secretKey, ivSpec);
			byte[] decrypted = cipher.doFinal(Base64.getDecoder().decode(encryptedValue));
			return new String(decrypted, StandardCharsets.UTF_8);

		} catch (Exception ex) {
			throw new IllegalStateException("Unable to decrypt Samagra API response", ex);
		}
	}

	// =====================================================
	// RESPONSE BYTE DECODING + RAW UTF-8 BOM REMOVAL
	// =====================================================

	private String decodeResponseBody(byte[] responseBytes) {
		if (responseBytes == null || responseBytes.length == 0) {
			return null;
		}

		int offset = 0;
		if (responseBytes.length >= 3 && (responseBytes[0] & 0xFF) == 0xEF && (responseBytes[1] & 0xFF) == 0xBB
				&& (responseBytes[2] & 0xFF) == 0xBF) {
			offset = 3;
		}

		String value = new String(responseBytes, offset, responseBytes.length - offset, StandardCharsets.UTF_8);
		return cleanJsonText(value);
	}

	// =====================================================
	// CLEAN JSON
	// =====================================================

	private String cleanJsonText(String value) {
		if (value == null) {
			return null;
		}
		String cleaned = value.replace("\uFEFF", "").replace("ï»¿", "").trim();
		int objectStart = cleaned.indexOf('{');
		int arrayStart = cleaned.indexOf('[');
		int jsonStart = -1;

		if (objectStart >= 0 && arrayStart >= 0) {
			jsonStart = Math.min(objectStart, arrayStart);
		} else if (objectStart >= 0) {
			jsonStart = objectStart;
		} else if (arrayStart >= 0) {
			jsonStart = arrayStart;
		}

		if (jsonStart > 0) {
			cleaned = cleaned.substring(jsonStart);
		}
		return cleaned.trim();
	}

	// =====================================================
	// ENCRYPTED PAYLOAD RESOLUTION
	// =====================================================

	private String resolveEncryptedPayload(String data, String msg) {

		if (isEncryptedPayload(data)) {	return data;}

		if (isEncryptedPayload(msg)) {
			return msg;
		}

		if (hasText(data)) {
			return data;
		}

		return msg;
	}

	// =====================================================
	// CHECK AES CBC ENCRYPTED BASE64
	// =====================================================

	private boolean isEncryptedPayload(String value) {

		if (!hasText(value)) {
			return false;
		}

		try {
			byte[] decoded = Base64.getDecoder().decode(normalizeBase64(value));

			/*
			 * AES CBC encrypted data must align to 16-byte blocks.
			 */

			return decoded.length > 0 && decoded.length % 8 == 0;
		} catch (IllegalArgumentException ex) {
			return false;
		}
	}

	// =====================================================
	// NORMALIZE BASE64
	// =====================================================

	private String normalizeBase64(String value) {
		return value.trim().replace(" ", "+").replace("\r", "").replace("\n", "").replace("\t", "");
	}

	// =====================================================
	// GET JSON FIELD
	//
	// Also supports weird field name:
	// " data "
	// shown in supplied document sample.
	// =====================================================

	private String getTextValue(JsonNode jsonNode, String fieldName) {
		JsonNode directValue = jsonNode.get(fieldName);
		
		if (directValue != null && !directValue.isNull()) {
			return directValue.asText();
		}

		Iterator<Entry<String, JsonNode>> fields = jsonNode.fields();
		while (fields.hasNext()) {
			Entry<String, JsonNode> field = fields.next();
			if (field.getKey() != null && field.getKey().trim().equalsIgnoreCase(fieldName) && field.getValue() != null
					&& !field.getValue().isNull()) {
				return field.getValue().asText();
			}
		}

		return null;
	}

	// =====================================================
	// FAILURE MESSAGE
	// =====================================================

	private String resolveFailureMessage(String msg, String data) {
		if (hasText(msg) && !"success".equalsIgnoreCase(msg.trim())) {
			return msg.trim();
		}

		if (hasText(data)) {
			return data.trim();
		}

		return "Samagra details not found";
	}

	// =====================================================
	// MASK SAMAGRA ID FOR LOG
	// =====================================================

	private String maskSamagraId(String samagraId) {
		if (!hasText(samagraId)) {
			return "";
		}

		String value = samagraId.trim();
		if (value.length() <= 4) {
			return "****";
		}
		return "*****" + value.substring(value.length() - 4);
	}

	// =====================================================
	// UTILITY METHODS
	// =====================================================

	private boolean hasText(String value) {
		return value != null && !value.trim().isEmpty();
	}

	private String defaultString(String value) {
		return value == null ? "" : value;
	}

	private String defaultIfBlank(String value, String defaultValue) {
		return hasText(value) ? value : defaultValue;
	}
}
