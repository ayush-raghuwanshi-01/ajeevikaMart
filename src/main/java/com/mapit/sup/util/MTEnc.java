package com.mapit.sup.util;
import java.util.Base64;
public class MTEnc {
    
    public static String encodeDiscussionId(String Id) {

//      String tempEn = Id + "";
//      String encryptNum ="";
//      for(int i=0;i<tempEn.length();i++) {
//          int a = (int)tempEn.charAt(i);
//          a+=148113;
//          encryptNum +=(char)a;
//      }
//      return encryptNum;
        Base64.Encoder encoder = Base64.getUrlEncoder();
        String eStr = encoder.encodeToString(Id.getBytes());  
        return eStr;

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
    
    public static String decodeStrDiscussId(String encryptText) {

//      String decodeText = "";
//      for(int i=0;i<encryptText.length();i++) {
//          int a= (int)encryptText.charAt(i);
//          a -= 148113;
//          decodeText +=(char)a;
//      }
//      return decodeText;
        Base64.Decoder decoder = Base64.getUrlDecoder();  
         String dStr = new String(decoder.decode(encryptText));  
        return dStr;
    }
   

//   
//    public static void main(String args[])
//    {
//        
//        System.out.println(decodeDiscussionId("䋂䋆"));
//    
//        
//        System.out.println(encodeDiscussionId("20-21-19"));
//    }

}
