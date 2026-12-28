package com.mapit.sup.srlmOnWheels.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mapit.sup.srlmOnWheels.entity.TimeSlot;

@Repository
public interface TimeSlotRepository
        extends JpaRepository<TimeSlot, Long> {

    List<TimeSlot> findByIsActiveTrueOrderByStartTimeAsc();
}