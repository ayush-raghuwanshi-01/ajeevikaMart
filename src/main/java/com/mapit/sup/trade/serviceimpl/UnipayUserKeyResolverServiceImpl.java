package com.mapit.sup.trade.serviceimpl;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.mapit.sup.entity.Users;
import com.mapit.sup.trade.exception.UnipayIntegrationException;
import com.mapit.sup.repository.UserRepository;
import com.mapit.sup.trade.service.UnipayUserKeyResolverService;
import com.mapit.sup.util.SUPUtil;

@Service
public class UnipayUserKeyResolverServiceImpl implements UnipayUserKeyResolverService {

    private final UserRepository userRepository;

    public UnipayUserKeyResolverServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public String resolveCurrentPortalUsername() {
        try {
            org.springframework.security.core.userdetails.User springUser = SUPUtil.getUserDetail();
            if (springUser != null && !isBlank(springUser.getUsername())) {
                return springUser.getUsername().trim();
            }
        } catch (Exception ignored) {
            // Fall back to SecurityContext below.
        }

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null
                && authentication.isAuthenticated()
                && !isBlank(authentication.getName())
                && !"anonymousUser".equalsIgnoreCase(authentication.getName())) {
            return authentication.getName().trim();
        }

        throw new UnipayIntegrationException("Unable to resolve the current logged-in portal user");
    }

    @Override
    public String resolveAuditUsername(String providedUsername) {
        String loggedInUsername = resolveCurrentPortalUsername();

        if (!isBlank(providedUsername)
                && !"SYSTEM".equalsIgnoreCase(providedUsername)
                && !loggedInUsername.equalsIgnoreCase(providedUsername.trim())) {
            throw new UnipayIntegrationException(
                    "Requested user does not match the logged-in portal user");
        }
        return loggedInUsername;
    }

    @Override
    public String resolvePushUserKey(String providedUsername) {
        Users user = resolveMappedUser(providedUsername);
        if (isBlank(user.getUnipayUserKey())) {
            throw new UnipayIntegrationException(
                    "UniPay push user key is not mapped for portal user: " + user.getUsername());
        }
        return user.getUnipayUserKey().trim();
    }

    @Override
    public String resolveSignatoryUserKey(String providedUsername) {
        Users user = resolveMappedUser(providedUsername);
        if (isBlank(user.getUnipaySignatoryUserKey())) {
            throw new UnipayIntegrationException(
                    "UniPay signatory user key is not mapped for portal user: " + user.getUsername());
        }
        return user.getUnipaySignatoryUserKey().trim();
    }

    @Override
    public String resolveSyncUserKey(String providedUsername) {
        Users user = resolveMappedUser(providedUsername);
        if (isBlank(user.getUnipaySyncUserKey())) {
            throw new UnipayIntegrationException(
                    "UniPay sync user key is not mapped for portal user: " + user.getUsername());
        }
        return user.getUnipaySyncUserKey().trim();
    }

    @Override
    public Long resolveOfficeId(String providedUsername) {
        Users user = resolveMappedUser(providedUsername);
        if (user.getUnipayOfficeId() == null || user.getUnipayOfficeId() <= 0) {
            throw new UnipayIntegrationException(
                    "UniPay office ID is not mapped for portal user: " + user.getUsername());
        }
        return user.getUnipayOfficeId();
    }

    @Override
    public String resolveDscReferenceKey(String providedUsername) {
        Users user = resolveMappedUser(providedUsername);
        if (isBlank(user.getUnipayDscReferenceKey())) {
            throw new UnipayIntegrationException(
                    "UniPay DSC reference key is not mapped for portal user: " + user.getUsername());
        }
        return user.getUnipayDscReferenceKey().trim();
    }

    private Users resolveMappedUser(String providedUsername) {
        String username = resolveAuditUsername(providedUsername);
        Users user = userRepository.findActiveByUsername(username);
        if (user == null) {
            throw new UnipayIntegrationException(
                    "Portal user not found or inactive: " + username);
        }
        return user;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
