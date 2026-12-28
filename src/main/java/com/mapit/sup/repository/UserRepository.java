package com.mapit.sup.repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mapit.sup.entity.Users;

public interface UserRepository extends JpaRepository<Users, Long> {

	Users findByMobileNo(String mobileNo);

	Users findByEmailId(String emailId);

	Users findByEmailIdAndStatus(String emailId, String status);

	Users findByUsernameAndStatus(String username, String status);

	Users findByUsernameAndStatusNot(String username, String status);

	Page<Users> findByNameContainingAndStatusNotIn(Pageable pageable, String name, String[] status);

	Page<Users> findByStatusNotIn(Pageable pageable, String[] status);

	long countByStatusNotIn(String[] status);

	Users findByEmailIdAndStatusNot(String emailId, String status);

	Users findByIdAndVerificationRandomString(Long id, String verificationRandomString);

	@Query("from Users u where (u.name like %:name%) and (u.status = COALESCE(:status,u.status) "
			+ "and (u.username = COALESCE(:username,u.username)) and (u.emailId= COALESCE( :emailId, u.emailId)))")
	Page<Users> findByNameContainingAndStatusAndUsernameAndEmailId(Pageable pageable,
			@Param("name") String name, @Param("status") String status,
			@Param("username") String username, @Param("emailId") String emailId);

	@Query("from Users u where u.status = COALESCE(:status,u.status) "
			+ "and (u.username = COALESCE(:username,u.username)) and (u.emailId= COALESCE(:emailId, u.emailId))")
	Page<Users> findByStatusAndUsernameAndEmailId(Pageable pageable,
			@Param("status") String status, @Param("username") String username, @Param("emailId") String emailId);

	List<Users> findByMobileNoAndStatus(String mobileNo, String status);

	Optional<Users> findById(Long id);

	Users findByIdAndStatus(Long id, String statusActive);

//	Users findById(String approvedBy);

	List<Users> findByUsernameOrMobileNo(String userName, String mobileNo);

	@Query("from Users u where 1=1 and id in(1153,1155) ")
	List<Users> getUsersPasssowrdSet();

	Users findByTokenId(String tokenId);

	Users findByTokenIdAndTokenGeneratedOn(String tokenId, Date tokenGeneratedDate);

	Users findByUsername(String myId);

	Long countByStatus(String status);

	@Query("SELECT COUNT(u.id) FROM Users u")
	Long getTotalUsers();

	@Query(value = "SELECT d.demography_name_eng AS districtName, COUNT(u.id) AS districtActiveUsers, (SELECT COUNT(u_total.id) FROM USERS u_total JOIN demography d_total ON u_total.DISTRICT = d_total.demographyid WHERE u_total.status = 'ACTIVE' AND d_total.parentdemographyid <> 0) AS grandTotalActiveUsers, ROUND((COUNT(u.id) * 1.0 / (SELECT COUNT(u_total.id) FROM USERS u_total JOIN demography d_total ON u_total.DISTRICT = d_total.demographyid WHERE u_total.status = 'ACTIVE' AND d_total.parentdemographyid <> 0)) * 100, 2) AS contributionPercentage FROM USERS u JOIN demography d ON u.DISTRICT = d.demographyid WHERE u.status = 'ACTIVE' AND d.parentdemographyid <> 0 GROUP BY d.demography_name_eng, d.demographyid ORDER BY contributionPercentage DESC", nativeQuery = true)
	List<Object[]> findDistrictContributionRawData();

	@Query("from Users u where u.username = :username and upper(coalesce(u.status,'ACTIVE')) = 'ACTIVE'")
	Users findActiveByUsername(@Param("username") String username);
	
	
	@Query("SELECT u FROM Users u JOIN u.role r WHERE u.mobileNo = :mobile AND r.roleCode = :role")
	Users findByMobileAndRole(@Param("mobile") String mobile, @Param("role") String role);

	@Query("SELECT u FROM Users u JOIN u.role r WHERE u.mobileNo = :mobile AND r.roleCode = :role")
	List<Users> findListByMobileAndRole(@Param("mobile") String mobile,
	                                @Param("role") String role);
	
	List<Users> findAllByMobileNo(String mobileNo);
	
	@Query("""
			select distinct u
			from Users u
			left join fetch u.role r
			where u.mobileNo = :mobile
			""")
			List<Users> findAllByMobileNoWithRoles(@Param("mobile") String mobile);

	@Query("""
			select distinct u
			from Users u
			left join fetch u.role r
			where u.username = :username and upper(coalesce(u.status,'ACTIVE')) = 'ACTIVE'
			""")
	Users findActiveByUsernameWithRoles(@Param("username") String username);
}