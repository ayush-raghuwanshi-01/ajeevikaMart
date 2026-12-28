package com.mapit.sup.trade.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * 
 * @author Manoj Sethiya
 */
@Entity
@Table(name = "USER_PASSWORD_HISTORY")
public class UserPasswordHistory {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private Long userId;
	private String passwordHash;

	@Column(name = "CHANGED_AT")
	private java.util.Date changedAt;

	public UserPasswordHistory() {
	}

	public UserPasswordHistory(Long userId, String passwordHash, java.util.Date changedAt) {
		this.userId = userId;
		this.passwordHash = passwordHash;
		this.changedAt = changedAt;
	}

	// Getters and Setters
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getPasswordHash() {
		return passwordHash;
	}

	public void setPasswordHash(String passwordHash) {
		this.passwordHash = passwordHash;
	}

	public java.util.Date getChangedAt() {
		return changedAt;
	}

	public void setChangedAt(java.util.Date changedAt) {
		this.changedAt = changedAt;
	}
}
