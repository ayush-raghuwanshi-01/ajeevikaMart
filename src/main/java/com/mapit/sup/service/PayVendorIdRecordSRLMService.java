package com.mapit.sup.service;

import java.io.IOException;

import com.mapit.sup.response.Response;

public interface PayVendorIdRecordSRLMService {
	
	//public PayVendorIdRecordSRLM uploadVendorId(SrlmSHG srlmSHG);

	public Response uploadVendorId(String path) throws IOException ;

	
}
