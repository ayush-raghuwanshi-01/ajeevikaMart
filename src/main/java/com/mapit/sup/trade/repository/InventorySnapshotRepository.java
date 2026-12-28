package com.mapit.sup.trade.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mapit.sup.trade.entity.InventorySnapshot;

public interface InventorySnapshotRepository extends JpaRepository<InventorySnapshot, Long> {
    // No custom findById; JpaRepository already provides Optional<InventorySnapshot> findById(Long)
}
