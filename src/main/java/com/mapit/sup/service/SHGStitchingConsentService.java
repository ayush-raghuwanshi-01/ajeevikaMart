package com.mapit.sup.service;

import com.mapit.sup.response.Response;

public interface SHGStitchingConsentService {

	public Response fetchMemberPerCapacity(String deptType, int sessionID, int district);
}
