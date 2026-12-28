package com.mapit.sup.mapitEkyc.ekyc.util;

import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.MessageFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.Random;
import java.util.ResourceBundle;

import org.apache.commons.codec.binary.Base64;
import org.springframework.context.i18n.LocaleContextHolder;

import com.mapit.sup.mapitEkyc.constants.EkycConstants;
import com.mapit.sup.mapitEkyc.ekyc.exception.MapitEkycBusinessException;


//import com.mpmsme.exception.RESBusinessException;

//@Component
//@ConfigurationProperties
public class JobPortalUtil {
	

	public static String[] acceptedContentTypes = { "application/pdf",
			"image/jpg", "image/jpeg", "image/png", "image/gif" };

	public static String[] pdfOnly = { "application/pdf" };

	public static String getImageString(byte[] profileImage) {
		return "data:image/jpg;base64,"
				+ Base64.encodeBase64String(profileImage);
	}

	public static String generateCaptchaText(int captchaLength) {

		String saltChars = "ABCDEFGHIJKLMNPQRSTUVWXYZ123456789";
		StringBuffer captchaStrBuffer = new StringBuffer();
		java.util.Random rnd = new java.util.Random();

		// build a random captchaLength chars salt
		while (captchaStrBuffer.length() < captchaLength) {
			int index = (int) (rnd.nextFloat() * saltChars.length());
			captchaStrBuffer.append(saltChars.substring(index, index + 1));
		}

		//return captchaStrBuffer.toString();
		return "1";
	}

	public static String getMessage(String propertyFile, String key,
			Object[] params) {

		Locale locale = LocaleContextHolder.getLocale();

		ResourceBundle bundle = ResourceBundle.getBundle(propertyFile, locale);

		return MessageFormat.format(bundle.getString(key), params);
	}

//	public static User getUserDetail() {
//
//		SecurityContext securityContext = SecurityContextHolder.getContext();
//		User user = null;
//		if (null != securityContext) {
//			Authentication authentication = securityContext.getAuthentication();
//			if (null != authentication) {
//				if (authentication.getPrincipal() instanceof String) {
//					user = null;
//				} else {
//					user = (User) authentication.getPrincipal();
//				}
//			}
//		}
//		return user;
//	}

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

//	public static Date convertStringToDate(String inputDate) throws RESBusinessException{
//
//		SimpleDateFormat dateFormat = new SimpleDateFormat(JobPortalConstants.DATE_FORMAT);
//
//		try {
//			return dateFormat.parse(inputDate.trim());
//		} catch (ParseException e) {
//			throw new RESBusinessException(
//					"System is not able to process.");
//		}
//
//	}
//
//	public static String convertDateToString(Date inputDate) {
//		SimpleDateFormat dateFormat = new SimpleDateFormat(
//				JobPortalConstants.DATE_FORMAT);
//		if(inputDate!=null)
//			return dateFormat.format(inputDate);
//		else
//			return null;
//	}
	
	public static String convertDateToStringWithFormat(Date inputDate, String format) {
		SimpleDateFormat dateFormat = new SimpleDateFormat(
				format);
		if(inputDate!=null)
			return dateFormat.format(inputDate);
		else
			return null;
	}

	/*public static boolean isThisDateWithinExistingRange(String dateToValidate,
			String dateFromat) {

		SimpleDateFormat sdf = new SimpleDateFormat(dateFromat);
		sdf.setLenient(false);
		try {

			// if not valid, it will throw ParseException
			Date date = sdf.parse(dateToValidate);

			// current date after 3 months
			Calendar currentDateAfter3Months = Calendar.getInstance();
			currentDateAfter3Months.add(Calendar.MONTH, 3);

			// current date before 3 months
			Calendar currentDateBefore3Months = Calendar.getInstance();
			currentDateBefore3Months.add(Calendar.MONTH, -3);

	 *//*************** verbose ***********************//*
			System.out.println("\n\ncurrentDate : "
					+ Calendar.getInstance().getTime());
			System.out.println("currentDateAfter3Months : "
					+ currentDateAfter3Months.getTime());
			System.out.println("currentDateBefore3Months : "
					+ currentDateBefore3Months.getTime());
			System.out.println("dateToValidate : " + dateToValidate);
	  *//************************************************//*

			if (date.before(currentDateAfter3Months.getTime())
					&& date.after(currentDateBefore3Months.getTime())) {

				//ok everything is fine, date in range
				return true;

			} else {

				return false;

			}

		} catch (ParseException e) {

			e.printStackTrace();
			return false;
		}

	}*/

	public static boolean isThisDateBeforeTheGivenDate(String dateToValidateStr, String givenDateStr){

		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		sdf.setLenient(false);
		try {
			// if not valid, it will throw ParseException
			Date dateToValidate = sdf.parse(dateToValidateStr);
			Date givenDate = sdf.parse(givenDateStr);

			if(dateToValidate.compareTo(givenDate) < 1){
				return true;
			}else
				return false;

		} catch (ParseException e) {

			e.printStackTrace();
			return false;
		}
	}

	public static String minusOneMonth(String dateToMinus) {

		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		sdf.setLenient(false);
		try {

			// if not valid, it will throw ParseException
			Date date = sdf.parse(dateToMinus);

			Calendar cal = Calendar.getInstance();
			cal.setTime(date);

			cal.add(Calendar.MONTH, -1);

			int month = cal.get(Calendar.MONTH);
			int year = cal.get(Calendar.YEAR);

			month++;// calender's month indexing starts from 0
			if(String.valueOf(month).length()<2){
				return "0"+month+"/"+year;
			}
			return month+"/"+year;
		} catch (ParseException e) {
			e.printStackTrace();
			return "";
		}
	}

	public static String getFinancialYear(){

		int year = Calendar.getInstance().get(Calendar.YEAR);

		int month = Calendar.getInstance().get(Calendar.MONTH) + 1;
		if (month < 4) {
			return (year - 1)%100 + "-" + year%100;
		} else {
			return year%100 + "-" + (year + 1)%100;
		}
	}
	
	public static String getCurrentFinancialFullYear(){

		int year = Calendar.getInstance().get(Calendar.YEAR);

		int month = Calendar.getInstance().get(Calendar.MONTH) + 1;
		if (month < 4) {
			return (year - 1) + "-" + year;
		} else {
			return year + "-" + (year + 1);
		}
	}
	
	
//	public static String savebase64EncodedImage(String base,  String documentsPath, String requestId, String encodedImg, int count) 
//			throws RESBusinessException {
//		
//		byte[] decodedImg = Base64.decodeBase64(encodedImg.getBytes(StandardCharsets.UTF_8));
//		
//		Date date = new Date();  
//	    SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy_hh-mm-ss");  
//	    String strDate= formatter.format(date); 
//		
//		File serverFile = null;
//		String createdFileName = null;
//		File dir = new File(documentsPath);
//		if (!dir.exists()) {
//			dir.mkdirs();
//			 
//			createdFileName = base + count + "_"
//					+ strDate
//					+ "."
//					+ "jpg";
//			serverFile = new File(dir.getAbsolutePath() + File.separator
//					+ createdFileName);
//		} else {
//			 
//			createdFileName = base + count + "_"
//					+ strDate
//					+ "."
//					+ "jpg";
//			serverFile = new File(dir.getAbsolutePath() + File.separator
//					+ createdFileName);
//		}
//
//		BufferedOutputStream stream = null;
//		try {
//			stream = new BufferedOutputStream(new FileOutputStream(serverFile));
//			stream.write(decodedImg);
//		} catch (Exception e) {
//			throw new RESBusinessException( "System is unable to process.");
//		} finally {
//			try {
//				if (null != stream) {
//					stream.close();
//				}
//			} catch (IOException e) {
//				throw new RESBusinessException("System is unable to process.");
//			}
//		}
//		
//		return createdFileName;
//	}
	
	public static Timestamp getTimestampFromDate(String inputDate)
			throws MapitEkycBusinessException {

		SimpleDateFormat dateFormat = new SimpleDateFormat(
				EkycConstants.DATE_FORMAT);

		try {
			if (inputDate != null) {
				Date date = dateFormat.parse(inputDate.trim());
				return new Timestamp(date.getTime());
			} else {
				return null;
			}
		} catch (ParseException e) {
			throw new MapitEkycBusinessException(
					"System is not able to process.");
		}

	}
	
	public static Timestamp getTimestampFromDateAndFormat(String inputDate, String format)
			throws MapitEkycBusinessException {

		SimpleDateFormat dateFormat = new SimpleDateFormat(
				format);

		try {
			if (inputDate != null) {
				Date date = dateFormat.parse(inputDate.trim());
				return new Timestamp(date.getTime());
			} else {
				return null;
			}
		} catch (ParseException e) {
			throw new MapitEkycBusinessException(
					"System is not able to process.");
		}

	}
	
	public static Date convertStringToDateForBetween(String inputDate) throws MapitEkycBusinessException{

		SimpleDateFormat dateFormat = new SimpleDateFormat(EkycConstants.DATE_FORMAT_FOR_BETWEEN);

		try {
			return dateFormat.parse(inputDate.trim());
		} catch (ParseException e) {
			throw new MapitEkycBusinessException(
					"System is not able to process.");
		}

	}
	
	public static String getformattedDateFromFormatAndDate(final String format,
			final Date date) {
		DateFormat dateFormat = new SimpleDateFormat(format);
		return dateFormat.format(date);
	}

	public static Date convertStringToDateddMMMyyyy(String inputDate) throws MapitEkycBusinessException{

		SimpleDateFormat dateFormat = new SimpleDateFormat(EkycConstants.DATE_FORMAT_dd_MMM_yyyy);

		try {
			return dateFormat.parse(inputDate.trim());
		} catch (ParseException e) {
			throw new MapitEkycBusinessException(
					"System is not able to process.");
		}

	}
	
}
