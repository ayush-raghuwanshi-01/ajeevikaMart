package com.mapit.sup.service.impl;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

import org.springframework.stereotype.Service;

import com.mapit.sup.response.Response;
import com.mapit.sup.service.SHGStitchingConsentService;

@Service
public class SHGStitchingConsentServiceImpl implements SHGStitchingConsentService {

	@PersistenceContext
	private EntityManager em;

	@Override
	public Response fetchMemberPerCapacity(String deptType, int sessionID, int district) {
		Response response = new Response();
		StoredProcedureQuery spQuery = (StoredProcedureQuery) em.createStoredProcedureQuery("CalculateTotalCapacity")
				.registerStoredProcedureParameter("deptType", String.class, ParameterMode.IN)
				.registerStoredProcedureParameter("sessionID", Integer.class, ParameterMode.IN)
				.registerStoredProcedureParameter("districtdemographyid", Integer.class, ParameterMode.IN)
				.registerStoredProcedureParameter("totalCapacity", String.class, ParameterMode.OUT)
				.registerStoredProcedureParameter("message", String.class, ParameterMode.OUT)
				.registerStoredProcedureParameter("code", String.class, ParameterMode.OUT);
		spQuery.setParameter("deptType", deptType);
		spQuery.setParameter("sessionID", sessionID);
		spQuery.setParameter("districtdemographyid", district);

		// Execute the stored procedure
		spQuery.execute();

		// Retrieve the result from the OUT parameter
		String totalCapacity = (String) spQuery.getOutputParameterValue("totalCapacity");
		String message = (String) spQuery.getOutputParameterValue("message");
		String code = (String) spQuery.getOutputParameterValue("code");

		response.setMessage(message);
		response.setCode(code);
		response.setObject(totalCapacity);

		return response;
	}

}
