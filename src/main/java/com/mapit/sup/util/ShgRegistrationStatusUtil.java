package com.mapit.sup.util;

import com.mapit.sup.entity.SHGRegistrationDetails;

/**
 * Resolves SHG registration approval status from tbl_shg_registration_details flags.
 * 0 = pending, 1 = approved, 2 = rejected
 */
public final class ShgRegistrationStatusUtil {

	public enum Status {
		NOT_REGISTERED,
		APPROVED,
		REJECTED,
		PENDING_BLOCK,
		PENDING_DISTRICT,
		PENDING_STATE;

		public boolean isRejected() {
			return this == REJECTED;
		}

		public boolean isPending() {
			return this == PENDING_BLOCK || this == PENDING_DISTRICT || this == PENDING_STATE;
		}
	}

	private ShgRegistrationStatusUtil() {
	}

	public static Status resolve(SHGRegistrationDetails details) {
		if (details == null) {
			return Status.NOT_REGISTERED;
		}

		int block = flag(details.getIsApprovedByBlock());
		int district = flag(details.getIsApprovedByDistrict());
		int state = flag(details.getIsApprovedByState());

		if (block == 1 && district == 1 && state == 1) {
			return Status.APPROVED;
		}
		if (block == 2 && district == 0 && state == 0) {
			return Status.REJECTED;
		}
		if (block == 1 && district == 2 && state == 0) {
			return Status.REJECTED;
		}
		if (block == 1 && district == 1 && state == 2) {
			return Status.REJECTED;
		}
		if (block == 0 && district == 0 && state == 0) {
			return Status.PENDING_BLOCK;
		}
		if (block == 1 && district == 0 && state == 0) {
			return Status.PENDING_DISTRICT;
		}
		if (block == 1 && district == 1 && state == 0) {
			return Status.PENDING_STATE;
		}

		if (block == 2 || district == 2 || state == 2) {
			return Status.REJECTED;
		}

		return Status.PENDING_BLOCK;
	}

	/**
	 * Returns a user-facing message when fetch/OTP must be blocked, or null if registration may proceed.
	 */
	public static String getFetchBlockMessage(Status status) {
		if (status == null) {
			return null;
		}
		switch (status) {
			case APPROVED:
				return "SHG is already approved.";
			case PENDING_BLOCK:
				return "Registration is pending at Block level.";
			case PENDING_DISTRICT:
				return "Registration is pending at District level.";
			case PENDING_STATE:
				return "Registration is pending at State level.";
			default:
				return null;
		}
	}

	private static int flag(Integer value) {
		return value != null ? value : 0;
	}
}
