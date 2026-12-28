package com.mapit.sup.util;

import java.util.Locale;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;

/**
 * Optional GSTIN / PAN format validation for SHG registration.
 */
public final class ShgTaxValidationUtil {

	private static final Pattern PAN_PATTERN = Pattern.compile("^[A-Z]{5}[0-9]{4}[A-Z]{1}$");

	/** 15-character GSTIN structure (2 state + 10 PAN + entity + Z + check char). */
	private static final Pattern GSTIN_PATTERN = Pattern.compile(
			"^[0-9]{2}[A-Z]{5}[0-9]{4}[A-Z]{1}[1-9A-Z]{1}Z[0-9A-Z]{1}$");

	private ShgTaxValidationUtil() {
	}

	public static String normalizePan(String pan) {
		if (StringUtils.isBlank(pan)) {
			return null;
		}
		return pan.trim().toUpperCase(Locale.ROOT);
	}

	public static String normalizeGstin(String gstin) {
		if (StringUtils.isBlank(gstin)) {
			return null;
		}
		return gstin.trim().toUpperCase(Locale.ROOT);
	}

	/** Returns error message, or null when valid / blank. */
	public static String validatePanOptional(String pan) {
		String normalized = normalizePan(pan);
		if (normalized == null) {
			return null;
		}
		if (normalized.length() != 10) {
			return "PAN must be exactly 10 characters.";
		}
		if (!PAN_PATTERN.matcher(normalized).matches()) {
			return "Invalid PAN format. Expected 5 letters, 4 digits, 1 letter.";
		}
		return null;
	}

	/** Returns error message, or null when valid / blank. */
	public static String validateGstinOptional(String gstin) {
		String normalized = normalizeGstin(gstin);
		if (normalized == null) {
			return null;
		}
		if (normalized.length() != 15) {
			return "GSTIN must be exactly 15 characters.";
		}
		if (!GSTIN_PATTERN.matcher(normalized).matches()) {
			return "Invalid GSTIN format. Expected a valid 15-character GSTIN.";
		}
		return null;
	}

	public static String validateGstAndPanOptional(String gstin, String pan) {
		String panError = validatePanOptional(pan);
		if (panError != null) {
			return panError;
		}
		return validateGstinOptional(gstin);
	}
}
