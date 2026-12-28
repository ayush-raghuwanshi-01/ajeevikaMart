package com.mapit.sup.trade.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mapit.sup.trade.entity.ProductSupplierAttribute;
import com.mapit.sup.trade.entity.ProductSupplierMapping;

public interface ProductSupplierAttributeRepository extends JpaRepository<ProductSupplierAttribute, Long>{

	List<ProductSupplierAttribute> findByProductSupplierMapping(ProductSupplierMapping productSupplierMapping);

	List<ProductSupplierAttribute> findByProductSupplierMappingId(Long productSupplierMappingId);
//	ProductSupplierMapping findById(Long id);
	void deleteByProductSupplierMapping( ProductSupplierMapping prodM);
}
