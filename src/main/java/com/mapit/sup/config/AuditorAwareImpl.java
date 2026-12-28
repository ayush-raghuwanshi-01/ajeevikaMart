package com.mapit.sup.config;

import java.util.Optional;

import org.springframework.data.domain.AuditorAware;

import com.mapit.sup.util.SUPUtil;

public class AuditorAwareImpl implements AuditorAware<String> {

	@Override
	public Optional<String> getCurrentAuditor() {

		String username = null;

		if (SUPUtil.getUserDetail() != null) {
			username = SUPUtil.getUserDetail().getUsername();
		}

		return Optional.ofNullable(username);
	}

}
