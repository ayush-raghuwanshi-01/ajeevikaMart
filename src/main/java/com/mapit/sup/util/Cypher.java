package com.mapit.sup.util;

import org.apache.commons.lang3.StringUtils;
import org.jasypt.encryption.pbe.StandardPBEStringEncryptor;

public class Cypher {
    
    
    static String seed = "order";

    public static String encryptor(String value) {
        StandardPBEStringEncryptor encryptor = new StandardPBEStringEncryptor();
        encryptor.setPassword(seed);
        String encrypted= encryptor.encrypt(value);
        encrypted = StringUtils.replaceChars(encrypted, "/", "@");
        //System.out.print(encrypted +"\n"); 
        return  encrypted; 
    }
    
    public static String decryptor(String value) {
        StandardPBEStringEncryptor encryptor = new StandardPBEStringEncryptor();
        value=  StringUtils.replaceChars(value, "@", "/");
        encryptor.setPassword(seed);
        String decrypted = encryptor.decrypt(value);
       // System.out.print(decrypted); 
       
        return decrypted;
    }
    
//    
//    public static void main(String[] args) 
//    { 
//        String s = "20-21-24"; 
//        String encrypted; 
//        String decrypted; 
//
//        // Encryption of String 
//        encrypted = encryptor(s); 
//        encrypted = StringUtils.replaceChars(encrypted, "/", "-");
//        System.out.print(encrypted +"\n"); 
//
//        // Decryption of String 
//        encrypted = StringUtils.replaceChars(encrypted, "-", "/");
//        decrypted = decryptor(encrypted); 
//        System.out.print(decrypted); 
//    } 

}
