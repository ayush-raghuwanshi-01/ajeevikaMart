package com.mapit.sup.trade.service;

/**
 * 
 * @author Manoj Sethiya
 */
public interface UserPasswordHistoryService {

	void savePassword(Long userId, String bcryptPassword);

}
