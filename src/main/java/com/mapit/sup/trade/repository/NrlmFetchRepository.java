package com.mapit.sup.trade.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mapit.sup.entity.SrlmSHG;
import com.mapit.sup.trade.repository.projection.NrlmShgMasterProjection;
import com.mapit.sup.trade.repository.projection.NrlmShgMemberProjection;

public interface NrlmFetchRepository extends JpaRepository<SrlmSHG, Long> {

	@Query(value = """
	        SELECT
	            sd.shg_code AS shgCode,
	            sd.guid AS guid,
	            sd.shg_name AS shgName,
	            sd.formation_date AS formationDate,

	            (SELECT dsbbd.Bank_Code
	             FROM nrlm_shg_banks sb
	             LEFT JOIN data_srlm_bank_branch_details dsbbd
	                    ON sb.ifsc_code = dsbbd.IFSC_Code
	             WHERE sb.shg_code = sd.shg_code
	               AND sb.is_default = 1
	             LIMIT 1) AS bankCode,

	            (SELECT dsbm.Bank_Name
	             FROM data_srlm_bank_master dsbm
	             WHERE dsbm.Bank_Code IN (
	                 SELECT dsbbd.Bank_Code
	                 FROM nrlm_shg_banks sb
	                 LEFT JOIN data_srlm_bank_branch_details dsbbd
	                        ON sb.ifsc_code = dsbbd.IFSC_Code
	                 WHERE sb.shg_code = sd.shg_code
	                   AND sb.is_default = 1
	             )
	             LIMIT 1) AS bankName,

	            (SELECT dsbbd.Branch_Code
	             FROM nrlm_shg_banks sb
	             LEFT JOIN data_srlm_bank_branch_details dsbbd
	                    ON sb.ifsc_code = dsbbd.IFSC_Code
	             WHERE sb.shg_code = sd.shg_code
	               AND sb.is_default = 1
	             LIMIT 1) AS bankBranchCode,

	            (SELECT dsbbd.Branch_Name
	             FROM nrlm_shg_banks sb
	             LEFT JOIN data_srlm_bank_branch_details dsbbd
	                    ON sb.ifsc_code = dsbbd.IFSC_Code
	             WHERE sb.shg_code = sd.shg_code
	               AND sb.is_default = 1
	             LIMIT 1) AS branchName,

	            (SELECT dsbbd.IFSC_Code
	             FROM nrlm_shg_banks sb
	             LEFT JOIN data_srlm_bank_branch_details dsbbd
	                    ON sb.ifsc_code = dsbbd.IFSC_Code
	             WHERE sb.shg_code = sd.shg_code
	               AND sb.is_default = 1
	             LIMIT 1) AS ifscCode,

	            (SELECT sb.account_no
	             FROM nrlm_shg_banks sb
	             WHERE sb.shg_code = sd.shg_code
	               AND sb.is_default = 1
	             LIMIT 1) AS bankAccountNo,

	            (SELECT DATE_FORMAT(sb.account_opening_date, '%d-%m-%Y')
	             FROM nrlm_shg_banks sb
	             WHERE sb.shg_code = sd.shg_code
	               AND sb.is_default = 1
	             LIMIT 1) AS opDateOfAccount,

	            sd.meeting_frequency AS meetingFrequency,
	            NULL AS usualAmountOfSaving,
	            sd.cooption_date AS cooptionDate,
	            NULL AS shgActive,
	            NULL AS compStatus,
	            0 AS isInterestedForStiching,
	            NULL AS stichingCapacity,

	            CAST(
	                (SELECT sa.village_id
	                 FROM nrlm_shg_addresses sa
	                 WHERE sa.shg_code = sd.shg_code
	                 LIMIT 1)
	                AS UNSIGNED
	            ) AS demographyid,

	            NULL AS perMemberCapacity,

	            (SELECT sp.phone_no
	             FROM nrlm_shg_phones sp
	             WHERE sp.shg_code = sd.shg_code
	               AND sp.is_default = 1
	             LIMIT 1) AS mobileNo,

	            NULL AS newMobileNo,
	            NULL AS shgNameAcUpdated,

	            CAST(
	                (SELECT sa.state_id
	                 FROM nrlm_shg_addresses sa
	                 WHERE sa.shg_code = sd.shg_code
	                 LIMIT 1)
	                AS UNSIGNED
	            ) AS stateDemographyId,

	            CAST(
	                (SELECT sa.district_id
	                 FROM nrlm_shg_addresses sa
	                 WHERE sa.shg_code = sd.shg_code
	                 LIMIT 1)
	                AS UNSIGNED
	            ) AS districtDemographyId,

	            CAST(
	                (SELECT sa.block_id
	                 FROM nrlm_shg_addresses sa
	                 WHERE sa.shg_code = sd.shg_code
	                 LIMIT 1)
	                AS UNSIGNED
	            ) AS blockDemographyId,

	            CAST(
	                (SELECT sa.panchayat_id
	                 FROM nrlm_shg_addresses sa
	                 WHERE sa.shg_code = sd.shg_code
	                 LIMIT 1)
	                AS UNSIGNED
	            ) AS localbodyDemographyId,

	            '1' AS isApproved,
	            NULL AS approvedBy,
	            NULL AS approvedDate,
	            NULL AS requestDate,
	            NULL AS approveRemark,

	            (SELECT mem.member_name
	             FROM nrlm_shg_members mem
	             WHERE mem.shg_code = sd.shg_code
	               AND mem.member_designations IS NOT NULL
	               AND (
	                   mem.member_designations LIKE '%"is_signatory": "1"%'
	                OR mem.member_designations LIKE '%"is_signatory":"1"%'
	                OR mem.member_designations LIKE '%"is_signatory":1%'
	                OR mem.member_designations LIKE '%"is_signatory":true%'
	               )
	             ORDER BY CASE
	                 WHEN mem.member_designations LIKE '%President%' THEN 1
	                 WHEN mem.member_designations LIKE '%Secretary%' THEN 2
	                 WHEN mem.member_designations LIKE '%Treasurer%' THEN 3
	                 ELSE 4
	             END ASC
	             LIMIT 1) AS shgOwnerName,

	            (SELECT
	                CASE
	                    WHEN mem.member_designations LIKE '%President%' THEN 'President'
	                    WHEN mem.member_designations LIKE '%Secretary%' THEN 'Secretary'
	                    WHEN mem.member_designations LIKE '%Treasurer%' THEN 'Treasurer'
	                    ELSE JSON_UNQUOTE(
	                        JSON_EXTRACT(
	                            mem.member_designations,
	                            '$[0].designation'
	                        )
	                    )
	                END
	             FROM nrlm_shg_members mem
	             WHERE mem.shg_code = sd.shg_code
	               AND mem.member_designations IS NOT NULL
	               AND (
	                   mem.member_designations LIKE '%"is_signatory": "1"%'
	                OR mem.member_designations LIKE '%"is_signatory":"1"%'
	                OR mem.member_designations LIKE '%"is_signatory":1%'
	                OR mem.member_designations LIKE '%"is_signatory":true%'
	               )
	             ORDER BY CASE
	                 WHEN mem.member_designations LIKE '%President%' THEN 1
	                 WHEN mem.member_designations LIKE '%Secretary%' THEN 2
	                 WHEN mem.member_designations LIKE '%Treasurer%' THEN 3
	                 ELSE 4
	             END ASC
	             LIMIT 1) AS shgOwnerDesignation,

	            CAST(
	                (SELECT sa.district_lgd
	                 FROM nrlm_shg_addresses sa
	                 WHERE sa.shg_code = sd.shg_code
	                 LIMIT 1)
	                AS UNSIGNED
	            ) AS districtLgdCode,

	            (SELECT sa.district_name
	             FROM nrlm_shg_addresses sa
	             WHERE sa.shg_code = sd.shg_code
	             LIMIT 1) AS districtName,

	            CAST(
	                (SELECT sa.block_lgd
	                 FROM nrlm_shg_addresses sa
	                 WHERE sa.shg_code = sd.shg_code
	                 LIMIT 1)
	                AS UNSIGNED
	            ) AS blockLgdCode,

	            (SELECT sa.block_name
	             FROM nrlm_shg_addresses sa
	             WHERE sa.shg_code = sd.shg_code
	             LIMIT 1) AS blockName,

	            sd.created_by AS createdBy,

	            COALESCE(
	                STR_TO_DATE(
	                    sd.created_date,
	                    '%Y-%m-%dT%H:%i:%s'
	                ),
	                STR_TO_DATE(
	                    sd.created_date,
	                    '%Y-%m-%d %H:%i:%s'
	                ),
	                STR_TO_DATE(
	                    sd.created_date,
	                    '%Y-%m-%d'
	                ),
	                NOW()
	            ) AS createdDate,

	            COALESCE(
	                STR_TO_DATE(
	                    sd.updated_date,
	                    '%Y-%m-%dT%H:%i:%s'
	                ),
	                STR_TO_DATE(
	                    sd.updated_date,
	                    '%Y-%m-%d %H:%i:%s'
	                ),
	                STR_TO_DATE(
	                    sd.updated_date,
	                    '%Y-%m-%d'
	                ),
	                NULL
	            ) AS modifiedDate,

	            CAST(sd.updated_by AS BINARY) AS modifiedBy,

	            0 AS flag,
	            NULL AS bankAccountNoNew,
	            '' AS payVendorId

	        FROM nrlm_shg_details sd

	        WHERE sd.shg_code = :shgCode

	        ORDER BY sd.record_id

	        LIMIT 1
	        """, nativeQuery = true)
	NrlmShgMasterProjection findShgMasterByCode(
	        @Param("shgCode") String shgCode
	);
	
	@Query(value = """
	        SELECT DISTINCT
	            m.member_record_id AS memberRecordId,
	            m.shg_code AS shgCode,
	            sd.guid AS guid,
	            m.member_code AS memberCode,
	            m.member_name AS memberName,
	            m.father_husband AS fatherHusband,
	            m.gender AS gender,
	            m.social_category AS socialCategory,
	            m.religion AS religion,

	            COALESCE(des.designation, 'Member') AS designation,

	            m.dob AS dob,
	            nsmp.phone_no AS phoneNo,

	            mb.bank_code AS bankCode,
	            bm.Bank_Name AS bankName,
	            bbd.Branch_Name AS branchName,
	            mb.bank_branch_code AS bankBranchCode,
	            mb.ifsc_code AS ifscCode,
	            mb.account_no AS accountNo,

	            m.joining_date AS joiningDate,
	            m.education AS education,

	            CASE
	                WHEN m.aadhar_verified = 1 THEN 'Y'
	                ELSE 'N'
	            END AS isAdhar,

	            ma.district_id AS districtId,
	            ma.block_id AS blockId,

	            COALESCE(
	                CONCAT_WS(
	                    ',',
	                    ma.address_line1,
	                    ma.village_name,
	                    ma.panchayat_name,
	                    ma.block_name,
	                    ma.district_name
	                ),
	                ''
	            ) AS fullAddress,

	            0 AS flag

	        FROM nrlm_shg_members m

	        LEFT JOIN nrlm_shg_details sd
	            ON sd.shg_code = m.shg_code

	        LEFT JOIN (
	            SELECT
	                shg_code,
	                member_code,
	                MAX(phone_no) AS phone_no
	            FROM nrlm_shg_member_phones
	            WHERE shg_code = :shgCode
	            GROUP BY shg_code, member_code
	        ) nsmp
	            ON nsmp.shg_code = m.shg_code
	           AND nsmp.member_code = m.member_code

	        LEFT JOIN (
	            SELECT
	                shg_code,
	                member_code,
	                MAX(ifsc_code) AS ifsc_code,
	                MAX(bank_code) AS bank_code,
	                MAX(bank_branch_code) AS bank_branch_code,
	                MAX(account_no) AS account_no
	            FROM nrlm_shg_member_banks
	            WHERE is_default_account = 1
	              AND shg_code = :shgCode
	            GROUP BY shg_code, member_code
	        ) mb
	            ON mb.shg_code = m.shg_code
	           AND mb.member_code = m.member_code

	        LEFT JOIN data_srlm_bank_branch_details bbd
	            ON bbd.IFSC_Code = mb.ifsc_code

	        LEFT JOIN data_srlm_bank_master bm
	            ON bm.Bank_Code = bbd.Bank_Code

	        LEFT JOIN (
	            SELECT
	                shg_code,
	                member_code,
	                MAX(district_id) AS district_id,
	                MAX(block_id) AS block_id,
	                MAX(address_line1) AS address_line1,
	                MAX(address_line2) AS address_line2,
	                MAX(village_name) AS village_name,
	                MAX(panchayat_name) AS panchayat_name,
	                MAX(block_name) AS block_name,
	                MAX(district_name) AS district_name
	            FROM nrlm_shg_member_addresses
	            WHERE shg_code = :shgCode
	            GROUP BY shg_code, member_code
	        ) ma
	            ON ma.shg_code = m.shg_code
	           AND ma.member_code = m.member_code

	        LEFT JOIN (
	            SELECT
	                shg_code,
	                member_code,
	                MAX(designation) AS designation
	            FROM nrlm_shg_member_designations
	            WHERE shg_code = :shgCode
	            GROUP BY shg_code, member_code
	        ) des
	            ON des.shg_code = m.shg_code
	           AND des.member_code = m.member_code

	        WHERE m.shg_code = :shgCode

	        ORDER BY m.member_record_id
	        """, nativeQuery = true)
	List<NrlmShgMemberProjection> findMembersByShgCode(
	        @Param("shgCode") String shgCode
	);
	
		/*
		 * @Query(value = """ SELECT DISTINCT m.member_record_id AS memberRecordId,
		 * m.shg_code AS shgCode, sd.guid AS guid, m.member_code AS memberCode,
		 * m.member_name AS memberName, m.father_husband AS fatherHusband, m.gender AS
		 * gender, m.social_category AS socialCategory, m.religion AS religion,
		 * COALESCE(des.designation, 'Member') AS designation, m.dob AS dob,
		 * mb.bank_code AS bankCode, (SELECT dsbm.Bank_Name FROM data_srlm_bank_master
		 * dsbm WHERE dsbm.Bank_Code = bbd.Bank_Code) AS bankName, bbd.Branch_Name AS
		 * branchName, mb.bank_branch_code AS bankBranchCode, mb.ifsc_code AS ifscCode,
		 * mb.account_no AS accountNo, m.joining_date AS joiningDate, m.education AS
		 * education, CASE WHEN m.aadhar_verified = 1 THEN 'Y' ELSE 'N' END AS isAdhar,
		 * ma.district_id AS districtId, ma.block_id AS blockId, 0 AS flag FROM
		 * nrlm_shg_members m LEFT JOIN nrlm_shg_details sd ON sd.shg_code = m.shg_code
		 * LEFT JOIN ( SELECT shg_code, member_code, ifsc_code, bank_code,
		 * bank_branch_code, account_no FROM nrlm_shg_member_banks WHERE
		 * is_default_account = 1 ) mb ON mb.shg_code = m.shg_code AND mb.member_code =
		 * m.member_code LEFT JOIN data_srlm_bank_branch_details bbd ON mb.ifsc_code =
		 * bbd.ifsc_code LEFT JOIN ( SELECT shg_code, member_code, MAX(district_id) AS
		 * district_id, MAX(block_id) AS block_id FROM nrlm_shg_member_addresses GROUP
		 * BY shg_code, member_code ) ma ON ma.shg_code = m.shg_code AND ma.member_code
		 * = m.member_code LEFT JOIN ( SELECT shg_code, member_code, MAX(designation) AS
		 * designation FROM nrlm_shg_member_designations GROUP BY shg_code, member_code
		 * ) des ON des.shg_code = m.shg_code AND des.member_code = m.member_code WHERE
		 * m.shg_code = :shgCode ORDER BY m.member_record_id """, nativeQuery = true)
		 * List<NrlmShgMemberProjection> findMembersByShgCode(@Param("shgCode") String
		 * shgCode);
		 */

		
}