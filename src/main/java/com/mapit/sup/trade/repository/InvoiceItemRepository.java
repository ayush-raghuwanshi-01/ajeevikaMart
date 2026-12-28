package com.mapit.sup.trade.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mapit.sup.trade.entity.InvoiceItem;

@Repository
public interface InvoiceItemRepository extends JpaRepository<InvoiceItem, Long> {

  
	 List<InvoiceItem> findByInvoice_InvoiceId(Long invoiceId);
	 
	 @Query("SELECT ii FROM InvoiceItem ii WHERE ii.orderItemId = :orderItemId")
	 InvoiceItem findByOrderItemId(@Param("orderItemId") Long orderItemId);

}
