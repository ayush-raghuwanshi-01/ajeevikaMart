package com.mapit.sup.util;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;

import javax.crypto.AEADBadTagException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.codec.DecoderException;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.codec.binary.Hex;

public class AesUtil {

    private static final String LEGACY_TRANSFORMATION = "AES/CBC/PKCS5Padding";
    private static final String MODERN_TRANSFORMATION = "AES/GCM/NoPadding";

    // v2 prefix for AES-GCM payload
    private static final String V2_PREFIX = "v2:";

    // GCM recommended nonce size = 12 bytes
    private static final int GCM_NONCE_LENGTH_BYTES = 12;
    private static final int GCM_TAG_LENGTH_BITS = 128;

    private final int keySize;
    private final int iterationCount;
    private final SecureRandom secureRandom = new SecureRandom();

    public AesUtil(int keySize, int iterationCount) {
        this.keySize = keySize;
        this.iterationCount = iterationCount;
    }

    /**
     * Encrypts plaintext.
     *
     * Backward compatible strategy:
     * - Always encrypt NEW values using AES-GCM with random nonce (embedded in output).
     * - Output format: "v2:" + Base64( nonce || ciphertext+tag )
     *
     * Note: method signature unchanged to avoid breaking callers.
     * The "iv" param is kept for legacy compatibility but not used for v2 encryption.
     */
    public String encrypt(String salt, String iv, String passphrase, String plaintext) {
        try {
            SecretKey key = generateKey(salt, passphrase);
            if (key == null) {
                throw new IllegalStateException("Unable to derive encryption key");
            }

            byte[] nonce = new byte[GCM_NONCE_LENGTH_BYTES];
            secureRandom.nextBytes(nonce);

            Cipher c = Cipher.getInstance(MODERN_TRANSFORMATION);
            GCMParameterSpec gcmSpec = new GCMParameterSpec(GCM_TAG_LENGTH_BITS, nonce);
            c.init(Cipher.ENCRYPT_MODE, key, gcmSpec);

            byte[] ct = c.doFinal(plaintext.getBytes(StandardCharsets.UTF_8));

            // pack: nonce || ct
            byte[] out = new byte[nonce.length + ct.length];
            System.arraycopy(nonce, 0, out, 0, nonce.length);
            System.arraycopy(ct, 0, out, nonce.length, ct.length);

            return V2_PREFIX + base64(out);

        } catch (GeneralSecurityException e) {
            throw fail(e);
        }
    }

    /**
     * Decrypts ciphertext.
     *
     * Supports:
     * - v2 AES-GCM: ciphertext starts with "v2:"
     * - legacy AES-CBC: uses provided hex(iv) and Base64 ciphertext (existing behavior)
     */
    public String decrypt(String salt, String iv, String passphrase, String ciphertext) {
        if (ciphertext == null) return null;

        try {
            SecretKey key = generateKey(salt, passphrase);
            if (key == null) return null;

            // v2 (AES-GCM)
            if (ciphertext.startsWith(V2_PREFIX)) {
                String payload = ciphertext.substring(V2_PREFIX.length());
                byte[] packed = base64(payload);

                if (packed == null || packed.length <= GCM_NONCE_LENGTH_BYTES) return null;

                byte[] nonce = new byte[GCM_NONCE_LENGTH_BYTES];
                byte[] ct = new byte[packed.length - GCM_NONCE_LENGTH_BYTES];

                System.arraycopy(packed, 0, nonce, 0, GCM_NONCE_LENGTH_BYTES);
                System.arraycopy(packed, GCM_NONCE_LENGTH_BYTES, ct, 0, ct.length);

                Cipher c = Cipher.getInstance(MODERN_TRANSFORMATION);
                GCMParameterSpec gcmSpec = new GCMParameterSpec(GCM_TAG_LENGTH_BITS, nonce);
                c.init(Cipher.DECRYPT_MODE, key, gcmSpec);

                byte[] pt = c.doFinal(ct);
                return new String(pt, StandardCharsets.UTF_8);
            }

            // legacy (AES-CBC)
            byte[] decrypted = doFinalLegacyCbc(Cipher.DECRYPT_MODE, key, iv, base64(ciphertext));
            if (decrypted == null) return null;
            return new String(decrypted, StandardCharsets.UTF_8);

        } catch (AEADBadTagException badTag) {
            // tampered/invalid ciphertext for GCM
            return null;
        } catch (Exception e) {
            return null;
        }
    }

    // ---------- Legacy CBC implementation (unchanged behaviour) ----------

    private byte[] doFinalLegacyCbc(int mode, SecretKey key, String iv, byte[] bytes) {
        try {
            if (bytes == null) return null;

            Cipher c = Cipher.getInstance(LEGACY_TRANSFORMATION);
            c.init(mode, key, new IvParameterSpec(hex(iv)));
            return c.doFinal(bytes);

        } catch (BadPaddingException | IllegalBlockSizeException e) {
            return null;
        } catch (Exception e) {
            return null;
        }
    }

    // ---------- Key derivation ----------

    private SecretKey generateKey(String salt, String passphrase) {
        try {
            if (salt == null || passphrase == null) return null;

            // Keeping SHA1 for backward compatibility (your current scheme).
            // If you want, we can upgrade to PBKDF2WithHmacSHA256 safely as well.
            SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1");
            KeySpec spec = new PBEKeySpec(passphrase.toCharArray(), hex(salt), iterationCount, keySize);
            byte[] keyBytes = factory.generateSecret(spec).getEncoded();
            return new SecretKeySpec(keyBytes, "AES");

        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            return null;
        }
    }

    // ---------- Helpers (same as your existing style) ----------

    public static String random(int length) {
        byte[] salt = new byte[length];
        new SecureRandom().nextBytes(salt);
        return hex(salt);
    }

    public static String base64(byte[] bytes) {
        return Base64.encodeBase64String(bytes);
    }

    public static byte[] base64(String str) {
        try {
            return Base64.decodeBase64(str);
        } catch (Exception e) {
            return null;
        }
    }

    public static String hex(byte[] bytes) {
        return Hex.encodeHexString(bytes);
    }

    public static byte[] hex(String str) {
        try {
            return Hex.decodeHex(str.toCharArray());
        } catch (DecoderException e) {
            throw new IllegalStateException(e);
        }
    }

    private IllegalStateException fail(Exception e) {
        return new IllegalStateException(e);
    }
}
