package com.mapit.sup.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Random;

import com.mapit.sup.exception.SUPBusinessException;


public class SHAHashingUtil {

	public static StringBuffer encryptPassword(String password) throws SUPBusinessException {

		try {
			MessageDigest md = MessageDigest.getInstance("SHA-256");

			md.update(password.getBytes());

			byte byteData[] = md.digest();

			// convert the byte to hex format method 2
			StringBuffer hexString = new StringBuffer();
			for (int i = 0; i < byteData.length; i++) {
				String hex = Integer.toHexString(0xff & byteData[i]);
				if (hex.length() == 1)
					hexString.append('0');
				hexString.append(hex);
			}
			return hexString;
		} catch (NoSuchAlgorithmException e) {
			throw new SUPBusinessException("Exception Occured.", e);
		}
	}

	public static String generatePassword() {
		return generateSessionKey(8);
	}

	
	private static String generateSessionKey(int length) {
		//String alphabet = new String("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz"); // 9
	    String alphabet = new String("23456789ABCDEFGHJKMNPQRSTUVWXYZ"); // 9
		int n = alphabet.length(); // 10

		String result = new String();
		Random r = new Random(); // 11

		for (int i = 0; i < length; i++)
			// 12
			result = result + alphabet.charAt(r.nextInt(n)); // 13

		return result;
	}

}
