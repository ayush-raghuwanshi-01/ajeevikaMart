package com.mapit.sup.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mapit.sup.bean.OrderDeleteDetailsBean;
import com.mapit.sup.entity.OrderDeleteDetails;
 
@Repository
public interface OrderDeleteDetailsRepository extends JpaRepository<OrderDeleteDetails,Long>{
	
//	 @Query(value="select * from shg_tbl_unmapping_log where  file_id =:fileId" ,nativeQuery = true)
// 	  List<OrderDeleteDetails> getdetailsByFileId(@Param("fileId") Long fileId);


//	 @Query(value="select * from shg_tbl_unmapping_log where  order_id =:orderId" ,nativeQuery = true)
// 	  OrderDeleteDetails getdetailsByOrderId(@Param("orderId") String orderId);
//
//	 @Query(value="DELETE tbl_school_uniform_order, sbi_file_details, tbl_school_order_class_details\r\n"
//	 		+ "FROM tbl_school_uniform_order\r\n"
//	 		+ "INNER JOIN sbi_file_details ON tbl_school_uniform_order.order_id = sbi_file_details.order_id\r\n"
//	 		+ "inner join tbl_school_order_class_details on tbl_school_uniform_order.order_id=tbl_school_order_class_details.order_id\r\n"
//	 		+ "WHERE tbl_school_uniform_order.order_id=:order_id ",nativeQuery = true)
//	  OrderDeleteDetails fatchAlldetailsByOrderId(OrderDeleteDetails orderDeleteDetails, @Param("order_id") String orderId);
//	 

	OrderDeleteDetails save(OrderDeleteDetailsBean requestDetailsBean);
	



}
