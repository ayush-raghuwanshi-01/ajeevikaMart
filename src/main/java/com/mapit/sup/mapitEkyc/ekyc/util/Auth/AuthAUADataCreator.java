package com.mapit.sup.mapitEkyc.ekyc.util.Auth;

import java.io.StringWriter;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.Date;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;

import com.mapit.sup.mapitEkyc.ekyc.domain.authentication.helper.Encrypter;
import com.mapit.sup.mapitEkyc.ekyc.domain.authentication.requestData.Pid;
import com.mapit.sup.mapitEkyc.ekyc.domain.authentication.subservice.EncPidResult;



public class AuthAUADataCreator {

	private Encrypter encrypter;

	private byte[] sessionKey;

	private String certificateIdentifier;

	private byte[] encXMLPIDData;

	private byte[] encryptedHmacBytes;

	/**
	 * @return the encrypter
	 */
	public Encrypter getEncrypter() {
		return encrypter;
	}

	/**
	 * @param encrypter
	 *            the encrypter to set
	 */
	public void setEncrypter(Encrypter encrypter) {
		this.encrypter = encrypter;
	}

	public byte[] getSessionKey() {
		return sessionKey;
	}

	public String getCertificateIdentifier() {
		return certificateIdentifier;
	}

	public byte[] getEncXMLPIDData() {
		return encXMLPIDData;
	}

	public byte[] getEncryptedHmacBytes() {
		return encryptedHmacBytes;
	}

	private static final String RANDOM_ALGORITH_NAME = "SHA1PRNG";

	private long expiryTime = 10 * 60 * 1000; // 10 minutes for testing purpose.

	private SecureRandom secureSeedGenerator;
	private boolean useSSK = false;

	/**
	 * Constructor
	 * 
	 * @param encrypter
	 *            For encryption of Pid
	 * @param useSynchronizedSesionKey
	 *            Flag indicating whether synchronized sesssion key should be used.
	 */
	public AuthAUADataCreator(Encrypter encrypter, boolean useSynchronizedSesionKey) {
		this.encrypter = encrypter;
		this.useSSK = useSynchronizedSesionKey;

		try {
			this.secureSeedGenerator = SecureRandom.getInstance(RANDOM_ALGORITH_NAME);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public AuthAUADataCreator(Object pid, EncPidResult encPidResult) {

		try {
			byte[] rawPid = null;
			byte[] encryptedSessionKey = null;

			byte[] pidXmlBytes = createPidXML((Pid) pid).getBytes("UTF-8");

			byte[] sessionKey = null;
			sessionKey = new Encrypter().generateSessionKey();
			String ts = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss")
					.format(((Pid) pid).getTs().toGregorianCalendar().getTime());
			System.out.println(new Date());
			byte[] encXMLPIDData = new Encrypter().encrypt(pidXmlBytes, sessionKey, ts);
			byte[] hmac = new Encrypter().generateHash(pidXmlBytes);
			byte[] iv = new Encrypter().generateIv(ts);
			byte[] aad = new Encrypter().generateAad(ts);
			byte[] encryptedHmacBytes = new Encrypter().encryptDecryptUsingSessionKey(true, sessionKey, iv, aad, hmac);

			encryptedSessionKey = new Encrypter().encryptUsingPublicKey(sessionKey);
			String certificateIdentifier = new Encrypter().getCertificateIdentifier();
			// this.dataType = dataType;

			//encPidResult.setSkey(Base64.encode(encryptedSessionKey));
			//encPidResult.setEncPid(Base64.encode(encXMLPIDData));
			//encPidResult.setEncHmac(Base64.encode(encryptedHmacBytes));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public String createPidXML(Pid pid) {
		StringWriter pidXML = new StringWriter();

		try {
			JAXBContext.newInstance(Pid.class).createMarshaller().marshal(pid, pidXML);
		} catch (JAXBException e) {
			e.printStackTrace();
		}

		System.out.println(pidXML.toString());

		return pidXML.toString();
	}
}
