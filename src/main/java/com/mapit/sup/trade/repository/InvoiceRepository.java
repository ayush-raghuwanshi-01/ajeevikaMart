package com.mapit.sup.trade.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mapit.sup.trade.entity.Invoice;


@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, Long> {

	// Find invoice by orderId
	Invoice findByOrderId(Long orderId);


}
