package com.mapit.sup.trade.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mapit.sup.trade.entity.CartInfoEntity;

@Repository
public interface CartInfoRepository extends JpaRepository<CartInfoEntity, Long> {

	CartInfoEntity findByCartId(Long id);

	List<CartInfoEntity> findByProduct_Id(long id);
	List<CartInfoEntity> findByCustomer_Id(long id);
	
	CartInfoEntity findByCustomer_IdAndProduct_IdAndProductMapping_Id(long customerId, long productId, long psmId);

	CartInfoEntity findByCustomer_IdAndProduct_IdAndProductMapping_IdAndTxnStatusNot(Long id, Long id2, Long id3, String string);

}
