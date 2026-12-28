package com.mapit.sup.util;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/**
 * UniPay AES util (NREGA compatible):
 * - AES/CBC/PKCS5Padding
 * - KEY: raw bytes of unipay.encryptionKey (must be 16/24/32 bytes)
 * - IV : raw bytes of unipay.iv (must be 16 bytes)
 * - Base64: standard
 */
public class UniPayAesUtil {

    private final byte[] keyBytes; // 16/24/32 bytes
    private final byte[] ivBytes;  // 16 bytes

    public UniPayAesUtil(String encryptionKey, String iv) {
        this.keyBytes = normalizeKey(encryptionKey);
        this.ivBytes  = normalizeIv16(iv);
    }

    public String encrypt(String plain) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        SecretKeySpec keySpec = new SecretKeySpec(keyBytes, "AES");
        IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);
        cipher.init(Cipher.ENCRYPT_MODE, keySpec, ivSpec);

        byte[] encrypted = cipher.doFinal(plain.getBytes(StandardCharsets.UTF_8));
        return Base64.getEncoder().encodeToString(encrypted);
    }

    public String decrypt(String enc) throws Exception {
        byte[] decoded = Base64.getDecoder().decode(enc.trim());
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        SecretKeySpec keySpec = new SecretKeySpec(keyBytes, "AES");
        IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);
        cipher.init(Cipher.DECRYPT_MODE, keySpec, ivSpec);

        byte[] decrypted = cipher.doFinal(decoded);
        return new String(decrypted, StandardCharsets.UTF_8);
    }

    // ---------- helpers ----------

    private static byte[] normalizeIv16(String iv) {
        if (iv == null) throw new IllegalArgumentException("unipay.iv is missing");
        String v = stripQuotes(iv).trim();

        byte[] b = v.getBytes(StandardCharsets.UTF_8);
        if (b.length != 16) {
            throw new IllegalArgumentException("Invalid IV length: " + b.length + " bytes. IV must be 16 bytes.");
        }
        return b;
    }

    /**
     * NREGA style: use raw UTF-8 bytes of passphrase.
     * Must be 16/24/32 bytes for AES.
     */
    private static byte[] normalizeKey(String key) {
        if (key == null || key.trim().isEmpty()) {
            throw new IllegalArgumentException("unipay.encryptionKey is missing");
        }

        String k = stripQuotes(key).trim();
        byte[] kb = k.getBytes(StandardCharsets.UTF_8);

        // ✅ AES requires 16/24/32 byte key
        if (!(kb.length == 16 || kb.length == 24 || kb.length == 32)) {
            throw new IllegalArgumentException(
                "Invalid AES key length: " + kb.length + " bytes. Expected 16/24/32 bytes. " +
                "Please verify unipay.encryptionKey (should not be serviceKey)."
            );
        }

        return kb;
    }

    private static String stripQuotes(String s) {
        String v = s;
        if ((v.startsWith("\"") && v.endsWith("\"")) || (v.startsWith("'") && v.endsWith("'"))) {
            v = v.substring(1, v.length() - 1);
        }
        return v;
    }
}
