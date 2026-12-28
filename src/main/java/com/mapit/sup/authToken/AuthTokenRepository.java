package com.mapit.sup.authToken;

import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * 
 * @author Manoj Sethiya
 */
public interface AuthTokenRepository extends JpaRepository<AuthTokenEntity, Long> {

	AuthTokenEntity findByTokenAndActive(String token, boolean active);

	void deleteByExpiryTimeBefore(LocalDateTime time);

//	@Modifying
//	@Query("update AuthTokenEntity t set t.active = false where t.username = :username")
//	void invalidateAllByUsername(@Param("username") String username);

	
	// DELETE FROM auth_tokens WHERE expiry_time < NOW() OR active = 0;
	void deleteByActiveFalse();
}
