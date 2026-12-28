package com.mapit.sup.trade.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mapit.sup.trade.entity.ProductMaster;
import com.mapit.sup.trade.entity.ProductSupplierMapping;

public interface SupplierProductMappingRepository extends JpaRepository<ProductSupplierMapping, Long> {

	ProductSupplierMapping findBySupplierId(String shgCode);

	List<ProductSupplierMapping> findBySupplierId(Long supplierId);

//	Optional<ProductSupplierMapping> findById(Long shgCode);

	List<ProductSupplierMapping> findByProductMasterAndStatus(ProductMaster productMaster, String Status);
	
	//ProductSupplierMapping findFirstByProductMasterIdAndSupplierId(Long productMasterId, String supplierId);
	
//  '1' : Rejected by Block,  '3' : Rejected at District , '5' : Rejected at State
	@Query("SELECT p FROM ProductSupplierMapping p WHERE p.productMaster.id = :productMasterId AND p.supplierId = :supplierId AND p.statusCode NOT IN ('1', '3', '5')")
	ProductSupplierMapping findActiveMapping(
	    @Param("productMasterId") Long productMasterId, 
	    @Param("supplierId") String supplierId
	);

	long countByProductMaster_Id(Long productMasterId);

}
