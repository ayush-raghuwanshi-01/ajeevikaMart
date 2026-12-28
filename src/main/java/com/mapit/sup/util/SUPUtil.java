package com.mapit.sup.util;

import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.MessageFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Base64;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.ResourceBundle;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.xml.XMLConstants;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.apache.commons.io.FilenameUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.multipart.MultipartFile;
import org.w3c.dom.Document;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.mapit.sup.bean.DemographyBean;
import com.mapit.sup.bean.LocationBean;
import com.mapit.sup.bean.ProfileBean;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.custom.CommonData;
import com.mapit.sup.exception.SUPBusinessException;

import jakarta.servlet.http.HttpServletRequest;



public class SUPUtil {
	
	public static final Logger logger = LoggerFactory.getLogger(SUPUtil.class);
	
	public static String[] acceptedContentTypes = { "application/pdf",
			"image/jpg", "image/jpeg", "image/png", "image/gif" };

	public static String[] pdfOnly = { "application/pdf" };

	public static String getImageString(byte[] profileImage) {
		return "data:image/jpg;base64,"
				+ Base64.getEncoder().encodeToString(profileImage);
	}
	

	public static String imageBaseUrl;


	public static String generateCaptchaText(int captchaLength) {

		String saltChars = "ABCDEFGHIJKLMNPQRSTUVWXYZ123456789";
		StringBuffer captchaStrBuffer = new StringBuffer();
		java.util.Random rnd = new java.util.Random();

		// build a random captchaLength chars salt
		while (captchaStrBuffer.length() < captchaLength) {
			int index = (int) (rnd.nextFloat() * saltChars.length());
			captchaStrBuffer.append(saltChars.substring(index, index + 1));
		}

		return captchaStrBuffer.toString();

		//return "1";
	}

	public static String getMessage(String propertyFile, String key,
			Object[] params) {

		Locale locale = LocaleContextHolder.getLocale();

		ResourceBundle bundle = ResourceBundle.getBundle(propertyFile, locale);

		return MessageFormat.format(bundle.getString(key), params);
	}
	
	public static BigDecimal calculateTotalOrderAmount(BigDecimal unitPrice,Long orderQty) {
		return unitPrice.multiply(new BigDecimal(orderQty));
	}

	public static User getUserDetail() {

		SecurityContext securityContext = SecurityContextHolder.getContext();
		User user = null;
		if (null != securityContext) {
			Authentication authentication = securityContext.getAuthentication();
			if (null != authentication) {
				if (authentication.getPrincipal() instanceof String) {
					user = null;
				} else {
					user = (User) authentication.getPrincipal();
				}
			}
		}
		return user;
	}

	public static String generatePassword() {
		return generateSessionKey(8);
	}

	private static String generateSessionKey(int length) {
//		String alphabet = new String("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz"); // 9
		String alphabet = new String("123456789ABCDEFGHIJKMNPQRSTUVWXYZabcdefghijkmnpqrstuvwxyz");
		int n = alphabet.length(); // 10

		String result = new String();
		Random r = new Random(); // 11

		for (int i = 0; i < length; i++)
			// 12
			result = result + alphabet.charAt(r.nextInt(n)); // 13

		return result;
	}
	
	/*
	 * public static String convertMysqlDateStringTOString(String dateString) {
	 * String result; try {
	 * 
	 * 
	 * // convert string to date yyyy-MM-dd HH:mm:ss
	 * 
	 * SimpleDateFormat f = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); Date date =
	 * f.parse(dateString);
	 * 
	 * // change the date format SimpleDateFormat df = new
	 * SimpleDateFormat(Constants.DATE_FORMAT); result = df.format(date);
	 * 
	 * } catch(ParseException e) { throw new RuntimeException(e); } return result; }
	 */
	
	public static String convertMysqlDateStringTOString(String dateString) {
	    String result;
	    List<String> patterns = Arrays.asList(
	        "yyyy-MM-dd'T'HH:mm:ss",
	        "yyyy-MM-dd HH:mm:ss"
	    );

	    for (String pattern : patterns) {
	        try {
	            SimpleDateFormat f = new SimpleDateFormat(pattern);
	            Date date = f.parse(dateString);
	            SimpleDateFormat df = new SimpleDateFormat(Constants.DATE_FORMAT);
	            return df.format(date);
	        } catch (ParseException ignored) {}
	    }

	    throw new RuntimeException("Unparseable date: " + dateString);
	}


	public static Date convertStringToDate(String inputDate, String format){

		SimpleDateFormat dateFormat = new SimpleDateFormat(format);

		try {
			return dateFormat.parse(inputDate.trim());
		} catch (ParseException e) {
			logger.info("failed to convert String to date, Input Date - {}", inputDate);
			logger.error("An exception occurred.", e);
		}
		return null;
	}
	
	public static Date convertStringToDate(String inputDate){

		SimpleDateFormat dateFormat = new SimpleDateFormat(Constants.DATE_FORMAT);

		try {
			return dateFormat.parse(inputDate.trim());
		} catch (ParseException e) {
			logger.info("failed to convert String to date, Input Date - {}", inputDate);
			logger.error("An exception occurred.", e);
		}
		return null;
	}
	
	
	public static String isPermissionToIssuePaymentOrder(ProfileBean userProfileBean,ProfileBean creatorProfileBean ){

		DemographyBean parentDemography = CommonData.getInstance().demography.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());

		DemographyBean creatorParentDemography = CommonData.getInstance().demography.get(creatorProfileBean.getOffice().getDemography().getDemoGraphyId());
		String response =null ;

		if(   parentDemography!=null 
				&& 
				(
						( 
								(!userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) &&		 
								((parentDemography.getDemographyTypeBean().getDemograpgyTypeId().longValue() !=Constants.DEMOGRAPHY_TYPEID_DISTRICT ) ||
										(parentDemography.getDemographyTypeBean().getDemograpgyTypeId().longValue() !=Constants.DEMOGRAPHY_TYPEID_STATE) )
								)
						)
				)
		{
			response = "You do not have enough permission to issue payment order.";
		}else  if(!userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SED)) {
			response = "You do not have enough permission to issue payment order.";
		}else if(!userProfileBean.getUserDepartment().getApproveCertificate().equalsIgnoreCase("Y") ) {
			response = "Your digital certificate approval is pending with department.";
		} else if(userProfileBean.getUserDepartment().getSignStatus().longValue()!=Constants.SIGN_FILE_STATUS_RESPONSE_OK ) {
			response = "Your digital certificate approval is pending with bank.";
		} 

		if(null == response) {
			if(parentDemography.getDemographyTypeBean().getDemograpgyTypeId().longValue() ==Constants.DEMOGRAPHY_TYPEID_STATE && 
					creatorParentDemography.getDemographyTypeBean().getDemograpgyTypeId().longValue() ==Constants.DEMOGRAPHY_TYPEID_STATE) {
				return null;
			} else if (creatorParentDemography.getDemographyTypeBean().getDemograpgyTypeId().longValue() ==Constants.DEMOGRAPHY_TYPEID_DISTRICT && 
					parentDemography.getDemographyTypeBean().getDemograpgyTypeId().longValue() ==Constants.DEMOGRAPHY_TYPEID_DISTRICT ) {
				return null;
			}
			
			 else if (creatorParentDemography.getDemographyTypeBean().getDemograpgyTypeId().longValue() ==Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK && 
						parentDemography.getDemographyTypeBean().getDemograpgyTypeId().longValue() ==Constants.DEMOGRAPHY_TYPEID_DISTRICT ) {
					return null;
				}
			
			else {
				response = "You do not have enough permission to issue payment order.";	
			}
		}


		return response;
	}
	
	
   public static String isPermissionToCreateAndApproveWorkOrder(ProfileBean userProfileBean){
		
		DemographyBean parentDemography = CommonData.getInstance().demography.get(userProfileBean.getOffice().getDemography().getDemoGraphyId());

		 String response =null ;
		 if(   parentDemography!=null 
				 && 
				 (
				 ( 
					 (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SULM)) &&		 
					 (parentDemography.getDemographyTypeBean().getDemograpgyTypeId().longValue()==Constants.DEMOGRAPHY_TYPEID_DISTRICT) &&
					 (null!=userProfileBean.getUserDepartment().getIsCreateOrderPermission() && userProfileBean.getUserDepartment().getIsCreateOrderPermission().equalsIgnoreCase("Y"))
				 )
				)
			){
			 		return null; 
		  }else if( parentDemography!=null 
				 && 
				 (
				 
					 (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_SRLM)) &&		 
					 (parentDemography.getDemographyTypeBean().getDemograpgyTypeId().longValue() ==Constants.DEMOGRAPHY_TYPEID_BLOCK)
				 )
			   ) {
			   		return null;
			}else if( parentDemography!=null 
					 && 
					 (
						 (userProfileBean.getOffice().getSubDepartment().getSubDepartmentCode().equalsIgnoreCase(Constants.DEPARTMENT_CODE_WCD)) &&		 
						 (parentDemography.getDemographyTypeBean().getDemograpgyTypeId().longValue() ==Constants.DEMOGRAPHY_TYPEID_DISTRICT)
					 )
				) { 
					return null;
		       }else {
			       response = "You do not have enough permission to create and approve work order.";
	          }
		return response;
	}
   
   
   public static String convertDateToString(Date inputDate, String format) {
		SimpleDateFormat dateFormat = new SimpleDateFormat(format);
		try {
			if(inputDate!=null)
				return dateFormat.format(inputDate);
		} catch (Exception e) {
			logger.info("failed to convert date to String, Input Date - {}", inputDate);
			logger.error("An exception occurred.", e);
		}	
		return null;
	}
  

	public static String convertDateToString(Date inputDate) {
		SimpleDateFormat dateFormat = new SimpleDateFormat(
				Constants.DATE_FORMAT);
		
		try {
			if(inputDate!=null)
				return dateFormat.format(inputDate);
		} catch (Exception e) {
			logger.info("failed to convert date to String, Input Date - {}", inputDate);
			logger.error("An exception occurred.", e);
		}	
		return null;
	}
	
	public static Date convertDateToStringWithFormat(String inputDate, String format) {
		SimpleDateFormat dateFormat = new SimpleDateFormat(
				format);
		try {
			if(inputDate!=null)
				//return dateFormat.format(inputDate);
			return dateFormat.parse(inputDate.trim());
		} catch (Exception e) {
			logger.info("failed to convert date to String, Input Date - {}, format - {}", inputDate, format);
			logger.error("An exception occurred.", e);
		}	
		return null;
	}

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
			logger.info("isThisDateBeforeTheGivenDate(), Input Dates - {}, {}", dateToValidateStr, givenDateStr);
			logger.error("An exception occurred.", e);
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
			logger.info("minusOneMonth(), Input Date - {}", dateToMinus);
			logger.error("An exception occurred.", e);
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

	public static String decryptParam(String param) {

	    System.out.println("decryptParam() got = " + param);

	    if (param == null || param.trim().isEmpty()) {
	        return null;
	    }
	    try {
	        String decoded = new String(java.util.Base64.getDecoder().decode(param));
	        System.out.println("Base64 decoded = " + decoded);

	        String[] parts = decoded.split("::");
	        if (parts.length == 3) {
	            String iv   = parts[0];
	            String salt = parts[1];
	            String ct   = parts[2];

	            AesUtil aesUtil = new AesUtil(128, 1000);
	            String plain = aesUtil.decrypt(salt, iv, "1234567891234567", ct);

	            if (plain != null) {
	                return plain;
	            }
	        }

	        System.out.println("decryptParam: format/decrypt failed, returning original param");
	        return param;

	    } catch (IllegalArgumentException ex) {
	        System.out.println("decryptParam: not base64, treat as plain. " + ex.getMessage());
	        return param;
	    } catch (Exception ex) {
	        System.out.println("decryptParam: exception, treat as plain. " + ex.getMessage());
	        return param;
	    }
	}

	
	public static String saveFile(String documentsPath, String id,
			MultipartFile file) throws SUPBusinessException {
		File serverFile = null;
		String createdFileName = null;

		File dir = new File(documentsPath + File.separator + id);
		if (!dir.exists()) {
			dir.mkdirs();
			// Create the file on server
			createdFileName = file.getOriginalFilename();
			serverFile = new File(dir.getAbsolutePath() + File.separator
					+ createdFileName);
		} else {
			// Create the file on server
			serverFile = new File(dir.getAbsolutePath() + File.separator
					+ file.getOriginalFilename());

			createdFileName = file.getOriginalFilename();
			if (serverFile.exists()) {
				// Create the file on server
				createdFileName = FilenameUtils.removeExtension(file
						.getOriginalFilename())
						+ "_"
						+ System.currentTimeMillis()
						+ "."
						+ file.getOriginalFilename().split("\\.")[1];
				serverFile = new File(dir.getAbsolutePath() + File.separator
						+ createdFileName);
			}
		}

		BufferedOutputStream stream = null;
		try {
			stream = new BufferedOutputStream(new FileOutputStream(serverFile));
			stream.write(file.getBytes());
		} catch (Exception e) {
			throw new SUPBusinessException(
					"System is unable to process.");
		} finally {
			try {
				if (null != stream) {
					stream.close();
				}
			} catch (IOException e) {
				throw new SUPBusinessException(
						"System is unable to process.");
			}
		}
		return createdFileName;
	}
	
	//Vikas
	public static String saveFileUnq(String documentsPath, String createdFileName, MultipartFile file) throws SUPBusinessException {
		File serverFile = null;
		
		File dir = new File(documentsPath);
	
			// Create the file on server
			serverFile = new File(dir.getAbsolutePath() + File.separator + file.getOriginalFilename());

			if (!dir.exists()) {
			    dir.mkdirs(); 
			}
			
			
				// Create the file on server
				 FilenameUtils.removeExtension(file.getOriginalFilename());
				 createdFileName += "_"
						+ System.currentTimeMillis()
						+ "."
						+ file.getOriginalFilename().split("\\.")[1];
				serverFile = new File(dir.getAbsolutePath() + File.separator+ createdFileName);
			
		

		BufferedOutputStream stream = null;
		try {
			System.out.println("serverFile: "+serverFile);
			stream = new BufferedOutputStream(new FileOutputStream(serverFile));
			stream.write(file.getBytes());
		} catch (Exception e) {
			e.printStackTrace();
			throw new SUPBusinessException("System is unable to process.");
		} finally {
			try {
				if (null != stream) {
					stream.close();
				}
			} catch (IOException e) {
				throw new SUPBusinessException(
						"System is unable to process.");
			}
		}
		return createdFileName;
	}
	public static String getFiscalYear() {
	    Calendar calendarDate= Calendar.getInstance();
	    int    FIRST_FISCAL_MONTH  = Calendar.MARCH;
	    
        int month = calendarDate.get(Calendar.MONTH);
        int year = calendarDate.get(Calendar.YEAR);
        return (month >= FIRST_FISCAL_MONTH) ? (year + "-" + (year+1)) : (year - 1) +"-"+year;
    }
	
	
	public static String getMonthYear()
	{
		return LocalDate.now().getMonth()+"-"+LocalDate.now().getYear();
	}

	
	
	public static LocationBean getSetCurrentLocation(DemographyBean parentDemography,LocationBean location) {
		
		
		
		 if ( parentDemography!=null && parentDemography.getDemographyTypeBean().getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE ) {
         	    location.setState(parentDemography);
		 }else  if (parentDemography!=null &&  parentDemography.getDemographyTypeBean().getDemograpgyTypeId() ==Constants.DEMOGRAPHY_TYPEID_DIVISION ) {	
			    location.setDivision(parentDemography);
		 }else  if (parentDemography!=null &&  parentDemography.getDemographyTypeBean().getDemograpgyTypeId() ==Constants.DEMOGRAPHY_TYPEID_DISTRICT ) {	
			   location.setDistrict(parentDemography);
		 }else  if (parentDemography!=null &&  parentDemography.getDemographyTypeBean().getDemograpgyTypeId() ==Constants.DEMOGRAPHY_TYPEID_ACPC ) {	
			 location.setAcpc(parentDemography);
		 }else  if (parentDemography!=null &&  parentDemography.getDemographyTypeBean().getDemograpgyTypeId() ==Constants.DEMOGRAPHY_TYPEID_ASSEMBLY ) {	
			 location.setAssembly(parentDemography);
		 }else  if ( parentDemography!=null &&  parentDemography.getDemographyTypeBean().getDemograpgyTypeId() ==Constants.DEMOGRAPHY_TYPEID_BLOCK ) {	
			 location.setBlock(parentDemography);
		 }else  if ( parentDemography!=null &&  parentDemography.getDemographyTypeBean().getDemograpgyTypeId() ==Constants.DEMOGRAPHY_TYPEID_LOCALBODY ) {	
			 location.setLocalBody(parentDemography);
		 }else  if (parentDemography!=null &&  parentDemography.getDemographyTypeBean().getDemograpgyTypeId() ==Constants.DEMOGRAPHY_TYPEID_WARD ) {	
			 location.setWard(parentDemography);
		 }else  if (parentDemography!=null &&  parentDemography.getDemographyTypeBean().getDemograpgyTypeId() ==Constants.DEMOGRAPHY_TYPEID_PANCHAYAT ) {	
			 location.setPanchayat(parentDemography);
		 }else  if ( parentDemography!=null && parentDemography.getDemographyTypeBean().getDemograpgyTypeId() ==Constants.DEMOGRAPHY_TYPEID_VILLAGE ) {	
			 location.setVillage(parentDemography);
		 }else  if ( parentDemography!=null && parentDemography.getDemographyTypeBean().getDemograpgyTypeId() ==Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK ) {	
			 location.setEducationBlock(parentDemography);
		 }
		return location;
	}
	
	public static String demoGraphyQuery(DemographyBean parentDemography) {
		
		 String compQuery = "";
		 if ( parentDemography!=null && parentDemography.getDemographyTypeBean().getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE ) {
			// compQuery 	+=  " AND A.state_demography_id = " +parentDemography.getDemoGraphyId();
		 }else  if (parentDemography!=null &&  parentDemography.getDemographyTypeBean().getDemograpgyTypeId() ==Constants.DEMOGRAPHY_TYPEID_DIVISION ) {	
			 compQuery 	+=  " AND A.division_demography_id = " +parentDemography.getDemoGraphyId();
		 }else  if (parentDemography!=null &&  parentDemography.getDemographyTypeBean().getDemograpgyTypeId() ==Constants.DEMOGRAPHY_TYPEID_DISTRICT ) {	
			 compQuery 	+=  " AND A.district_demography_id = " +parentDemography.getDemoGraphyId();
		 }else  if (parentDemography!=null &&  parentDemography.getDemographyTypeBean().getDemograpgyTypeId() ==Constants.DEMOGRAPHY_TYPEID_ACPC ) {	
			 compQuery 	+=  " AND A.acpc_demography_id = " +parentDemography.getDemoGraphyId();
		 }else  if (parentDemography!=null &&  parentDemography.getDemographyTypeBean().getDemograpgyTypeId() ==Constants.DEMOGRAPHY_TYPEID_ASSEMBLY ) {	
			 compQuery 	+=  " AND A.assembly_demography_id = " +parentDemography.getDemoGraphyId();
		 }else  if ( parentDemography!=null &&  parentDemography.getDemographyTypeBean().getDemograpgyTypeId() ==Constants.DEMOGRAPHY_TYPEID_BLOCK ) {	
			 compQuery 	+=  " AND A.block_demography_id = " +parentDemography.getDemoGraphyId();
		 }else  if ( parentDemography!=null &&  parentDemography.getDemographyTypeBean().getDemograpgyTypeId() ==Constants.DEMOGRAPHY_TYPEID_LOCALBODY ) {	
			 compQuery 	+=  " AND A.localbody_demography_id = " +parentDemography.getDemoGraphyId();
		 }else  if (parentDemography!=null &&  parentDemography.getDemographyTypeBean().getDemograpgyTypeId() ==Constants.DEMOGRAPHY_TYPEID_WARD ) {	
			 compQuery 	+=  " AND A.ward_demography_id = " +parentDemography.getDemoGraphyId();
		 }else  if (parentDemography!=null &&  parentDemography.getDemographyTypeBean().getDemograpgyTypeId() ==Constants.DEMOGRAPHY_TYPEID_PANCHAYAT ) {	
			 compQuery 	+=  " AND A.panchayat_demography_id = " +parentDemography.getDemoGraphyId();
		 }else  if ( parentDemography!=null && parentDemography.getDemographyTypeBean().getDemograpgyTypeId() ==Constants.DEMOGRAPHY_TYPEID_VILLAGE ) {	
			 compQuery 	+=  " AND A.village_demography_id = " +parentDemography.getDemoGraphyId();
		 }else  if ( parentDemography!=null && parentDemography.getDemographyTypeBean().getDemograpgyTypeId() ==Constants.DEMOGRAPHY_TYPEID_EDUCATIONAL_BLOCK ) {	
			 compQuery 	+=  " AND A.educationblock_demography_id = " +parentDemography.getDemoGraphyId();
		 }
		return compQuery;
	}
	public static String demoGraphyQueryProductList(DemographyBean parentDemography) {
		
		 String compQuery = "";
		 if ( parentDemography!=null && parentDemography.getDemographyTypeBean().getDemograpgyTypeId() == Constants.DEMOGRAPHY_TYPEID_STATE ) {
			 compQuery 	+=  " AND ( shg.state_demography_id = " +parentDemography.getDemoGraphyId() + 
					        " OR pg.state_demography_id = " +parentDemography.getDemoGraphyId() +
					        " OR fpo.state_demography_id = " +parentDemography.getDemoGraphyId() +")";
		 }else  if (parentDemography!=null &&  parentDemography.getDemographyTypeBean().getDemograpgyTypeId() ==Constants.DEMOGRAPHY_TYPEID_DIVISION ) {	
			 compQuery 	+=  " AND shg.division_demography_id = " +parentDemography.getDemoGraphyId();
		 }else  if (parentDemography!=null &&  parentDemography.getDemographyTypeBean().getDemograpgyTypeId() ==Constants.DEMOGRAPHY_TYPEID_DISTRICT ) {	
			 compQuery 	+=  " AND ( shg.district_demography_id = " +parentDemography.getDemoGraphyId() +
					        " OR pg.district_demography_id = " +parentDemography.getDemoGraphyId() +
					        " OR fpo.district_demography_id = " +parentDemography.getDemoGraphyId() +")";
		 }else  if ( parentDemography!=null &&  parentDemography.getDemographyTypeBean().getDemograpgyTypeId() ==Constants.DEMOGRAPHY_TYPEID_BLOCK ) {	
			 compQuery 	+=  " AND ( shg.block_demography_id = " +parentDemography.getDemoGraphyId()+
					 		" OR pg.block_demography_id = " +parentDemography.getDemoGraphyId()+
					 		" OR fpo.block_demography_id = " +parentDemography.getDemoGraphyId() +")";
		 }
		return compQuery;
	}
	
	public static LocationBean getParentDemographyBean(LocationBean location,DemographyBean demo) {
		if(demo != null && demo.getParentDemoGraphyTypeId()==0)return location;
		DemographyBean parentDemography = CommonData.getInstance().demography.get(demo.getParentDemoGraphyTypeId());
		location = getSetCurrentLocation(parentDemography,location);	
		return getParentDemographyBean(location,parentDemography);
	}
	
	public static LocationBean getLocationParentDemography(Long demoGraphyId) {
		LocationBean location = new LocationBean();
		if(demoGraphyId !=null && demoGraphyId>0) {
			location=SUPUtil.getSetCurrentLocation(CommonData.getInstance().demography.get(demoGraphyId),location);
			location=SUPUtil.getParentDemographyBean(location,CommonData.getInstance().demography.get(demoGraphyId));
		}
		return location ;
	}
	
	public static boolean isDemographyChild(Long demographyId , DemographyBean demo) {
		DemographyBean demoNext =CommonData.getInstance().demography.get(demo.getParentDemoGraphyTypeId());
		if(demoNext!= null) {
			if(demoNext.getDemoGraphyId().longValue()==demographyId) return true;
			if(demoNext.getDemoGraphyId()==demographyId) return true;
			if(demoNext.getParentDemoGraphyTypeId()==0) return false;
			return isDemographyChild(demographyId,demoNext);
		}else{
			return false;
		}
	}


	public static String getBetweenStrings(String text, String textFrom,String textTo) {
	    String result = "";
	    result = text.substring(text.indexOf(textFrom) + textFrom.length(),text.length());
	    result =   result.substring(0,result.indexOf(textTo));
	    return result;
	  }
	
	public static String getBase64String(byte[] profileImage) {
		return Base64.getEncoder().encodeToString(profileImage);
	}
	
	public static String getPDFString(byte[] profileImage) {
		return Base64.getEncoder().encodeToString(profileImage);
	}
	
	
	public static byte[] asByteArray(Document doc) throws TransformerException {

	    TransformerFactory transformerFactory = TransformerFactory.newInstance();

	    // ✅ 1) Enable secure processing
	    transformerFactory.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);

	    // ✅ 2) Block external entity / DTD access (prevents XXE)
	    try {
	        transformerFactory.setAttribute(XMLConstants.ACCESS_EXTERNAL_DTD, "");
	    } catch (IllegalArgumentException ignored) { }
	    try {
	        transformerFactory.setAttribute(XMLConstants.ACCESS_EXTERNAL_STYLESHEET, "");
	    } catch (IllegalArgumentException ignored) { }

	    Transformer transformer = transformerFactory.newTransformer();

	    ByteArrayOutputStream bout = new ByteArrayOutputStream();
	    transformer.transform(new DOMSource(doc), new StreamResult(bout));
	    return bout.toByteArray();
	}

	public static String getOrderId() {
		// TODO Auto-generated method stub
		return null;
	}
	public static String divider(int number_of_digits) {
	    String tens="1";

	  if(number_of_digits>8)
	    return "10000000";

	  while((number_of_digits-1)>0)
	  {
	    tens+="0";
	    number_of_digits--;
	  }
	  return tens;
	}
	public static double round(double value, int places) {
	    if (places < 0) throw new IllegalArgumentException();

	    long factor = (long) Math.pow(10, places);
	    value = value * factor;
	    long tmp = Math.round(value);
	    return (double) tmp / factor;
	}
	public static String convertCurrency(String no)
	{
		int iend = no.indexOf(".");
		if (iend != -1) 
		{
			no= no.substring(0 , iend); //this will give abc
		}
	    // Convert Price to Crores or Lakhs or Thousands
	    int length = no.length();
	    String currency = "";
	    String ext="";
	    Double number=Double.parseDouble(no.toString());
	    if(length == 4 || length == 5)
	    {
	        // Thousand
	        number = number / 1000;
	        number = round(number,2);
	        ext = "Thousand";
	        currency = number+" "+ext;
	    }
	    else if(length == 6 || length == 7)
	    {
	        // Lakhs
	        number = number / 100000;
	        number = round(number,2);
	        ext = "Lac";
	        currency = number+" "+ext;

	    }
	    else if(length == 8 || length == 9 || length == 10)
	    {
	        // Crores
	        number = number / 10000000;
	      number = round(number,2);
	        ext = "Cr";
	        currency = number+" "+ext;
	    }else {
	    	currency = no;
	    }

	    return currency;
	}

	
	
	
	
	
	
	public static double distance(double lat1, double lon1, double lat2, double lon2, String unit) {
		if ((lat1 == lat2) && (lon1 == lon2)) {
			return 0;
		}
		else {
			double theta = lon1 - lon2;
			double dist = Math.sin(Math.toRadians(lat1)) * Math.sin(Math.toRadians(lat2)) + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) * Math.cos(Math.toRadians(theta));
			dist = Math.acos(dist);
			dist = Math.toDegrees(dist);
			dist = dist * 60 * 1.1515;
			if (unit.equals("K")) {
				dist = dist * 1.609344;
			} else if (unit.equals("N")) {
				dist = dist * 0.8684;
			}
			return (dist);
		}
	}
	
	public static String getIPAddress(HttpServletRequest request) {

		String remoteAddr = request.getHeader(Constants.CLIENT_IP_ADDRESS_HEADER);
		if (remoteAddr == null || "".equals(remoteAddr)) {
			remoteAddr = request.getRemoteAddr();
			logger.info("Web Service Request IP Address Value is >>>>>::::::"+remoteAddr);
			System.out.println("Web Service Request IP Address Value is >>>>>::::::"+remoteAddr);		}

		return remoteAddr;
	}

/*	public static LocationBean getLocationByDemographyId(Long demographyid) {
		LocationBean lb=new LocationBean();
	DemographyBean demo=CommonData.getInstance().demography.get(demographyid);
	//lets suppose 391
	DemographyTypeBean demographyTypBean=CommonData.getInstance().demographyType.get(demo.getDemoGraphyTypeId());
	if(demographyTypBean.getDemograpgyTypeId()==7) {
		lb.setLocalBodyName(demo.getDemoGraphyNameEnglish());
		DemographyBean demo1=CommonData.getInstance().demography.get(demo.getParentDemoGraphyTypeId());
		DemographyTypeBean demographyTypBean1=CommonData.getInstance().demographyType.get(demo1.getDemoGraphyTypeId());
		if(demographyTypBean1.getDemograpgyTypeId()==3) {
			lb.setDistrictName(demo1.getDemoGraphyNameEnglish());
			DemographyBean demo2=CommonData.getInstance().demography.get(demo1.getParentDemoGraphyTypeId());
			DemographyTypeBean demographyTypBean2=CommonData.getInstance().demographyType.get(demo2.getDemoGraphyTypeId());
			if(demographyTypBean2.getDemograpgyTypeId()==2){
				lb.setDivisionName(demo2.getDemoGraphyNameEnglish());
				DemographyBean demo3=CommonData.getInstance().demography.get(demo2.getParentDemoGraphyTypeId());
				DemographyTypeBean demographyTypBean3=CommonData.getInstance().demographyType.get(demo3.getDemoGraphyTypeId());
				if(demographyTypBean3.getDemograpgyTypeId()==1) {
					lb.setStateName(demo3.getDemoGraphyNameEnglish());
				}
			}
		}
		
	}
	
	if(demographyTypBean.getDemograpgyTypeId()==10) {
		lb.setVillageName(demo.getDemoGraphyNameEnglish());
		DemographyBean demo1=CommonData.getInstance().demography.get(demo.getParentDemoGraphyTypeId());
		DemographyTypeBean demographyTypBean1=CommonData.getInstance().demographyType.get(demo1.getDemoGraphyTypeId());
		if(demographyTypBean1.getDemograpgyTypeId()==9) {
			lb.setPanchayatName(demo1.getDemoGraphyNameEnglish());
			DemographyBean demo2=CommonData.getInstance().demography.get(demo1.getParentDemoGraphyTypeId());
			DemographyTypeBean demographyTypBean2=CommonData.getInstance().demographyType.get(demo2.getDemoGraphyTypeId());
			if(demographyTypBean2.getDemograpgyTypeId()==6){
				lb.setBlockName(demo2.getDemoGraphyNameEnglish());
				DemographyBean demo3=CommonData.getInstance().demography.get(demo2.getParentDemoGraphyTypeId());
				DemographyTypeBean demographyTypBean3=CommonData.getInstance().demographyType.get(demo3.getDemoGraphyTypeId());
				if(demographyTypBean3.getDemograpgyTypeId()==3) {
					lb.setDistrictName(demo3.getDemoGraphyNameEnglish());
					DemographyBean demo4=CommonData.getInstance().demography.get(demo3.getParentDemoGraphyTypeId());
					DemographyTypeBean demographyTypBean4=CommonData.getInstance().demographyType.get(demo4.getDemoGraphyTypeId());
					if(demographyTypBean4.getDemograpgyTypeId()==2){
						lb.setDivisionName(demo4.getDemoGraphyNameEnglish());
						DemographyBean demo5=CommonData.getInstance().demography.get(demo4.getParentDemoGraphyTypeId());
						DemographyTypeBean demographyTypBean5=CommonData.getInstance().demographyType.get(demo5.getDemoGraphyTypeId());
						if(demographyTypBean5.getDemograpgyTypeId()==1) {
							lb.setStateName(demo5.getDemoGraphyNameEnglish());
						}
				}
			}
		}
		}
	}
		return lb;
	}*/
	
	
	
//	public static void main(String args[])
//	{
//		System.out.println(convertCurrency("45682221"));
//	}
	
	public static String getJsonString(Object obj) {
		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		return gson.toJson(obj);
	}
	
	 private static final Pattern ONLY_SHG_PREFIX = Pattern.compile("(?i)^SHG\\d+$");
	    private static final Pattern FIRST_NUMBER = Pattern.compile("(\\d+)");

	    // ✅ "SHG116407" -> "116407"
	    public static String extractShgGroupCodeFromUsername(String username) {
	        if (username == null) return null;

	        String u = username.trim();
	        if (u.isEmpty()) return u;

	        // case: SHG12345
	        if (ONLY_SHG_PREFIX.matcher(u).matches()) {
	            return u.substring(3); // remove "SHG"
	        }

	        // fallback: pick first numeric chunk from username (e.g., "SHG-116407")
	        Matcher m = FIRST_NUMBER.matcher(u);
	        if (m.find()) {
	            return m.group(1);
	        }

	        // fallback: return as-is
	        return u;
	    }
	    
	    public static String getShgGroupCodeFromLogin(String username) {
	        if (username == null) return null;
	        String u = username.trim();
	        if (u.isEmpty()) return null;

	        // "SHG116407" -> "116407"
	        if (u.length() > 3 && u.toUpperCase().startsWith("SHG")) {
	            u = u.substring(3);
	        }

	        // keep only digits
	        u = u.replaceAll("[^0-9]", "");
	        return u.isEmpty() ? null : u;
	    }
	
}

