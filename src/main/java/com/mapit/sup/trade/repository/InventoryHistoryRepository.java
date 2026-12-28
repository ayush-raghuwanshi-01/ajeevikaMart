package com.mapit.sup.trade.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.mapit.sup.trade.entity.InventoryHistory;

public interface InventoryHistoryRepository extends JpaRepository<InventoryHistory, Long> {
List<InventoryHistory> findByInventoryIdOrderByCreatedDateDesc(Long inventoryId);
}
