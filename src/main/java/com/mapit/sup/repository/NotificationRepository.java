package com.mapit.sup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mapit.sup.entity.Notification;

public interface NotificationRepository extends JpaRepository<Notification, Integer>{
	
	List<Notification> findByStatus(String status);

}
