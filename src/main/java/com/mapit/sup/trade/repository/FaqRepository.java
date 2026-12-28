package com.mapit.sup.trade.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mapit.sup.trade.entity.Faq_master;

@Repository
public interface FaqRepository extends JpaRepository<Faq_master, Long> {

    List<Faq_master> findByIsActiveTrue();
}
