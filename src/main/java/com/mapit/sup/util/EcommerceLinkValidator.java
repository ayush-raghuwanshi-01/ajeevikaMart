package com.mapit.sup.util;

import java.net.URI;
import java.util.regex.Pattern;

/**
 * Optional e-commerce links. Rules match the inventory and SHG forms:
 * Flipkart field accepts only Flipkart hosts, Amazon field only Amazon hosts,
 * Other accepts any http/https link. Saved links are limited to 200 characters.
 */
public final class EcommerceLinkValidator {

    public static final int MAX_LENGTH = 200;

    private static final Pattern FLIPKART_HOST = Pattern.compile(
            "^(?:[a-z0-9-]+\\.)*(?:flipkart\\.(?:(?:co|com)\\.)?[a-z]{2,3}|fkrt\\.(?:it|cc|co))$");
    private static final Pattern AMAZON_HOST = Pattern.compile(
            "^(?:[a-z0-9-]+\\.)*(?:amazon\\.(?:(?:co|com|org|net|gov|edu)\\.)?[a-z]{2,3}|amzn\\.[a-z]{2,4}|a\\.co)$");
    private static final Pattern BLOCKED_IN_OTHER = Pattern.compile(
            "(^|\\.)(amazon\\.[a-z.]+|amzn\\.[a-z]+|a\\.co|flipkart\\.com|fkrt\\.[a-z]+)$");

    private EcommerceLinkValidator() {
    }

    /** Returns the first error message, or null when all filled links are valid. */
    public static String validate(String flipkart, String amazon, String other) {
        String error = check(flipkart, "Flipkart", FLIPKART_HOST,
                "Only a Flipkart link (for example flipkart.com or flipkart.in) is allowed here");
        if (error == null) {
            error = check(amazon, "Amazon", AMAZON_HOST,
                    "Only an Amazon link (for example amazon.in or amazon.com) is allowed here");
        }
        if (error == null) {
            error = checkOther(other);
        }
        return error;
    }

    private static String check(String link, String name, Pattern hostPattern, String hostMessage) {
        if (link == null || link.trim().isEmpty()) {
            return null;
        }
        String v = link.trim();
        if (v.length() > MAX_LENGTH) {
            return name + " link can be at most " + MAX_LENGTH + " characters";
        }
        String host = hostOf(v);
        if (host == null) {
            return "Enter a valid " + name + " link starting with http:// or https://";
        }
        if (!hostPattern.matcher(host).matches()) {
            return hostMessage;
        }
        return null;
    }

    private static String checkOther(String link) {
        if (link == null || link.trim().isEmpty()) {
            return null;
        }
        String v = link.trim();
        if (v.length() > MAX_LENGTH) {
            return "Other store link can be at most " + MAX_LENGTH + " characters";
        }
        String host = hostOf(v);
        if (host == null) {
            return "Enter a valid link starting with http:// or https://";
        }
        if (BLOCKED_IN_OTHER.matcher(host.replaceAll("\\.$", "")).find()) {
            return "Amazon and Flipkart links go in their own fields";
        }
        return null;
    }

    private static String hostOf(String value) {
        try {
            URI uri = new URI(value);
            String scheme = uri.getScheme();
            if (scheme == null || !(scheme.equalsIgnoreCase("http") || scheme.equalsIgnoreCase("https"))) {
                return null;
            }
            if (uri.getUserInfo() != null) {
                return null;
            }
            String host = uri.getHost();
            if (host == null || !host.contains(".")) {
                return null;
            }
            return host.toLowerCase();
        } catch (Exception e) {
            return null;
        }
    }
}
