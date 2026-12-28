package com.mapit.sup.trade.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mapit.sup.trade.entity.Warehouse;

@Repository
public interface WarehouseRepository extends JpaRepository<Warehouse, Long>, JpaSpecificationExecutor<Warehouse> {
     
    
    Optional<Warehouse> findById(Long id);
    
    
    @Query(value = "SELECT id FROM tbl_warehouse WHERE office_id = :officeId", nativeQuery = true)
    Long findWarehouseIdbyOfficeId(@Param("officeId") Long officeId);

    @Query(value = "SELECT name FROM tbl_warehouse WHERE office_id = :officeId LIMIT 1", nativeQuery = true)
    String findNameByOfficeId(@Param("officeId") Long officeId);
    
    //***********************rakesh***************************
    @Query(value = "SELECT " +
            "wh.name, " +
            "pm.product_name, " +
            "SUM(oi.quantity), " +
            "SUM(oi.total_price) " +
            "FROM tbl_orders o " +
            "JOIN tbl_order_items oi ON o.order_id = oi.order_id " +
            "JOIN trade_product_master pm ON oi.product_id = pm.id " +
            "JOIN tbl_warehouse wh ON o.warehouse_id = wh.id " + // Warehouse Master Table Join
            "GROUP BY wh.name, pm.product_name " +
            "ORDER BY wh.name, pm.product_name", 
            nativeQuery = true)
    
    List<Object[]> getWarehouseWiseSalesReport();
}
