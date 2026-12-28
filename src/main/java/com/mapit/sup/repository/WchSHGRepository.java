/*
 * package com.mapit.sup.repository;
 * 
 * import org.springframework.data.jpa.repository.JpaRepository; import
 * org.springframework.data.jpa.repository.Query; import
 * org.springframework.data.repository.query.Param;
 * 
 * import com.mapit.sup.entity.WcdSHG;
 * 
 * public interface WchSHGRepository extends JpaRepository<WcdSHG, Long>{
 * 
 * WcdSHG findByShgContactNo(String mbNo);
 * 
 * WcdSHG findByAccountNoAndIfscCode(String accNo, String ifscNo);
 * 
 * WcdSHG findByShgGroupCode(String shgCode);
 * 
 * //WcdSHG findByShgGroupCode1(String shgCode);
 * 
 * @Query(value =
 * "select * from wcd_shg_master b where b.shg_group_code=:shgCode or b.shg_contact_no=:shgCode"
 * , nativeQuery = true) WcdSHG findByShgGroupCode1( @Param("shgCode") String
 * shgCode);
 * 
 * WcdSHG findByAccountNo(String accNo);
 * 
 * 
 * 
 * }
 */