package com.mapit.sup.trade.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mapit.sup.trade.entity.UserPasswordHistory;

/**
 * 
 * @author Manoj Sethiya
 */
public interface UserPasswordHistoryRepository extends JpaRepository<UserPasswordHistory, Long> {
	
    List<UserPasswordHistory> findTop5ByUserIdOrderByChangedAtDesc(Long userId);
    
    
    
    
}
