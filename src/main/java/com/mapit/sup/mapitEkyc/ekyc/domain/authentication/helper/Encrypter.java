package com.mapit.sup.mapitEkyc.ekyc.domain.authentication.helper;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.Security;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.TimeZone;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.modes.GCMBlockCipher;
import org.bouncycastle.crypto.params.AEADParameters;
import org.bouncycastle.crypto.params.KeyParameter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.ResourceUtils;

import com.mapit.sup.mapitEkyc.constants.EkycConstants;



@Service
public class Encrypter {
	private static String prod;
	@Value("${aadhaar.ekyc.prod}")
	public void setProd(String prod) {
		Encrypter.prod = prod;
	}
	//protected static Logger logger = Logger.getLogger(Encrypter.class);
	private static final String JCE_PROVIDER = "BC";

	private static final int SYMMETRIC_KEY_SIZE = 256;

	// Authentication tag length - in bits
	public static final int AUTH_TAG_SIZE_BITS = 128;

	// IV length - last 96 bits of ISO format timestamp
	public static final int IV_SIZE_BITS = 96;

	// Additional authentication data - last 128 bits of ISO format timestamp
	public static final int AAD_SIZE_BITS = 128;

	/** Default Size of the HMAC/Hash Value in bytes */
	private int HMAC_SIZE = 32;

	/** Hashing Algorithm Used for encryption and decryption */
	private String ALGO = "SHA-256";

	/** SHA-256 Implementation provider */
	private final static String SECURITY_PROVIDER = "BC";

	private static final String CERTIFICATE_TYPE = "X.509";

	private static final String ASYMMETRIC_ALGO = "RSA/ECB/PKCS1Padding";

	private PublicKey publicKey;
	private Date certExpiryDate;

	/*
	 * static { Security.addProvider(new BouncyCastleProvider()); }
	 */

	/** Constructor
	 * 
	 * @param publicKeyFileName
	 *            Location of UIDAI public key file (.cer file)
	 * @return */
	public void setPublicKey(String publicKeyFileName) {
		FileInputStream fileInputStream = null;
		try {
			CertificateFactory certFactory = CertificateFactory.getInstance(CERTIFICATE_TYPE, JCE_PROVIDER);
			fileInputStream = new FileInputStream(new File(publicKeyFileName));
			X509Certificate cert = (X509Certificate) certFactory.generateCertificate(fileInputStream);
			publicKey = cert.getPublicKey();
			certExpiryDate = cert.getNotAfter();
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Could not intialize encryption module", e);
		} finally {
			if (fileInputStream != null) {
				try {
					fileInputStream.close();
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}
	}

	public Encrypter() {
		// TODO Auto-generated constructor stub
	}

	/** Encrypts given data using UIDAI public key
	 * 
	 * @param data
	 *            Data to encrypt
	 * @return Encrypted data
	 * @throws IOException
	 * @throws GeneralSecurityException
	 */
	public byte[] encryptUsingPublicKey(byte[] data) throws IOException, GeneralSecurityException {
		// new AuthAUADataCreator(new
		// Encrypter("C:\\Users\\lenovo\\workspace\\department\\uidai_auth_encrypt_preprod.cer"),
		// false);
		String absolutePath="";
		if(EkycConstants.Y.equals(prod)){
			try {
				File file = ResourceUtils.getFile("classpath:uidai_auth_prod.cer");
				absolutePath=file.getAbsolutePath();
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}else{
			try {
				File file = ResourceUtils.getFile("classpath:uidai_auth_encrypt_preprod.cer");
				//File file = ResourceUtils.getFile("classpath:uidai_auth_encrypt_preprod_31_10_2020.cer");
				absolutePath=file.getAbsolutePath();
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		//setPublicKey("C:\\CoE_SVN\\codebase\\mpmsme\\mpindustry\\mpindustry-web\\src\\main\\resources\\uidai_auth_prod.cer");
		setPublicKey(absolutePath);

		//setPublicKey("C:\\Users\\lenovo\\workspace\\department\\uidai_auth_encrypt_preprod.cer");
		//setPublicKey("C:\\Users\\lenovo\\workspace\\department\\uidai_auth_prod.cer");
		// encrypt the session key with the public key
		Cipher pkCipher = Cipher.getInstance(ASYMMETRIC_ALGO, JCE_PROVIDER);
		pkCipher.init(Cipher.ENCRYPT_MODE, publicKey);
		byte[] encSessionKey = pkCipher.doFinal(data);
		return encSessionKey;
	}

	/** Creates a AES key that can be used as session key (skey)
	 * 
	 * @return
	 * @throws NoSuchAlgorithmException
	 * @throws NoSuchProviderException
	 */
	public byte[] generateSessionKey() throws NoSuchAlgorithmException, NoSuchProviderException {
		// install BC, if not already done
		if (Security.getProvider("BC") == null) {
			Security.addProvider(new org.bouncycastle.jce.provider.BouncyCastleProvider());
		}

		KeyGenerator kgen = KeyGenerator.getInstance("AES", JCE_PROVIDER);
		kgen.init(SYMMETRIC_KEY_SIZE);
		SecretKey key = kgen.generateKey();
		byte[] symmKey = key.getEncoded();
		return symmKey;
	}

	/** Returns UIDAI certificate's expiry date in YYYYMMDD format using GMT time
	 * zone. It can be used as certificate identifier
	 * 
	 * @return Certificate identifier for UIDAI public certificate */
	public String getCertificateIdentifier() {
		SimpleDateFormat ciDateFormat = new SimpleDateFormat("yyyyMMdd");
		ciDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
		/* arnav-hsmcaching-20160805 */
		//setPublicKey("C:\\Users\\lenovo\\workspace\\department\\uidai_auth_encrypt_preprod.cer");
		String absolutePath="";
		if(EkycConstants.Y.equals(prod)){
			try {
				File file = ResourceUtils.getFile("classpath:uidai_auth_prod.cer");
				absolutePath=file.getAbsolutePath();
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}else{
			try {
				File file = ResourceUtils.getFile("classpath:uidai_auth_encrypt_preprod.cer");
				//File file = ResourceUtils.getFile("classpath:uidai_auth_encrypt_preprod_31_10_2020.cer");
				absolutePath=file.getAbsolutePath();
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		//setPublicKey("C:\\CoE_SVN\\codebase\\mpmsme\\mpindustry\\mpindustry-web\\src\\main\\resources\\uidai_auth_prod.cer");
		setPublicKey(absolutePath);
		//setPublicKey("C:\\Users\\lenovo\\workspace\\department\\uidai_auth_prod.cer");
		String certificateIdentifier = ciDateFormat.format(certExpiryDate);
		// String certificateIdentifier = "20171105";
		return certificateIdentifier;
	}

	public void close() {
		// TODO Auto-generated method stub
		// HSM_Manager.hsmLogout();
	}

	/** Get current ISO time
	 * 
	 * @return current time in String
	 * @throws NoSuchAlgorithmException
	 * @throws NoSuchProviderException
	 */
	public String getCurrentISOTimeInUTF8() {
		SimpleDateFormat df = new SimpleDateFormat("YYYY-MM-DD'T'hh:mm:ss");
		String timeNow = df.format(new Date());
		return timeNow;
	}

	/** Generate IV using timestamp
	 * 
	 * @param ts
	 *            - timestamp string
	 * @return 12 bytes array
	 * @throws UnsupportedEncodingException
	 */
	public byte[] generateIv(String ts) throws UnsupportedEncodingException {
		return getLastBits(ts, IV_SIZE_BITS / 8);
	}

	/** Generate AAD using timestamp
	 * 
	 * @param ts
	 *            - timestamp string
	 * @return 16 bytes array
	 * @throws UnsupportedEncodingException
	 */
	public byte[] generateAad(String ts) throws UnsupportedEncodingException {
		return getLastBits(ts, AAD_SIZE_BITS / 8);
	}

	/** Fetch specified last bits from String
	 * 
	 * @param ts
	 *            - timestamp string
	 * @param bits
	 *            - no of bits to fetch
	 * @return byte array of specified length
	 * @throws UnsupportedEncodingException
	 */
	private byte[] getLastBits(String ts, int bits) throws UnsupportedEncodingException {
		byte[] tsInBytes = ts.getBytes("UTF-8");
		return Arrays.copyOfRange(tsInBytes, tsInBytes.length - bits, tsInBytes.length);
	}

	/** Returns the 256 bit hash value of the message
	 * 
	 * @param message
	 *            full plain text
	 * 
	 * @return hash value
	 * @throws HashingException
	 * @throws HashingException
	 *             I/O errors */
	public byte[] generateHash(byte[] message) throws Exception {
		byte[] hash = null;
		try {
			MessageDigest digest = MessageDigest.getInstance(ALGO, SECURITY_PROVIDER);
			digest.reset();
			HMAC_SIZE = digest.getDigestLength();
			hash = digest.digest(message);
		} catch (GeneralSecurityException e) {
			throw new Exception("SHA-256 Hashing algorithm not available");
		}
		return hash;
	}

	/** Encrypts given data using a generated session and used ts as for all other
	 * needs.
	 * 
	 * @param inputData
	 *            - data to encrypt
	 * @param sessionKey
	 *            - Session key
	 * @param ts
	 *            - timestamp as per the PID
	 * @return encrypted data
	 * @throws IllegalStateException
	 * @throws InvalidCipherTextException
	 * @throws Exception
	 */
	public byte[] encrypt(byte[] inputData, byte[] sessionKey, String ts)
			throws IllegalStateException, InvalidCipherTextException, Exception {
		byte[] iv = this.generateIv(ts);
		byte[] aad = this.generateAad(ts);
		byte[] cipherText = this.encryptDecryptUsingSessionKey(true, sessionKey, iv, aad, inputData);
		byte[] tsInBytes = ts.getBytes("UTF-8");
		byte[] packedCipherData = new byte[cipherText.length + tsInBytes.length];
		System.arraycopy(tsInBytes, 0, packedCipherData, 0, tsInBytes.length);
		System.arraycopy(cipherText, 0, packedCipherData, tsInBytes.length, cipherText.length);
		return packedCipherData;
	}

	/** Encrypts given data using session key, iv, aad
	 * 
	 * @param cipherOperation
	 *            - true for encrypt, false otherwise
	 * @param skey
	 *            - Session key
	 * @param iv
	 *            - initialization vector or nonce
	 * @param aad
	 *            - additional authenticated data
	 * @param data
	 *            - data to encrypt
	 * @return encrypted data
	 * @throws IllegalStateException
	 * @throws InvalidCipherTextException
	 */
	public byte[] encryptDecryptUsingSessionKey(boolean cipherOperation, byte[] skey, byte[] iv, byte[] aad,
			byte[] data) throws IllegalStateException, InvalidCipherTextException {

		AEADParameters aeadParam = new AEADParameters(new KeyParameter(skey), AUTH_TAG_SIZE_BITS, iv, aad);
		GCMBlockCipher gcmb = new GCMBlockCipher(new AESEngine());

		gcmb.init(cipherOperation, aeadParam);
		int outputSize = gcmb.getOutputSize(data.length);
		byte[] result = new byte[outputSize];
		int processLen = gcmb.processBytes(data, 0, data.length, result, 0);
		gcmb.doFinal(result, processLen);

		return result;
	}
}
