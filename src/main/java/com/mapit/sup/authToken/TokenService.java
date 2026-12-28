package com.mapit.sup.authToken;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 
 * @author Manoj Sethiya
 */
@Service
public class TokenService {

	@Autowired
	private AuthTokenRepository tokenRepository;

	public String createToken(Authentication auth) {

		String tokenValue = UUID.randomUUID().toString().replace("-", "");

		AuthTokenEntity token = new AuthTokenEntity();
		token.setToken(tokenValue);
		token.setUsername(auth.getName());
		token.setExpiryTime(LocalDateTime.now().plusMinutes(30));
		token.setActive(true);

		tokenRepository.save(token);
		return tokenValue;
	}

//	@Transactional
//    public void invalidateAllByUsername(String username) {
//        tokenRepository.invalidateAllByUsername(username);
//    }

	@Transactional
	public String validateToken(String tokenValue) {

		AuthTokenEntity token = tokenRepository.findByTokenAndActive(tokenValue, true);

		if (token == null) {
			return null;
		}

		//ONLY compare with NOW
		if (token.getExpiryTime().isBefore(LocalDateTime.now())) {
			token.setActive(false);
			tokenRepository.save(token);
			return null;
		}

		return token.getUsername();
	}

	@Transactional
	public void invalidateToken(String tokenValue) {

		AuthTokenEntity token = tokenRepository.findByTokenAndActive(tokenValue, true);

		if (token != null) {
			token.setActive(false);
			tokenRepository.save(token);
		}
	}
}
