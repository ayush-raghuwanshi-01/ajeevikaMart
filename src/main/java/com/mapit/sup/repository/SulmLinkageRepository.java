/*
 * package com.mapit.sup.repository;
 * 
 * import java.util.List;
 * 
 * import org.springframework.data.jpa.repository.JpaRepository; import
 * org.springframework.data.jpa.repository.Query; import
 * org.springframework.data.repository.query.Param;
 * 
 * import com.mapit.sup.entity.SulmShgMemberLinkage;
 * 
 * public interface SulmLinkageRepository extends
 * JpaRepository<SulmShgMemberLinkage, Long>{
 * 
 * @Query("from SulmShgMemberLinkage m WHERE shgGroupCode =:shgGroupCode ")
 * List<SulmShgMemberLinkage> findByShgGroupCode(@Param("shgGroupCode")String
 * shgGroupCode);
 * 
 * }
 */