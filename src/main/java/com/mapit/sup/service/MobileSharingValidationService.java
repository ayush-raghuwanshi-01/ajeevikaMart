package com.mapit.sup.service;

/**
 * Common mobile validation against {@code users} + {@code tbl_mobile_sharing_rule}.
 * Approval/pending flows (SHG, SP, etc.) where user row is not created yet
 * must keep their own checks in the respective API.
 */
public interface MobileSharingValidationService {

	/**
	 * @param mobileNo       mobile being registered
	 * @param targetRoleCode role of the user being created (e.g. ROLE_CUSTOMER)
	 * @return {@code null} if allowed; otherwise error message to return to caller
	 */
	String validateMobileForRole(String mobileNo, String targetRoleCode);
}
