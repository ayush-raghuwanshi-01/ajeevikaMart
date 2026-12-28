package com.mapit.sup.service.impl;

import java.io.UnsupportedEncodingException;
import java.util.Properties;

import jakarta.activation.DataHandler;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.AddressException;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.mapit.sup.bean.EmailBean;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.exception.SUPBusinessException;





@Service
public class EmailServiceImpl {

	@Value("${mail.smtp.host}")
	private String host;
	
	@Value("${mail.from}")	
	private String sender;
	
	@Value("${mail.smtp.port}")
	private String port;

	@Value("${mail.username}")
	private String userName;

	@Value("${mail.password:}")
	private String password;

	public String getHost() {
		return host;
	}

	public void setHost(String host) {
		this.host = host;
	}

	public String getSender() {
		return sender;
	}

	public void setSender(String sender) {
		this.sender = sender;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public EmailServiceImpl() {
		
	}

	/**
	 * This method sends email message to recipients and CC address specified in
	 * dto and also it sets message body, subject to the value specified in dto
	 *
	 * @param email
	 * @param subject
	 * @throws EmailException
	 */
	public void sendEmailmessage(final EmailBean email) throws SUPBusinessException {

		try {
			// Get the session object
			Properties props = System.getProperties();
			props.put(Constants.MAIL_SMTP_HOST, host);
			props.put(Constants.MAIL_SMTP_PORT, port);
			props.put("mail.transport.protocol", "smtp");

			props.put("mail.smtp.socketFactory.class",
					"javax.net.ssl.SSLSocketFactory");
			props.put("mail.smtp.auth", "true");

			Session session = Session.getInstance(props,
					new jakarta.mail.Authenticator() {
						protected PasswordAuthentication getPasswordAuthentication() {
							return new PasswordAuthentication(userName,
									password);
						}
					});
			final Message msg = new MimeMessage(session);
			InternetAddress[] toAddrs = null, ccAddrs = null;

			// if priority is passed then set it to message header
			if (email.getPriority() != null) {
				msg.addHeader("X-Priority", email.getPriority());
			}
			email.setSender(sender);
			toAddrs = InternetAddress.parse(email.getRecipients(), false);
			msg.setRecipients(Message.RecipientType.TO, toAddrs);
			msg.setFrom(new InternetAddress(userName, email.getSender()));
			msg.setSubject(email.getSubject());

			// setting CC if one set on dto
			if (email.getCC() != null) {
				ccAddrs = InternetAddress.parse(email.getCC(), false);
				msg.setRecipients(Message.RecipientType.CC, ccAddrs);
			}

			String mimeType = null;
			if (email.isHTML()) {
				mimeType = "text/html; charset=UTF-8";
			} else {
				mimeType = "text/plain; charset=UTF-8";
			}
			msg.setDataHandler(new DataHandler(email.getBody(), mimeType));

			//sendEmail(msg);

		} catch (AddressException ex) {
			throw new SUPBusinessException("AddressException Occured while parsing email ids.", ex);
		} catch (MessagingException ex) {
			throw new SUPBusinessException("MessagingException Occured while preparing email message object.", ex);
		} catch (UnsupportedEncodingException ex) {
			throw new SUPBusinessException("UnsupportedEncodingException Occured while preparing email message object.", ex);
		}
	}

	private void sendEmail(Message msg) throws SUPBusinessException {
		try {
			Transport.send(msg);
		} catch (MessagingException ex) {
			throw new SUPBusinessException("MessagingException Occured while sending email without retry.", ex);
		}
	}

}
