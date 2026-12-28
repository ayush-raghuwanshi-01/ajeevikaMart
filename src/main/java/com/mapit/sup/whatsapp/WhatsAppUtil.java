package com.mapit.sup.whatsapp;

public class WhatsAppUtil {

    private WhatsAppUtil() {}

    // Convert 10-digit to E.164 like +91xxxxxxxxxx (WhatsApp needs E.164)
    public static String toE164(String mobile, String defaultCountryCode) {
        if (mobile == null) return null;
        String m = mobile.trim().replaceAll("\\s+", "");

        if (m.startsWith("+")) return m;

        // if already has country code without '+'
        if (m.length() > 10 && m.matches("\\d+")) {
            return "+" + m;
        }

        // typical 10-digit India number
        if (m.length() == 10 && m.matches("\\d+")) {
            return "+" + defaultCountryCode + m;
        }

        // fallback
        return m.startsWith("+") ? m : ("+" + m);
    }
}
