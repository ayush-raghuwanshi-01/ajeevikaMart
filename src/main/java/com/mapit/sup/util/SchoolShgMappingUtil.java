package com.mapit.sup.util;

import jakarta.servlet.http.HttpServletRequest;

import com.mapit.sup.bean.BucketSchoolShgMapping;

public class SchoolShgMappingUtil {

	 public static BucketSchoolShgMapping getBucketInSession(HttpServletRequest request) {
		 BucketSchoolShgMapping bucketInfo = (BucketSchoolShgMapping) request.getSession().getAttribute("mySchoolShgMappingBucket");
	      if (bucketInfo == null) {
	    	  bucketInfo = new BucketSchoolShgMapping();
	          request.getSession().setAttribute("mySchoolShgMappingBucket", bucketInfo);
	      }
	      return bucketInfo;
	 }
	 public static void removeBucketInSession(HttpServletRequest request) {
	      request.getSession().removeAttribute("mySchoolShgMappingBucket");
	   }
	 
	 public static void storeLastOrderedBucketInSession(HttpServletRequest request, BucketSchoolShgMapping bucketInfo) {
	      request.getSession().setAttribute("lastOrderedSchoolShgMappingBucket", bucketInfo);
	 }
	 
	  public static BucketSchoolShgMapping getLastOrderedBucketInSession(HttpServletRequest request) {
	      return (BucketSchoolShgMapping) request.getSession().getAttribute("lastOrderedSchoolShgMappingBucket");
	 }
}
