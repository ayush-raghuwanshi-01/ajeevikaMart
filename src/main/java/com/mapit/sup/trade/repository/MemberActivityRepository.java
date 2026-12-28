package com.mapit.sup.trade.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mapit.sup.trade.entity.ShgSrlmMemberActivity;

@Repository
public interface MemberActivityRepository extends JpaRepository<ShgSrlmMemberActivity, Long> {

	List<ShgSrlmMemberActivity> findByMemberCode(long memberCode);

	List<ShgSrlmMemberActivity> findByMemberCodeAndIsActive(long parseLong, String string);

	

	ShgSrlmMemberActivity findByActivityIdAndMemberCode(Long activityId, Long memberCode);

	ShgSrlmMemberActivity findByActivityIdAndMemberCodeAndIsActive(Long activityId, Long memberCode,String isActive);

			
			
}
