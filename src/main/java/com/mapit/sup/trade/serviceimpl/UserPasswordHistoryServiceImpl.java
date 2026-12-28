package com.mapit.sup.trade.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mapit.sup.trade.entity.UserPasswordHistory;
import com.mapit.sup.trade.repository.UserPasswordHistoryRepository;
import com.mapit.sup.trade.service.UserPasswordHistoryService;

/**
 * 
 * @author Manoj Sethiya
 */
@Service
public class UserPasswordHistoryServiceImpl implements UserPasswordHistoryService {

	@Autowired
	private UserPasswordHistoryRepository passwordHistoryRepository;

	@Override
	public void savePassword(Long userId, String bcryptPassword) {
		// Fetch the last 5 passwords (most recent first)
		List<UserPasswordHistory> lastPasswords = passwordHistoryRepository
				.findTop5ByUserIdOrderByChangedAtDesc(userId);

		// If there are already 5 passwords, delete the oldest one
		if (lastPasswords.size() == 5) {
			UserPasswordHistory oldest = lastPasswords.get(lastPasswords.size() - 1); // last in list is oldest
			passwordHistoryRepository.delete(oldest);
		}

		// Save the new password
		UserPasswordHistory history = new UserPasswordHistory();
		history.setUserId(userId);
		history.setPasswordHash(bcryptPassword);
		history.setChangedAt(new java.util.Date());

		passwordHistoryRepository.save(history);
	}
}
