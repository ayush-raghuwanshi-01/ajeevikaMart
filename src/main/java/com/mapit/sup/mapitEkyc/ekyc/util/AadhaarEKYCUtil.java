package com.mapit.sup.mapitEkyc.ekyc.util;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.Socket;
import java.net.URL;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.security.Security;
import java.util.Calendar;

import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManagerFactory;

import org.apache.commons.lang3.StringUtils;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.mapit.sup.mapitEkyc.constants.EkycConstants;
import com.mapit.sup.mapitEkyc.ekyc.EkycOtpAuthResponse;
import com.mapit.sup.mapitEkyc.ekyc.EkycOtpGenResponse;
import com.mapit.sup.mapitEkyc.ekyc.ResidentDetails;
import com.mapit.sup.mapitEkyc.ekyc.controller.authprovider.SubServiceProvider;
import com.mapit.sup.mapitEkyc.ekyc.controller.client.AuthModel;
import com.mapit.sup.mapitEkyc.ekyc.controller.client.Data;
import com.mapit.sup.mapitEkyc.ekyc.controller.client.PidData;
import com.mapit.sup.mapitEkyc.ekyc.controller.client.RootPid;
import com.mapit.sup.mapitEkyc.ekyc.controller.client.Skey;
import com.mapit.sup.mapitEkyc.ekyc.domain.authentication.helper.Encrypter;
import com.mapit.sup.mapitEkyc.ekyc.domain.authentication.subservice.EncPidResult;
import com.mapit.sup.mapitEkyc.ekyc.domain.authentication.subservice.Pid;
import com.mapit.sup.mapitEkyc.ekyc.domain.authentication.subservice.Pv;
import com.mapit.sup.mapitEkyc.ekyc.util.subservice.AuthUtil;
//import com.sun.net.ssl.internal.ssl.Provider;

@Service
public class AadhaarEKYCUtil {

	public static final Logger logger = LoggerFactory
			.getLogger(AadhaarEKYCUtil.class);

	private static String licenseKey;
	private static String memberID;
	private static String subAuaId;
	private static String otpGenerationUrl;
	private static String otpAuthenticationUrl;
	private static String deptCode;
	private static String prod;

	@Value("${aadhaar.ekyc.licenseKey}")
	public void setLicenseKey(String licenseKey) {
		AadhaarEKYCUtil.licenseKey = licenseKey;
	}

	@Value("${aadhaar.ekyc.memberID}")
	public void setMemberID(String memberID) {
		AadhaarEKYCUtil.memberID = memberID;
	}

	@Value("${aadhaar.ekyc.subAuaId}")
	public void setSubAuaId(String subAuaId) {
		AadhaarEKYCUtil.subAuaId = subAuaId;
	}

	@Value("${aadhaar.ekyc.otpGenerationUrl}")
	public void setOtpGenerationUrl(String otpGenerationUrl) {
		AadhaarEKYCUtil.otpGenerationUrl = otpGenerationUrl;
	}

	@Value("${aadhaar.ekyc.otpAuthenticationUrl}")
	public void setOtpAuthenticationUrl(String otpAuthenticationUrl) {
		AadhaarEKYCUtil.otpAuthenticationUrl = otpAuthenticationUrl;
	}

	@Value("${aadhaar.ekyc.deptCode}")
	public void setDeptCode(String deptCode) {
		AadhaarEKYCUtil.deptCode = deptCode;
	}

	@Value("${aadhaar.ekyc.prod}")
	public void setProd(String prod) {
		AadhaarEKYCUtil.prod = prod;
	}

	public static EkycOtpGenResponse generateOtp(String UID) {

		logger.info(AadhaarEKYCUtil.class.getName() + " "
				+ Thread.currentThread().getStackTrace()[1].getMethodName()
				+ " - " + "Sending eKYC request for Aadhaar No.: " + UID);

		EkycOtpGenResponse result = null;
		StringBuffer response = new StringBuffer();
		JSONObject authJson = new JSONObject();
		populateAuthJsonForOTPGeneration(authJson, licenseKey, UID, memberID,
				subAuaId);

		try {
			AadhaarEKYCUtil.doTrustToCertificates();
			URL url = new URL(otpGenerationUrl);
			HttpURLConnection connection = (HttpURLConnection) url
					.openConnection();
			connection.setDoOutput(true);
			connection.setRequestMethod("POST");
			connection.setRequestProperty("Content-Type", "application/json");
			connection.setConnectTimeout(500000);
			connection.setReadTimeout(500000);
			OutputStreamWriter out = new OutputStreamWriter(
					connection.getOutputStream());
			out.write(authJson.toString());
			out.close();
			BufferedReader in = new BufferedReader(new InputStreamReader(
					connection.getInputStream()));
			String line;

			while ((line = in.readLine()) != null) {
				response.append(line);
				response.append('\r');
			}
			in.close();
		} catch (Exception e) {
			logger.error(AadhaarEKYCUtil.class.getName() + " "
					+ Thread.currentThread().getStackTrace()[1].getMethodName()
					+ " - " + "Error while eKYC request for Aadhaar No.: "
					+ UID, e);
			e.printStackTrace();
		} finally {
			logger.info("OTP Generation URL: "+otpGenerationUrl);
			logger.info(AadhaarEKYCUtil.class.getName() + " "
					+ Thread.currentThread().getStackTrace()[1].getMethodName()
					+ " - " + "response from SRDH: " + response.toString());
			JSONObject respjsonObject = new JSONObject(response.toString());
			result = new EkycOtpGenResponse();
			result.setRet(respjsonObject.getInt("ret"));
			logger.info("ret: "+respjsonObject.getInt("ret"));
			result.setSrdhErrorCode(respjsonObject.getInt("srdhErrorCode"));
			logger.info("srdhErrorCode: "+respjsonObject.getInt("srdhErrorCode"));
			result.setTransactionId(respjsonObject.getString("transactionId"));
			logger.info("transactionId: "+respjsonObject.getString("transactionId"));
			result.setTxn(respjsonObject.getString("txn"));


			logger.info("auaErrorCode: "+respjsonObject.getString("auaErrorCode"));
			result.setAuaErrorCode(respjsonObject.getInt("auaErrorCode")+"");
//			 System.out.println("message=" + response.toString());
			logger
					.info(AadhaarEKYCUtil.class.getName()
							+ " "
							+ Thread.currentThread().getStackTrace()[1]
									.getMethodName()
							+ " - "
							+ "Response received from SRDH after sending eKYC request for Aadhaar No.: "
							+ UID + ", Response received: " + response);
		}
		return result;
	}

	public static EkycOtpAuthResponse authenticateOtp(String UID, String otp, String txn, String username) {

		logger
				.info(AadhaarEKYCUtil.class.getName()
						+ " "
						+ Thread.currentThread().getStackTrace()[1]
								.getMethodName()
						+ " - "
						+ "Sending request with OTP for Authenticating eKYC request for Aadhaar No.: "
						+ UID);

		EkycOtpAuthResponse result = null;
		StringBuffer response = new StringBuffer();
		// String licenseKey = "3a2e053a-f396-4577-8c44-196a910ed776";
		// String memberID = "170627547";
		// String subAuaId = "MPSAMGGP01";
		JSONObject authJson = new JSONObject();
		authJson.put("txn", "UKC:"+txn);
		populateAuthJsonForOTPValidation(authJson, licenseKey, UID, memberID,
				otp, subAuaId, username);

		try {
			doTrustToCertificates();
			URL url = new URL(otpAuthenticationUrl);
			HttpURLConnection connection = (HttpURLConnection) url
					.openConnection();
			connection.setDoOutput(true);
			connection.setRequestMethod("POST");
			connection.setRequestProperty("Content-Type", "application/json");
//			connection.setConnectTimeout(500000);
//			connection.setReadTimeout(500000);

			connection.setConnectTimeout(1000000);
			connection.setReadTimeout(1000000);
			OutputStreamWriter out = new OutputStreamWriter(
					connection.getOutputStream());
			out.write(authJson.toString());
			out.close();
			BufferedReader in = new BufferedReader(new InputStreamReader(
					connection.getInputStream()));
			String line;

			while ((line = in.readLine()) != null) {
				response.append(line);
				response.append('\r');
			}
			in.close();
		} catch (Exception e) {
			e.printStackTrace();
			logger
					.error(AadhaarEKYCUtil.class.getName()
							+ " "
							+ Thread.currentThread().getStackTrace()[1]
									.getMethodName()
							+ " - "
							+ "Error while sending request with OTP for authenticating eKYC request for Aadhaar No.: "
							+ UID, e);
		} finally {
			JSONObject respjsonObject = new JSONObject(response.toString());
			result = new EkycOtpAuthResponse();
			populateAuthResponseFromJsonObject(respjsonObject, result);
			// System.out.println("message=" + response.toString());
			logger
					.info(AadhaarEKYCUtil.class.getName()
							+ " "
							+ Thread.currentThread().getStackTrace()[1]
									.getMethodName()
							+ " - "
							+ "Response received from SRDH after sending request with OTP for Aadhaar No.: "
							+ UID + ", Response received: " + response);
		}
		return result;
	}

	private static void populateAuthResponseFromJsonObject(
			JSONObject respjsonObject, EkycOtpAuthResponse ekycOtpAuthResponse) {
		ekycOtpAuthResponse.setRefKey(respjsonObject
				.getString("refKey"));
		ekycOtpAuthResponse.setSrdhErrorCode(respjsonObject
				.getInt("srdhErrorCode"));
		ekycOtpAuthResponse.setTransactionId(respjsonObject
				.getString("transactionId"));
		//Rakesh
		try {
			ekycOtpAuthResponse.setTransactionCode(respjsonObject
					.getString("transactionCode"));
		} catch (Exception e) {
			// TODO: handle exception
		}

		try {
			ekycOtpAuthResponse.setRet(respjsonObject
					.getInt("ret"));
		} catch (Exception e) {
			// TODO: handle exception
		}


		JSONObject residentDetailsObj = respjsonObject
				.getJSONObject("residentDetails");
		if (null != residentDetailsObj
				&& StringUtils.isNotBlank(residentDetailsObj
						.getString("district"))) {
			ResidentDetails residentDetails = new ResidentDetails();
			populateResidentDetailsFromJsonObject(residentDetailsObj,
					residentDetails);
			ekycOtpAuthResponse.setResidentDetails(residentDetails);
		} else {
			ekycOtpAuthResponse.setAuaErrorCode(respjsonObject
					.getString("auaErrorCode"));
		}

	}

	private static void populateResidentDetailsFromJsonObject(
			JSONObject residentDetailsObj, ResidentDetails residentDetails) {
		residentDetails.setAadhaarId(residentDetailsObj.getString("aadhaarId"));
		residentDetails.setBuilding(residentDetailsObj.getString("building"));
		residentDetails.setDistrict(residentDetailsObj.getString("district"));
		residentDetails.setDob(residentDetailsObj.getString("dob"));
		/*if (null != residentDetailsObj.getString("emailId")) {
			residentDetails.setEmailId(residentDetailsObj.getString("emailId"));
		}*/
		residentDetails.setGender(residentDetailsObj.getString("gender"));
		if (null != residentDetailsObj.getString("guardianName")) {
			residentDetails.setGuardianName(residentDetailsObj.getString(
					"guardianName").trim());
		}
		residentDetails.setGuardianRelationType(residentDetailsObj
				.getString("guardianRelationType"));
		residentDetails.setLandmark(residentDetailsObj.getString("landmark"));
		residentDetails.setLocality(residentDetailsObj.getString("locality"));
		residentDetails.setMobile(residentDetailsObj.getString("mobile"));
		residentDetails.setPO(residentDetailsObj.getString("PO"));
		residentDetails.setPincode(residentDetailsObj.getString("pincode"));
		if (null != residentDetailsObj.getString("resName")) {
			residentDetails.setResName(residentDetailsObj.getString("resName")
					.trim());
		}
		residentDetails.setResidentPhoto(residentDetailsObj
				.getString("residentPhoto"));
		residentDetails.setState(residentDetailsObj.getString("state"));
		residentDetails.setStreet(residentDetailsObj.getString("street"));
		residentDetails.setSubdistrict(residentDetailsObj
				.getString("subdistrict"));
		residentDetails.setVtc(residentDetailsObj.getString("vtc"));

		//new code for saving data
		if (null != residentDetailsObj.getString("uidToken")) {
			residentDetails.setUidToken(residentDetailsObj.getString("uidToken")
					.trim());
		}

	}

	private static JSONObject populateAuthJsonForOTPGeneration(
			JSONObject authJson, String licenseKey, String UID,
			String memberID, String subAuaId) {
		String transactionId = null;
		if (StringUtils.isBlank(deptCode)) {
			transactionId = subAuaId
					+ ":"
					+ JobPortalUtil.getformattedDateFromFormatAndDate(
							EkycConstants.DATE_FORMAT_Aadhaar_EKYC_PROD,
							Calendar.getInstance().getTime());
		} else {
			transactionId = subAuaId
					+ ":"
					+ JobPortalUtil
							.getformattedDateFromFormatAndDate(
									EkycConstants.DATE_FORMAT_Aadhaar_EKYC_PREPROD,
									Calendar.getInstance().getTime())
					+ deptCode;
		}
		authJson.put("consent", "y");
		authJson.put("uid", UID);
		authJson.put("tid", "public");
		authJson.put("transactionId", transactionId);
		authJson.put("sa", subAuaId);
		authJson.put("domainId", memberID);
		authJson.put("lk", licenseKey);
		return authJson;
	}

	private static JSONObject populateAuthJsonForOTPValidation(
			JSONObject authJson, String licenseKey, String UID,
			String MemberID, String otp, String subAuaId, String username) {
		String transactionId = null;
		if (StringUtils.isBlank(deptCode)) {
			transactionId = subAuaId
					+ ":"
					+ JobPortalUtil.getformattedDateFromFormatAndDate(
							EkycConstants.DATE_FORMAT_Aadhaar_EKYC_PROD,
							Calendar.getInstance().getTime());
		} else {
			transactionId = subAuaId
					+ ":"
					+ JobPortalUtil
							.getformattedDateFromFormatAndDate(
									EkycConstants.DATE_FORMAT_Aadhaar_EKYC_PREPROD,
									Calendar.getInstance().getTime())
					+ deptCode;
		}

		authJson.put("consent", "y");

		// OTP
		Pv pvObj = new Pv();
		pvObj.setOtp(otp);

		Pid objPid = new Pid();
		objPid.setVer("1.0");
		// objPid.setDemo(objDemo); // For demo auth
		// objPid.setBios(biosObj); // Enable if using bio authentication
		objPid.setPv(pvObj); // For OTP
		objPid.setWadh(getWadh());

		/*EncPidResult objResult = generateEncPid(objPid);
		authJson.put("encHmac", objResult.getEncHmac());
		authJson.put("encPid", objResult.getEncPid());
		authJson.put("encTs", objResult.getEncTs());
		authJson.put("skey", objResult.getSkey());*/

		SubServiceProvider objSSP = new SubServiceProvider();
		EncPidResult objResult = objSSP.generateEncPid(objPid);

		PidData pidData = new PidData();
		Skey skey = new Skey();

		Data data = new Data();
		skey.setText(objResult.getSkey());
		// skey.setCi("20171105");
		skey.setCi(new Encrypter().getCertificateIdentifier());
		data.setText(objResult.getEncPid());
		data.setType("X");
		pidData.setHmac(objResult.getEncHmac());
		pidData.setSkey(skey);
		pidData.setData(data);

		AuthModel authObj = new AuthModel();
		RootPid rootPid = new RootPid();
		rootPid.setPidData(pidData);


		// authJson.put("otp", otp);
		authJson.put("usesBio", "false");
		authJson.put("uid", UID);
		authJson.put("tid", "");
		authJson.put("transactionId", transactionId);
		authJson.put("sa", subAuaId);
		authJson.put("domainId", MemberID);
		authJson.put("lk", licenseKey);
		JSONObject usesJson = new JSONObject();
		populateUsesJson(usesJson);
		authJson.put("uses", usesJson);

		JSONObject metaJson = new JSONObject();
		populateMetaJson(metaJson, username);
		authJson.put("meta", metaJson);

		Gson gson = new GsonBuilder().create();
		String json = gson.toJson(rootPid.getPidData());
		JSONObject pidDataJson = new JSONObject(json);

		authJson.put("pidData", pidDataJson);
		authJson.put("ra", "O");
		authJson.put("disclosureInfo", "I have no objection to the agency sharing information provided by me to the UIDAI and the agency for availing this agency's services by identifying me uniquely by matching, verifying & validating for seeding my Aadhaar and create de-duplicated golden record, which will help me in efficient service and benefits delivery.");

		return authJson;
	}

	private static JSONObject populateUsesJson(JSONObject usesJson) {
		usesJson.put("bio", "false");
		usesJson.put("pa", "false");
		usesJson.put("pfa", "false");
		usesJson.put("pi", "false");
		usesJson.put("pin", "false");
		usesJson.put("otp", "true");
		return usesJson;
	}

	private static JSONObject populateMetaJson(JSONObject metaJson, String username) {
		metaJson.put("fdc", "NC");
		//metaJson.put("udc", "UIDAI:SmapleClient");
		int userNameLength=username.length();
		String valueAppend="";
		switch (userNameLength)
		{
		    case 1:
		    	valueAppend=username+"00000";
		    case 2:
		    	valueAppend=username+"0000";
		    case 3:
		    	valueAppend=username+"000";
		    case 4:
		    	valueAppend=username+"00";
		    case 5:
		    	valueAppend=username+"0";
		    default:
		    	valueAppend=username.substring(0, 4);
		    break;
		}
//		metaJson.put("udc", "DDBCF"+":X:"+valueAppend+":mpmsm");

//		metaJson.put("udc", "DRBND"+":S:"+valueAppend+":801a0");

		//metaJson.put("udc", "MPTRF"+":X:"+valueAppend+":684p2");

	//	metaJson.put("udc", "TRFCR"+":X:"+valueAppend+":mptrf");
	//	metaJson.put("udc", "TRFCR"+":X:"+valueAppend+":abrak");

		metaJson.put("udc", "DRBND"+":S:"+valueAppend+":801a0");

		metaJson.put("pfa", "false");
		metaJson.put("idc", "NA");
		metaJson.put("lot", "P");
		metaJson.put("lov", "560103");
		metaJson.put("pip", "127.0.0.1");
		return metaJson;
	}

	/**
	 * Bypassing SSL certificate check
	 *
	 * @throws Exception
	 */
	  public static void doTrustToCertificates() throws Exception {

	        TrustManagerFactory tmf = TrustManagerFactory.getInstance(
	                TrustManagerFactory.getDefaultAlgorithm()
	        );
	        tmf.init((KeyStore) null); // null => default system trust store
	        SSLContext sc = SSLContext.getInstance("TLS");
	        sc.init(null, tmf.getTrustManagers(), new SecureRandom());
	        SSLSocketFactory base = sc.getSocketFactory();
	        SSLSocketFactory restricted = new TlsOnlySocketFactory(base);

	        HttpsURLConnection.setDefaultSSLSocketFactory(restricted);
	        HttpsURLConnection.setDefaultHostnameVerifier(HttpsURLConnection.getDefaultHostnameVerifier());
	    }

	    /**
	     * Wrap SSLSocketFactory to force only TLSv1.2/1.3 on created sockets.
	     */
	    static class TlsOnlySocketFactory extends SSLSocketFactory {
	        private final SSLSocketFactory delegate;
	        private static final String[] ALLOWED_PROTOCOLS = new String[] { "TLSv1.3", "TLSv1.2" };

	        TlsOnlySocketFactory(SSLSocketFactory delegate) {
	            this.delegate = delegate;
	        }

	        private Socket enableTls(Socket s) {
	            if (s instanceof SSLSocket) {
	                ((SSLSocket) s).setEnabledProtocols(ALLOWED_PROTOCOLS);
	            }
	            return s;
	        }

	        @Override public String[] getDefaultCipherSuites() { return delegate.getDefaultCipherSuites(); }
	        @Override public String[] getSupportedCipherSuites() { return delegate.getSupportedCipherSuites(); }

	        @Override public Socket createSocket(Socket s, String host, int port, boolean autoClose) throws java.io.IOException {
	            return enableTls(delegate.createSocket(s, host, port, autoClose));
	        }
	        @Override public Socket createSocket(String host, int port) throws java.io.IOException {
	            return enableTls(delegate.createSocket(host, port));
	        }
	        @Override public Socket createSocket(String host, int port, java.net.InetAddress localHost, int localPort) throws java.io.IOException {
	            return enableTls(delegate.createSocket(host, port, localHost, localPort));
	        }
	        @Override public Socket createSocket(java.net.InetAddress host, int port) throws java.io.IOException {
	            return enableTls(delegate.createSocket(host, port));
	        }
	        @Override public Socket createSocket(java.net.InetAddress address, int port, java.net.InetAddress localAddress, int localPort) throws java.io.IOException {
	            return enableTls(delegate.createSocket(address, port, localAddress, localPort));
	        }
	    }

	public static EncPidResult generateEncPid(
			Pid pid) {
		EncPidResult encPidResult = new EncPidResult();
		try {
			AuthUtil.createEncPid(pid, encPidResult);
		} catch (Exception e) {
			logger
					.error("Error while generating Pid block in authentication of eKYC service.",
							e);
		}
		return encPidResult;
	}

	@SuppressWarnings("finally")
	public static String getWadh() {
		String wadhString = "2.5OYNNN";
		byte[] wadhBytes = null;
		String wadh = null;
		try {
			wadhBytes = wadhString.getBytes("UTF-8");
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			wadh = null;// Base64.encode(generateHash(wadhBytes));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			return wadh;
		}
	}

	public static byte[] generateHash(byte[] message) throws Exception {
		byte[] hash = null;
		try {
			if (Security.getProvider("BC") == null) {
				Security.addProvider(new org.bouncycastle.jce.provider.BouncyCastleProvider());
			}

			MessageDigest digest = MessageDigest.getInstance("SHA-256", "BC");
			digest.reset();
			hash = digest.digest(message);
		} catch (GeneralSecurityException e) {
			throw new Exception("SHA-256 Hashing algorithm not available");
		}
		return hash;
	}

}
