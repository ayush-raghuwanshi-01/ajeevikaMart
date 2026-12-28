package com.mapit.sup.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.mapit.sup.util.SHAHashingUtil;

@Configuration
public class PasswordConfig {

	  private static final Logger logger = LoggerFactory.getLogger(PasswordConfig.class);
    @Bean
    public PasswordEncoder passwordEncoder() {
        final BCryptPasswordEncoder bcrypt = new BCryptPasswordEncoder();

        return new PasswordEncoder() {
            @Override
            public String encode(CharSequence rawPassword) {
                return "{bcrypt}" + bcrypt.encode(rawPassword);
            }

            @Override
            public boolean matches(CharSequence rawPassword, String encodedPassword) {
                if (encodedPassword == null) return false;

                String stored = encodedPassword.startsWith("{bcrypt}") 
                    ? encodedPassword.substring("{bcrypt}".length())
                    : encodedPassword;

//                if (bcrypt.matches(rawPassword, stored)) return true;
                boolean bcryptMatched = bcrypt.matches(rawPassword, stored);

               logger.info("LOGIN DEBUG - BCrypt matched = " + bcryptMatched);
               logger.info("LOGIN DEBUG - Stored starts with BCrypt = "
                        + (stored != null && stored.startsWith("$2")));

                if (bcryptMatched) return true;

                try {
                    String legacySha = SHAHashingUtil.encryptPassword(rawPassword.toString()).toString();
                    if (bcrypt.matches(legacySha, stored)) return true;
                } catch (Exception ignore) {}

                return false;
            }
        };
    }
}