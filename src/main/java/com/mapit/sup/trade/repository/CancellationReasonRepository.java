package com.mapit.sup.trade.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mapit.sup.trade.entity.CancellationReason;

public interface CancellationReasonRepository 
extends JpaRepository<CancellationReason, Long> {

List<CancellationReason> findByIsActiveTrueOrderByReasonIdAsc();
}

