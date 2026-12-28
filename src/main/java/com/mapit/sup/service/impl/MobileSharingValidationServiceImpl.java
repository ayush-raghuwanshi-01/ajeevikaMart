package com.mapit.sup.service.impl;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapit.sup.constants.Constants;
import com.mapit.sup.entity.MobileSharingRule;
import com.mapit.sup.entity.Role;
import com.mapit.sup.entity.Users;
import com.mapit.sup.repository.MobileSharingRuleRepository;
import com.mapit.sup.repository.UserRepository;
import com.mapit.sup.service.MobileSharingValidationService;

@Service
public class MobileSharingValidationServiceImpl implements MobileSharingValidationService {

	private static final Logger logger = LoggerFactory.getLogger(MobileSharingValidationServiceImpl.class);

	@Autowired
	private MobileSharingRuleRepository mobileSharingRuleRepository;

	@Autowired
	private UserRepository userRepository;

	@Override
	public String validateMobileForRole(String mobileNo, String targetRoleCode) {
		if (StringUtils.isBlank(mobileNo)) {
			return "Mobile number is required.";
		}
		if (StringUtils.isBlank(targetRoleCode)) {
			return "Target role is required.";
		}

		String mobile = mobileNo.trim();
		String targetRole = targetRoleCode.trim();

		Set<String> existingRoles = findExistingRolesFromUsers(mobile);
		if (existingRoles.isEmpty()) {
			return null;
		}

		for (String existingRole : existingRoles) {
			if (!isSharingAllowed(existingRole, targetRole)) {
				logger.info("Mobile {} blocked for {} — existing role {}", mobile, targetRole, existingRole);
				if (existingRole.equals(targetRole)) {
					return "This mobile number is already registered.";
				}
				return "This mobile number cannot be used for the selected user type.";
			}
		}

		return null;
	}

	private Set<String> findExistingRolesFromUsers(String mobileNo) {
		Set<String> roles = new LinkedHashSet<>();

		List<Users> usersByMobile = userRepository.findAllByMobileNoWithRoles(mobileNo);
		for (Users user : usersByMobile) {
			collectRoles(roles, user);
		}

		return roles;
	}

	private void collectRoles(Set<String> roles, Users user) {
		if (user == null || Constants.STATUS_DELETED.equalsIgnoreCase(StringUtils.trimToEmpty(user.getStatus()))) {
			return;
		}
		if (user.getRoles() == null) {
			return;
		}
		for (Role role : user.getRoles()) {
			if (role != null && StringUtils.isNotBlank(role.getRoleCode())) {
				roles.add(role.getRoleCode().trim());
			}
		}
	}

	/**
	 * Checks tbl_mobile_sharing_rule for the pair (existingRole, targetRole).
	 * <p>
	 * Rows are stored with role_code_a &lt;= role_code_b (e.g. CUSTOMER + DEPARTMENT,
	 * never DEPARTMENT + CUSTOMER). Params are sorted to match that column order before lookup.
	 * </p>
	 * <p>
	 * When adding a new role type in future, insert sharing rules in the same order only:
	 * smaller {@code role_code} in {@code role_code_a}, larger in {@code role_code_b}
	 * (table CHECK constraint: role_code_a &lt;= role_code_b). Same-type pairs use identical
	 * values in both columns (e.g. ROLE_CUSTOMER + ROLE_CUSTOMER).
	 * </p>
	 *
	 * @return true if same_mobile_allowed = 1; false if rule is NO or no active row exists
	 */
	private boolean isSharingAllowed(String existingRole, String targetRole) {
		// Align with DB: role_code_a is the lexicographically smaller role_code
		String roleA = existingRole.compareTo(targetRole) <= 0 ? existingRole : targetRole;
		String roleB = existingRole.compareTo(targetRole) <= 0 ? targetRole : existingRole;

		return mobileSharingRuleRepository.findByRoleCodeAAndRoleCodeBAndActiveTrue(roleA, roleB)
				.map(MobileSharingRule::isSameMobileAllowed)
				.orElseGet(() -> {
					logger.warn("No active mobile sharing rule for {} / {}", roleA, roleB);
					return false;
				});
	}
}
