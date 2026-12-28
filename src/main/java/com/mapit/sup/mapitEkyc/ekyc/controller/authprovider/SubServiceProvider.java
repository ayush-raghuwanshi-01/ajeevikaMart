package com.mapit.sup.mapitEkyc.ekyc.controller.authprovider;

import com.mapit.sup.mapitEkyc.ekyc.domain.authentication.subservice.EncPidResult;
import com.mapit.sup.mapitEkyc.ekyc.domain.authentication.subservice.Pid;
import com.mapit.sup.mapitEkyc.ekyc.util.Auth.AuthUtilits;



public class SubServiceProvider {



	public EncPidResult generateEncPid(Pid pid){
		EncPidResult encPidResult = new EncPidResult();
		try 
		{
			AuthUtilits.createAuaAuthRequest(pid, encPidResult);
		} catch (Exception e) {
			e.printStackTrace();

		}
		return encPidResult;	
	}

}
