package com.mapit.sup.service.impl;


import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.MessageFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.mapit.sup.bean.SMSBean;
import com.mapit.sup.exception.SUPBusinessException;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import java.security.cert.X509Certificate;


@Service
public class SMSServiceImpl {

	public static final Logger logger = LoggerFactory.getLogger(SMSServiceImpl.class);

	@Value("${sms.send}")
	private String send;

	@Value("${sms.pwd}")
	private String pwd;

	@Value("${sms.uname}")
	private String uname;

	@Value("${sms.url}")
	private String url;

	@Value("${resend.sms.userName}")
    private String resendUserName;

    @Value("${resend.sms.password}")
    private String resendPassword;

    @Value("${resend.sms.senderId}")
    private String resendSenderId;

    @Value("${resend.sms.url}")
    private String resendUrl;
    
    @Value("${resend.sms.secureKey}")
    private String resendSecureKey;

	@Value("${sms.secureKey}")
	private String secureKey;


	public void setSend(String send) {
		this.send = send;
	}


	public void setPwd(String pwd) {
		this.pwd = pwd;
	}


	public void setUname(String uname) {
		this.uname = uname;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public void sendSingleUnicodeSMS(SMSBean smsBean) throws SUPBusinessException {

		long startTime = System.currentTimeMillis();
		try {
			// --------------------------------------------------
			// VALIDATION
			// --------------------------------------------------
			if (resendUrl == null || resendUrl.trim().isEmpty()) {
				System.out.println("[SMS DEBUG] ERROR: resendUrl is NULL/EMPTY");
				throw new SUPBusinessException("SMS resend URL is empty");
			}

			if (resendUserName == null || resendUserName.trim().isEmpty()) {
				System.out.println("[SMS DEBUG] ERROR: resendUserName is NULL/EMPTY");
				throw new SUPBusinessException("SMS resend username is empty");
			}

			if (resendPassword == null || resendPassword.trim().isEmpty()) {
				System.out.println("[SMS DEBUG] ERROR: resendPassword is NULL/EMPTY");
				throw new SUPBusinessException("SMS resend password is empty");
			}

			if (resendSenderId == null || resendSenderId.trim().isEmpty()) {
				System.out.println("[SMS DEBUG] ERROR: resendSenderId is NULL/EMPTY");
				throw new SUPBusinessException("SMS resend sender ID is empty");
			}

			if (smsBean.getMobileNumber() == null || smsBean.getMobileNumber().trim().isEmpty()) {

				System.out.println("[SMS DEBUG] ERROR: Mobile number is NULL/EMPTY");
				throw new SUPBusinessException("Mobile number is empty");
			}

			if (smsBean.getSmsText() == null || smsBean.getSmsText().trim().isEmpty()) {
				throw new SUPBusinessException("SMS text is empty");
			}

			// --------------------------------------------------
			// CREATE URL
			// --------------------------------------------------
			//trustAllCertificates();
			URL smscUrl = new URL(resendUrl);
			// --------------------------------------------------
			// OPEN CONNECTION
			// --------------------------------------------------
			HttpURLConnection connection = (HttpURLConnection) smscUrl.openConnection();

			connection.setDoInput(true);
			connection.setDoOutput(true);
			connection.setRequestMethod("POST");

			// Timeout - very important
			connection.setConnectTimeout(15000);
			connection.setReadTimeout(30000);

			HttpURLConnection.setFollowRedirects(true);
			// --------------------------------------------------
			// CREATE QUERY
			// --------------------------------------------------
			String serviceType = "unicodemsg";
			String encodedUsername = URLEncoder.encode(resendUserName, StandardCharsets.UTF_8.toString());
			String encodedPassword = URLEncoder.encode(resendPassword, StandardCharsets.UTF_8.toString());
			String encodedServiceType = URLEncoder.encode(serviceType, StandardCharsets.UTF_8.toString());
			String encodedContent = URLEncoder.encode(smsBean.getSmsText(), StandardCharsets.UTF_8.toString());
			String encodedMobile = URLEncoder.encode(smsBean.getMobileNumber(), StandardCharsets.UTF_8.toString());
			String encodedSenderId = URLEncoder.encode(resendSenderId, StandardCharsets.UTF_8.toString());
			String templateId = smsBean.getTemplateid();

			if (templateId == null || templateId.trim().isEmpty()) {
				System.out.println("[SMS DEBUG] ERROR: Template ID is NULL/EMPTY");
				throw new SUPBusinessException("SMS Template ID is missing");
			}

			String encodedTemplateId = URLEncoder.encode(templateId, StandardCharsets.UTF_8.toString());
			String key = hashGenerator(resendUserName, resendSenderId, smsBean.getSmsText(), resendSecureKey);
			String encodedKey = URLEncoder.encode(key, StandardCharsets.UTF_8.toString());
			String query = MessageFormat.format(
					"username={0}&password={1}&smsservicetype={2}&content={3}&mobileno={4}&senderid={5}&templateid={6}&key={7}",
					encodedUsername, encodedPassword, encodedServiceType, encodedContent, encodedMobile,
					encodedSenderId, encodedTemplateId, encodedKey);

			// --------------------------------------------------
			// LOG QUERY WITHOUT PASSWORD
			// --------------------------------------------------

			String debugQuery = MessageFormat.format(
					"username={0}&password=******&smsservicetype={1}&content={2}&mobileno={3}&senderid={4}&templateid={5}&key={6}",
					encodedUsername, encodedServiceType, encodedContent, encodedMobile, encodedSenderId,
					encodedTemplateId, encodedKey);

			// --------------------------------------------------
			// REQUEST HEADERS
			// --------------------------------------------------
			connection.setRequestProperty("Content-length", String.valueOf(query.length()));
			connection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
			connection.setRequestProperty("User-Agent", "Mozilla/4.0 (compatible; MSIE 5.0; Windows 98; DigExt)");

			// --------------------------------------------------
			// SEND REQUEST
			// --------------------------------------------------
			DataOutputStream output = new DataOutputStream(connection.getOutputStream());
			output.writeBytes(query);
			output.flush();
			output.close();

			// --------------------------------------------------
			// GET HTTP RESPONSE CODE
			// --------------------------------------------------

			int responseCode = connection.getResponseCode();
			// --------------------------------------------------
			// READ RESPONSE
			// --------------------------------------------------

			InputStream inputStream;

			if (responseCode >= 200 && responseCode < 400) {
				inputStream = connection.getInputStream();

			} else {

				inputStream = connection.getErrorStream();
			}

			StringBuilder responseBuilder = new StringBuilder();

			if (inputStream != null) {

				BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
				String line;
				while ((line = reader.readLine()) != null) {
					responseBuilder.append(line);
				}
				reader.close();
			}

			String response = responseBuilder.toString();
			// --------------------------------------------------
			//  FINAL STATUS
			// --------------------------------------------------
			long timeTaken = System.currentTimeMillis() - startTime;

			if (responseCode >= 200 && responseCode < 300) {

				System.out.println("[SMS DEBUG] HTTP request SUCCESS");

			} else {

				throw new SUPBusinessException(
						"SMS Gateway HTTP error. Code=" + responseCode + ", Response=" + response);
			}

		} catch (Exception e) {
			long timeTaken = System.currentTimeMillis() - startTime;
			throw new SUPBusinessException("Error while sending SMS: " + e.getMessage(), e);
		}
	}


	private static String MD5(String text) throws NoSuchAlgorithmException, UnsupportedEncodingException
	{
		MessageDigest md;
		md = MessageDigest.getInstance("SHA-1");
		byte[] md5 = new byte[64];
		md.update(text.getBytes("iso-8859-1"), 0, text.length());
		md5 = md.digest();
		return convertedToHex(md5);
	}

	private static String convertedToHex(byte[] data)
	{
		StringBuffer buf = new StringBuffer();

		for (int i = 0; i < data.length; i++)
		{
			int halfOfByte = (data[i] >>> 4) & 0x0F;
			int twoHalfBytes = 0;

			do
			{
				if ((0 <= halfOfByte) && (halfOfByte <= 9))
				{
					buf.append( (char) ('0' + halfOfByte) );
				}

				else
				{
					buf.append( (char) ('a' + (halfOfByte - 10)) );
				}

				halfOfByte = data[i] & 0x0F;

			} while(twoHalfBytes++ < 1);
		}
		return buf.toString();
	}

	/**
	 * Send Single Unicode OTP text SMS
	 * @param username : Department Login User Name
	 * @param password : Department Login Password
	 * @param message  : Unicode Message e.g. 'à¤µà¤¿à¤•à¤¾à¤¸ à¤†à¤£à¤¿ à¤ªà¥à¤°à¤—à¤¤ à¤¸à¤‚à¤—à¤£à¤¨ à¤•à¥‡à¤‚à¤¦à¥à¤° à¤®à¤§à¥à¤¯à¥‡ à¤¸à¥à¤µà¤¾à¤—à¤¤ à¤†à¤¹à¥‡'
	 * @param senderId	: Department allocated SenderID
	 * @param mobileNumber : Bulk Mobile Number with comma separated e.g. '99XXXXXXX,99XXXXXXXX'
	 * @param secureKey :  Department key generated by login to services portal
	 * @return {@link String} response from Mobile Seva Gateway e.g. '402,MsgID = 150620161466003974245msdgsms'
	 * @see <a href="https://mgov.gov.in/msdp_sms_push.jsp">Return types code details</a>
	 *
	 */

	protected String hashGenerator(String userName, String senderId, String content, String secureKey) {
		// TODO Auto-generated method stub
		StringBuffer finalString=new StringBuffer();
		finalString.append(userName.trim()).append(senderId.trim()).append(content.trim()).append(secureKey.trim());
		String hashGen=finalString.toString();
		StringBuffer sb = null;
		MessageDigest md;
		try {
			md = MessageDigest.getInstance("SHA-512");
			md.update(hashGen.getBytes());
			byte byteData[] = md.digest();
			//convert the byte to hex format method 1
			sb = new StringBuffer();
			for (int i = 0; i < byteData.length; i++) {
				sb.append(Integer.toString((byteData[i] & 0xff) + 0x100, 16).substring(1));
			}

		} catch (NoSuchAlgorithmException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return sb.toString();
	}
	// for local sms testing bypass certificate issue
//	private void trustAllCertificates() {
//	    try {
//	        TrustManager[] trustAllCerts = new TrustManager[] {
//	            new X509TrustManager() {
//	                public X509Certificate[] getAcceptedIssuers() {
//	                    return null;
//	                }
//	                public void checkClientTrusted(X509Certificate[] certs, String authType) {
//	                }
//	                public void checkServerTrusted(X509Certificate[] certs, String authType) {
//	                }
//	            }
//	        };
//
//	        SSLContext sc = SSLContext.getInstance("TLS");
//	        sc.init(null, trustAllCerts, new java.security.SecureRandom());
//	        HttpsURLConnection.setDefaultSSLSocketFactory(sc.getSocketFactory());
//	        
//	        // HostnameVerifier ko bhi bypass karne ke liye (agar domain name mismatch ho)
//	        HttpsURLConnection.setDefaultHostnameVerifier((hostname, session) -> true);
//	        
//	    } catch (Exception e) {
//	        logger.error("[SMS DEBUG] Failed to initialize trust all certificates", e);
//	    }
//	}
}
