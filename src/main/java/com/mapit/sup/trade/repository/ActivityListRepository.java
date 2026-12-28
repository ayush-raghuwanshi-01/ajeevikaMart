package com.mapit.sup.trade.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.mapit.sup.trade.entity.ActivityListEntity;

@Repository
public interface ActivityListRepository extends JpaRepository<ActivityListEntity, Long> {

	List<ActivityListEntity> findBySubCategoryIdAndStatus(String string,String status);

//	@Query("from ActivityListEntity s where (s.activityName like %:name% )")
	@Query("from ActivityListEntity s where s.activityName like concat('%', :name, '%')")
	public Page<ActivityListEntity> findByActivityName(Pageable pageable, @Param("name") String name);
	
}

