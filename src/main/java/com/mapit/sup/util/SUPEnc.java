package com.mapit.sup.util;

public class SUPEnc {
	
	public static String encodeDiscussionId(int Id) {

	    String tempEn = Id + "";
	    String encryptNum ="";
	    for(int i=0;i<tempEn.length();i++) {
	        int a = (int)tempEn.charAt(i);
	        a+=148113;
	        encryptNum +=(char)a;
	    }
	    return encryptNum;
	}
	
	public static String encodeDiscussionId(long Id) {

	    String tempEn = Id + "";
	    String encryptNum ="";
	    for(int i=0;i<tempEn.length();i++) {
	        int a = (int)tempEn.charAt(i);
	        a+=148113;
	        encryptNum +=(char)a;
	    }
	    return encryptNum;
	}

	public static Integer decodeDiscussionId(String encryptText) {

	    String decodeText = "";
	    for(int i=0;i<encryptText.length();i++) {
	        int a= (int)encryptText.charAt(i);
	        a -= 148113;
	        decodeText +=(char)a;
	    }
	    int decodeId = Integer.parseInt(decodeText);
	    return decodeId;
	}
	
//	public static void main(String args[])
//	{
//		
//		System.out.println(decodeDiscussionId("䋂䋆"));
//	
//		
//		System.out.println(encodeDiscussionId(1));
//	}

}
