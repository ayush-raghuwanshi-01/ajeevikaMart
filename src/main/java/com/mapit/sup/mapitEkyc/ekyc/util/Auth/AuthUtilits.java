package com.mapit.sup.mapitEkyc.ekyc.util.Auth;


//import org.apache.log4j.Logger;

import com.mapit.sup.mapitEkyc.ekyc.domain.authentication.helper.PidCreator;
import com.mapit.sup.mapitEkyc.ekyc.domain.authentication.subservice.EncPidResult;



public class AuthUtilits {

//	protected static Logger logger = Logger.getLogger(AuthUtilits.class);

	public static AuthAUADataCreator createAuaAuthRequest(com.mapit.sup.mapitEkyc.ekyc.domain.authentication.subservice.Pid subservicePid, EncPidResult encPidResult) {

		// will generate skey and hmac
		Object pid = PidCreator.createXmlPid(subservicePid);

		return new AuthAUADataCreator(pid, encPidResult);
	}

}
