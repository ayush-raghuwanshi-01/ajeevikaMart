package com.mapit.sup.trade.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mapit.sup.trade.entity.ProductSHGMemberMapping;

public interface ProductSHGMemberMappingRepository extends JpaRepository<ProductSHGMemberMapping, Long>{
List<ProductSHGMemberMapping> findByProductIdAndShgGroupCode(Long productId,Long shgGroupCode);

List<ProductSHGMemberMapping> findByShgGroupCode(Long shgGroupCode);
}
