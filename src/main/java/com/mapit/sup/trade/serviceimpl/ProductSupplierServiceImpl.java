package com.mapit.sup.trade.serviceimpl;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.mapit.sup.bean.DemographyBean;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.custom.CommonData;
import com.mapit.sup.dao.CommonDAO;
import com.mapit.sup.entity.SrlmSHG;
import com.mapit.sup.repository.SrlmSHGRepository;
import com.mapit.sup.trade.bean.CategoryWiseProductBean;
import com.mapit.sup.trade.bean.ProductMasterBean;
import com.mapit.sup.trade.bean.UnitBean;
import com.mapit.sup.trade.dto.ProductCatlogReportDTO;
import com.mapit.sup.trade.dto.SHGProductDetailDTO;
import com.mapit.sup.trade.dto.shgUserReportDTO;
import com.mapit.sup.trade.entity.Category;
import com.mapit.sup.trade.entity.ProductMaster;
import com.mapit.sup.trade.entity.ProductSupplierAttribute;
import com.mapit.sup.trade.entity.ProductSupplierMapping;
import com.mapit.sup.trade.entity.Unit;
import com.mapit.sup.trade.repository.ProductMasterRepository;
import com.mapit.sup.trade.repository.ProductSupplierAttributeRepository;
import com.mapit.sup.trade.repository.SupplierProductMappingRepository;
import com.mapit.sup.trade.repository.UnitRepository;
import com.mapit.sup.trade.service.ProductSupplierService;
import com.mapit.sup.util.SUPUtil;

import jakarta.servlet.http.HttpServletRequest;

@Service
public class ProductSupplierServiceImpl implements ProductSupplierService {

	public static final Logger logger = LoggerFactory.getLogger(ProductSupplierServiceImpl.class);
	@Value("${url.Image}")
	private String imageUrl;
	@Autowired
	CommonDAO commonDAO;

	@Autowired
	private ProductMasterRepository productMasterRepository;

	@Autowired
	private SupplierProductMappingRepository supplierProductRepository;

	@Autowired
	private ProductSupplierAttributeRepository productSupplierAttributeRepository;

	@Autowired
	private ModelMapper modelMapper;

	@Autowired
	private UnitRepository unitRepository;

	@Autowired
	private SrlmSHGRepository srlmSHGRepository;

	@Override
	public CategoryWiseProductBean fetchSupplierProduct(Long productId, HttpServletRequest request) {
		try {
			CategoryWiseProductBean cwp = new CategoryWiseProductBean();
			Optional<ProductSupplierMapping> o = supplierProductRepository.findById(productId);
			ProductSupplierMapping sm = null;
			if (o.isPresent()) {
				sm = o.get();
			}

			SrlmSHG srlmSHG = srlmSHGRepository.findByShgGroupCode(sm.getSupplierId().toString());
			if (srlmSHG != null) {
				cwp.setShgCode(srlmSHG.getShgGroupCode());
				cwp.setName(srlmSHG.getGroupName());

				if (sm.getNotificationMobileNo() != null && !StringUtils.isEmpty(sm.getNotificationMobileNo())) {
					cwp.setMobile(sm.getNotificationMobileNo());
				} else {
					cwp.setMobile(srlmSHG.getNewMobileNo() != null ? srlmSHG.getNewMobileNo() : srlmSHG.getMobileNo());
				}

				// cwp.setMobile(srlmSHG.getMobileNo()!=null?srlmSHG.getMobileNo():srlmSHG.getNewMobileNo());
				DemographyBean blockDemo = CommonData.getInstance().demography.get(srlmSHG.getBlockDemographyId());
				DemographyBean districtDemo = CommonData.getInstance().demography
						.get(srlmSHG.getDistrictDemographyId());
				cwp.setLocation(blockDemo.getDemoGraphyNameEnglish().concat(", ")
						.concat(districtDemo.getDemoGraphyNameEnglish()));

			}
			cwp.setProductMasterBean(modelMapper.map(sm.getProductMaster(), ProductMasterBean.class));
			cwp.setUnitBean(modelMapper.map(unitRepository.findById(sm.getUnit().getId()).get(), UnitBean.class));

			List<ProductSupplierAttribute> attibutes = productSupplierAttributeRepository
					.findByProductSupplierMapping(sm);
			Map<String, String> map = new HashMap<String, String>();
			attibutes.forEach(att -> {
				map.put(att.getAttributeName(), att.getAttributeValue());
			});
			cwp.setId(sm.getId());
			cwp.setAttributes(map);
			cwp.setPrice(sm.getPriceMSP());
			cwp.setDescription(sm.getDescription());
			// cwp.setIsNewArrival(sm.getIsNewArrival());
			Date newDate = new Date();
			if (sm.getIsNewArrival() != null && sm.getFromDate() != null && sm.getToDate() != null) {
				if (sm.getFromDate().before(newDate) && sm.getToDate().after(newDate)) {
					cwp.setIsNewArrival(sm.getIsNewArrival());
				}
			}

			String baseUrl = null;
			try {
				baseUrl = getURLBase(request) + "/mpmart/downloadImg" + "/" + sm.getId();
			} catch (MalformedURLException e) {
				logger.error("Error in prepraring base URL {}", e);
			}
			if (sm.getImage1() != null) {
				cwp.setImage1(baseUrl + "/1");
			}
			if (sm.getImage2() != null) {
				cwp.setImage2(baseUrl + "/2");
			}
			if (sm.getImage3() != null) {
				cwp.setImage3(baseUrl + "/3");
			}
			if (sm.getImage4() != null) {
				cwp.setImage4(baseUrl + "/4");
			}
			if (sm.getImage5() != null) {
				cwp.setImage5(baseUrl + "/5");
			}
			return cwp;
		} catch (Exception e) {
			logger.error("Error in getting SHG products {}", e);
			return null;
		}
	}

	@Override
	public List<SHGProductDetailDTO> fetchSupplierProductsDetailed(int minLimit, int maxLimit, Pageable pageable,
			Map<String, String> requestMap, HttpServletRequest request) {

		try {

			String compQuery = " WHERE pms.status=7 ";

			// ---------------- SEARCH FILTER ----------------

			String searchBoxVal = requestMap.get("searchBoxVal");

			if (searchBoxVal != null && !searchBoxVal.trim().isEmpty()) {

				String s = searchBoxVal.trim();

				compQuery += " AND ( " + " LOWER(pms.keywords) LIKE LOWER('%" + s + "%') "
						+ " OR LOWER(pms.description) LIKE LOWER('%" + s + "%') "
						+ " OR LOWER(pm.product_name) LIKE LOWER('%" + s + "%') "
						+ " OR LOWER(shg.group_name) LIKE LOWER('%" + s + "%') "
						+ " OR LOWER(shg.shg_group_code) LIKE LOWER('%" + s + "%') "
						+ " OR COALESCE(shg.new_mobile_no, shg.mobile_no) LIKE '%" + s + "%' " + ") ";
			}

			// ---------------- CATEGORY FILTER ----------------

			String categoryCsv = requestMap.get("categoryCsv");

			if (categoryCsv != null && !categoryCsv.trim().isEmpty()) {

				String[] parts = categoryCsv.split(",");

				StringBuilder inBuilder = new StringBuilder();

				for (String part : parts) {

					if (part != null) {

						String trimmed = part.trim();

						// Allow only numeric category IDs
						if (trimmed.matches("\\d+")) {

							if (inBuilder.length() > 0) {
								inBuilder.append(",");
							}

							inBuilder.append(trimmed);
						}
					}
				}

				if (inBuilder.length() > 0) {

					compQuery += " AND pm.category_id IN (" + inBuilder.toString() + ") ";
				}

			} else {

				// Backward compatibility
				String category = requestMap.get("category");

				if (category != null && category.trim().matches("\\d+")) {

					compQuery += " AND pm.category_id = " + category.trim();
				}
			}

			// ---------------- SHG FILTER ----------------

			String shg = requestMap.get("shg");

			if (shg != null && !shg.trim().isEmpty()) {

				String s = shg.trim();

				if (s.matches("\\d+")) {

					compQuery += " AND pms.supplier_id = '" + s + "' ";
				}
			}

			// ---------------- DISTRICT FILTER ----------------

			String district = requestMap.get("district");

			if (district != null && !district.trim().isEmpty()) {

				String districtId = district.trim();

				if (districtId.matches("\\d+")) {

					compQuery += " AND pms.supplier_id IN ( " + " SELECT shg_group_code FROM srlm_shg_master "
							+ " WHERE district_demography_id = " + districtId + " ) ";
				}
			}

			// ---------------- MAIN SQL QUERY ----------------

			String sql =

					"SELECT " +

							" pm.product_name AS product_name, " +

							" pm.hindi_name AS product_hindi_name, " +

							// PARENT CATEGORY ID
							" CASE " + "   WHEN child_category.parent_id IS NULL "
							+ "        OR child_category.parent_id = 0 " + "   THEN child_category.id "
							+ "   ELSE child_category.parent_id " + " END AS category_id, " +

							// SUBCATEGORY ID
							" CASE " + "   WHEN child_category.parent_id IS NULL "
							+ "        OR child_category.parent_id = 0 " + "   THEN NULL "
							+ "   ELSE child_category.id " + " END AS sub_category_id, " +

							// PARENT CATEGORY NAME
							" CASE " + "   WHEN child_category.parent_id IS NULL "
							+ "        OR child_category.parent_id = 0 " + "   THEN child_category.name "
							+ "   ELSE COALESCE(parent_category.name, child_category.name) " + " END AS category_name, "
							+

							// PARENT CATEGORY HINDI NAME
							" CASE " + "   WHEN child_category.parent_id IS NULL "
							+ "        OR child_category.parent_id = 0 " + "   THEN child_category.name_hindi "
							+ "   ELSE COALESCE(parent_category.name_hindi, child_category.name_hindi) "
							+ " END AS category_hindi_name, " +

							// SUBCATEGORY NAME
							" CASE " + "   WHEN child_category.parent_id IS NULL "
							+ "        OR child_category.parent_id = 0 " + "   THEN NULL "
							+ "   ELSE child_category.name " + " END AS sub_category_name, " +

							" unit.name AS unit_name, " +

							" pms.description AS description, " +

							" pms.image1 AS image1, " + " pms.image2 AS image2, " + " pms.image3 AS image3, "
							+ " pms.image4 AS image4, " + " pms.image5 AS image5, " +

							" pms.uom_id AS uom_id, " +

							" pms.price_mrp AS product_mrp, " + " pms.price_msp AS product_msp, "
							+ " pms.qunatity AS quantity, " +

							" pm.id AS product_master_id, " + " pms.id AS pms_id, " +

							" pms.from_date AS fromDate, " + " pms.to_date AS toDate, "
							+ " pms.is_new_arrival AS newArrival, " +

							" shg.shg_group_code AS shg_group_code, " + " shg.group_name AS shg_name, " +

							" COALESCE(shg.new_mobile_no, shg.mobile_no) AS shg_mobile, " +

							" shg.state_demography_id AS state_demography_id, "
							+ " shg.district_demography_id AS district_demography_id, "
							+ " shg.block_demography_id AS block_demography_id, "
							+ " shg.localbody_demography_id AS localbody_demography_id, " +

							" shg.bank_account_no AS bank_account_no, " + " shg.district_name AS district_name, "
							+ " shg.block_name AS block_name " +

							" FROM trade_product_master pm " +

							" LEFT JOIN trade_product_supplier_mapping pms " + " ON pms.product_master_id = pm.id " +

							" LEFT JOIN trade_mst_unit unit " + " ON unit.id = pms.uom_id " +

							// Assigned category (child or root)
							" LEFT JOIN trade_category child_category " + " ON child_category.id = pm.category_id " +

							// Parent category
							" LEFT JOIN trade_category parent_category "
							+ " ON parent_category.id = child_category.parent_id " +

							" LEFT JOIN srlm_shg_master shg " + " ON shg.shg_group_code = pms.supplier_id " +

							compQuery +

							" ORDER BY pms.modified_date DESC " +

							" LIMIT " + minLimit + "," + maxLimit;

			// ---------------- COLUMN MAPPING ----------------

			String columns =

					"product_name,product_hindi_name," + "category_id,sub_category_id,"
							+ "category_name,category_hindi_name,sub_category_name," +

							"unit_name,uom_id,description," +

							"image1,image2,image3,image4,image5," +

							"product_mrp,product_msp,quantity," +

							"product_master_id,pms_id," +

							"fromDate,toDate,newArrival," +

							"shg_group_code,shg_name,shg_mobile," +

							"state_demography_id,district_demography_id,"
							+ "block_demography_id,localbody_demography_id," +

							"bank_account_no,district_name,block_name";

			List<Map<String, String>> rows = commonDAO.getTableDataBySqlAndColumnNames(sql, columns);

			// ---------------- DTO MAPPING ----------------

			List<SHGProductDetailDTO> out = new ArrayList<SHGProductDetailDTO>();

			if (rows != null) {

				for (Map<String, String> m : rows) {

					SHGProductDetailDTO d = new SHGProductDetailDTO();

					d.setProductMasterId(toLong(m.get("product_master_id")));

					d.setPmsId(toLong(m.get("pms_id")));

					d.setProductName(nz(m.get("product_name")));

					d.setProductNameHindi(nz(m.get("product_hindi_name")));

					// CATEGORY DETAILS
					d.setCategoryId(toLong(m.get("category_id")));

					d.setSubCategoryId(toLong(m.get("sub_category_id")));

					d.setCategoryName(nz(m.get("category_name")));

					d.setCategoryNameHindi(nz(m.get("category_hindi_name")));

					d.setSubCategoryName(nz(m.get("sub_category_name")));

					d.setUnitName(nz(m.get("unit_name")));

					d.setDescription(nz(m.get("description")));

					// IMAGES
					String image1 = nz(m.get("image1"));
					String image2 = nz(m.get("image2"));
					String image3 = nz(m.get("image3"));
					String image4 = nz(m.get("image4"));
					String image5 = nz(m.get("image5"));

					d.setImage1(makeImageUrl(image1));
					d.setImage2(makeImageUrl(image2));
					d.setImage3(makeImageUrl(image3));
					d.setImage4(makeImageUrl(image4));
					d.setImage5(makeImageUrl(image5));

					// PRICE AND QUANTITY
					d.setPriceMRP(toDouble(m.get("product_mrp")));
					d.setPriceMSP(toDouble(m.get("product_msp")));
					d.setQuantity(toDouble(m.get("quantity")));

					d.setFromDateStr(nz(m.get("fromDate")));
					d.setToDateStr(nz(m.get("toDate")));

					d.setNewArrivalFlag(nz(m.get("newArrival")));

					d.setUomId(toLong(m.get("uom_id")));

					// SHG DETAILS
					d.setShgGroupCode(nz(m.get("shg_group_code")));
					d.setGroupName(nz(m.get("shg_name")));
					d.setMobileNo(nz(m.get("shg_mobile")));

					d.setStateDemographyId(toLong(m.get("state_demography_id")));
					d.setDistrictDemographyId(toLong(m.get("district_demography_id")));
					d.setBlockDemographyId(toLong(m.get("block_demography_id")));
					d.setLocalbodyDemographyId(toLong(m.get("localbody_demography_id")));

					d.setBankAccountNo(nz(m.get("bank_account_no")));
					d.setDistrictName(nz(m.get("district_name")));
					d.setBlockName(nz(m.get("block_name")));

					out.add(d);
				}
			}

			return out;

		} catch (Exception e) {

			logger.error("Error in fetchSupplierProductsDetailed", e);

			return java.util.Collections.emptyList();
		}
	}

	// helper method
	private String makeImageUrl(String filename) {
		if (filename == null || filename.trim().isEmpty())
			return null;
		return "/product-images/" + filename;
	}

//	//new
	@Override
	public int fetchSupplierProductsDetailedCount(int minLimit, int maxLimit, Pageable pageable,
			Map<String, String> requestMap, HttpServletRequest request) {

		try {

			String compQuery = " WHERE pms.status=7 ";

			// ---------------- SEARCH FILTER ----------------

			String searchBoxVal = requestMap.get("searchBoxVal");

			if (searchBoxVal != null && !searchBoxVal.trim().isEmpty()) {

				String s = searchBoxVal.trim();

				compQuery += " AND ( " + " LOWER(pms.keywords) LIKE LOWER('%" + s + "%') "
						+ " OR LOWER(pms.description) LIKE LOWER('%" + s + "%') "
						+ " OR LOWER(pm.product_name) LIKE LOWER('%" + s + "%') "
						+ " OR LOWER(shg.group_name) LIKE LOWER('%" + s + "%') "
						+ " OR LOWER(shg.shg_group_code) LIKE LOWER('%" + s + "%') "
						+ " OR COALESCE(shg.new_mobile_no, shg.mobile_no) LIKE '%" + s + "%' " + ") ";
			}

			// ---------------- CATEGORY FILTER ----------------

			String categoryCsv = requestMap.get("categoryCsv");

			if (categoryCsv != null && !categoryCsv.trim().isEmpty()) {

				String[] parts = categoryCsv.split(",");

				StringBuilder inBuilder = new StringBuilder();

				for (String part : parts) {

					if (part != null) {

						String trimmed = part.trim();

						if (trimmed.matches("\\d+")) {

							if (inBuilder.length() > 0) {
								inBuilder.append(",");
							}

							inBuilder.append(trimmed);
						}
					}
				}

				if (inBuilder.length() > 0) {

					compQuery += " AND pm.category_id IN (" + inBuilder.toString() + ") ";
				}

			} else {

				// Backward compatibility
				String category = requestMap.get("category");

				if (category != null && category.trim().matches("\\d+")) {

					compQuery += " AND pm.category_id = " + category.trim();
				}
			}

			// ---------------- DISTRICT FILTER ----------------

			String district = requestMap.get("district");

			if (district != null && !district.trim().isEmpty()) {

				String districtId = district.trim();

				if (districtId.matches("\\d+")) {

					compQuery += " AND pms.supplier_id IN ( " + " SELECT shg_group_code FROM srlm_shg_master "
							+ " WHERE district_demography_id = " + districtId + " ) ";
				}
			}

			// ---------------- SHG FILTER ----------------

			String shg = requestMap.get("shg");

			if (shg != null && !shg.trim().isEmpty()) {

				String s = shg.trim();

				if (s.matches("\\d+")) {

					compQuery += " AND pms.supplier_id = '" + s + "' ";
				}
			}

			// ---------------- COUNT QUERY ----------------

			String countSql =

					"SELECT COUNT(*) AS cnt " +

							" FROM trade_product_master pm " +

							" LEFT JOIN trade_product_supplier_mapping pms " + " ON pms.product_master_id = pm.id " +

							" LEFT JOIN srlm_shg_master shg " + " ON shg.shg_group_code = pms.supplier_id " +

							compQuery;

			List<Map<String, String>> rs = commonDAO.getTableDataBySqlAndColumnNames(countSql, "cnt");

			if (rs != null && !rs.isEmpty()) {

				String value = rs.get(0).get("cnt");

				if (value != null && !value.trim().isEmpty()) {

					return Integer.parseInt(value.trim());
				}
			}

			return 0;

		} catch (Exception e) {

			logger.error("Error in fetchSupplierProductsDetailedCount", e);

			return 0;
		}
	}

	private static String nz(String s) {
		return (s == null) ? "" : s;
	}

	private static Long toLong(String s) {
		try {
			return (s == null || s.trim().isEmpty()) ? null : Long.valueOf(s.trim());
		} catch (Exception ex) {
			return null;
		}
	}

	private static Double toDouble(String s) {
		try {
			return (s == null || s.trim().isEmpty()) ? null : Double.valueOf(s.trim());
		} catch (Exception ex) {
			return null;
		}
	}

	/*
	 * @Override public List<SHGProductDetailDTO> fetchSupplierProductsDetailed( int
	 * minLimit, int maxLimit, Pageable pageable, Map<String, String> requestMap,
	 * HttpServletRequest request) {
	 * 
	 * try { // --- Filters compose --- String compQuery = " WHERE pms.status = 2 ";
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal"); if (searchBoxVal !=
	 * null && !searchBoxVal.trim().isEmpty()) { String s = searchBoxVal.trim();
	 * compQuery += " AND (pms.keywords LIKE '%" + s + "%' " +
	 * "  OR pms.description LIKE '%" + s + "%' " + "  OR pm.product_name LIKE '%" +
	 * s + "%') "; }
	 * 
	 * String category = requestMap.get("category"); if (category != null &&
	 * !category.trim().isEmpty()) { compQuery += " AND pm.category_id = " +
	 * category.trim(); }
	 * 
	 * String shg = requestMap.get("shg"); if (shg != null && !shg.trim().isEmpty())
	 * { // supplier_id = shg_group_code compQuery += " AND pms.supplier_id = '" +
	 * shg.trim() + "' "; }
	 * 
	 * String district = requestMap.get("district"); if (district != null &&
	 * !district.trim().isEmpty()) { compQuery += " AND pms.supplier_id IN ( " +
	 * "   SELECT shg_group_code FROM srlm_shg_master " +
	 * "   WHERE district_demography_id = " + district.trim() + " ) "; }
	 * 
	 * // --- SQL (ALIAS EXACT MATCH) --- String sql = "SELECT " +
	 * " pm.product_name               AS product_name, " +
	 * " pm.hindi_name                 AS product_hindi_name, " +
	 * " category.name                 AS category_name, " +
	 * " category.name_hindi           AS category_hindi_name, " +
	 * " unit.name                     AS unit_name, " +
	 * " pms.description               AS description, " +
	 * " pms.image1                    AS image1, " +
	 * " pms.image2                    AS image2, " +
	 * " pms.price_mrp                 AS product_mrp, " +
	 * " pms.price_msp                 AS product_msp, " +
	 * " pms.qunatity                  AS quantity, " +
	 * " pm.id                         AS product_master_id, " +
	 * " pms.id                        AS pms_id, " +
	 * " pms.from_date                 AS fromDate, " +
	 * " pms.to_date                   AS toDate, " +
	 * " pms.is_new_arrival            AS newArrival, " +
	 * " shg.shg_group_code            AS shg_group_code, " +
	 * " shg.group_name                AS shg_name, " +
	 * " COALESCE(shg.new_mobile_no, shg.mobile_no) AS shg_mobile, " +
	 * " shg.state_demography_id       AS state_demography_id, " +
	 * " shg.district_demography_id    AS district_demography_id, " +
	 * " shg.block_demography_id       AS block_demography_id, " +
	 * " shg.localbody_demography_id   AS localbody_demography_id, " +
	 * " shg.bank_account_no           AS bank_account_no, " +
	 * " shg.district_name             AS district_name, " +
	 * " shg.block_name                AS block_name " +
	 * "FROM trade_product_master pm " +
	 * " LEFT JOIN trade_product_supplier_mapping pms ON pms.product_master_id = pm.id "
	 * + " LEFT JOIN trade_mst_unit unit               ON unit.id = pms.uom_id " +
	 * " LEFT JOIN trade_category category           ON category.id = pm.category_id "
	 * +
	 * " LEFT JOIN srlm_shg_master shg               ON shg.shg_group_code = pms.supplier_id "
	 * + compQuery + " ORDER BY pm.id DESC " + " LIMIT " + minLimit + "," +
	 * maxLimit;
	 * 
	 * // ALIAS list EXACT order & names (no extra spaces, no duplicates) String
	 * columns =
	 * "product_name,product_hindi_name,category_name,category_hindi_name," +
	 * "unit_name,description,image1,image2,product_mrp,product_msp,quantity," +
	 * "product_master_id,pms_id,fromDate,toDate,newArrival," +
	 * "shg_group_code,shg_name,shg_mobile,state_demography_id," +
	 * "district_demography_id,block_demography_id,localbody_demography_id," +
	 * "bank_account_no,district_name,block_name";
	 * 
	 * List<Map<String, String>> rows =
	 * commonDAO.getTableDataBySqlAndColumnNames(sql, columns);
	 * 
	 * List<SHGProductDetailDTO> out = new ArrayList<SHGProductDetailDTO>(); if
	 * (rows != null) { for (Map<String, String> m : rows) { SHGProductDetailDTO d =
	 * new SHGProductDetailDTO();
	 * 
	 * d.setProductMasterId(toLong(m.get("product_master_id")));
	 * d.setPmsId(toLong(m.get("pms_id")));
	 * d.setProductName(nz(m.get("product_name")));
	 * d.setProductNameHindi(nz(m.get("product_hindi_name")));
	 * d.setCategoryName(nz(m.get("category_name")));
	 * d.setCategoryNameHindi(nz(m.get("category_hindi_name")));
	 * d.setUnitName(nz(m.get("unit_name")));
	 * d.setDescription(nz(m.get("description"))); d.setImage1(nz(m.get("image1")));
	 * d.setImage2(nz(m.get("image2")));
	 * d.setPriceMRP(toDouble(m.get("product_mrp")));
	 * d.setPriceMSP(toDouble(m.get("product_msp")));
	 * d.setQuantity(toDouble(m.get("quantity")));
	 * d.setFromDateStr(nz(m.get("fromDate"))); d.setToDateStr(nz(m.get("toDate")));
	 * d.setNewArrivalFlag(nz(m.get("newArrival")));
	 * 
	 * d.setShgGroupCode(nz(m.get("shg_group_code")));
	 * d.setGroupName(nz(m.get("shg_name")));
	 * d.setMobileNo(nz(m.get("shg_mobile")));
	 * d.setStateDemographyId(toLong(m.get("state_demography_id")));
	 * d.setDistrictDemographyId(toLong(m.get("district_demography_id")));
	 * d.setBlockDemographyId(toLong(m.get("block_demography_id")));
	 * d.setLocalbodyDemographyId(toLong(m.get("localbody_demography_id")));
	 * d.setBankAccountNo(nz(m.get("bank_account_no")));
	 * d.setDistrictName(nz(m.get("district_name")));
	 * d.setBlockName(nz(m.get("block_name")));
	 * 
	 * out.add(d); } } return out;
	 * 
	 * } catch (Exception e) {
	 * logger.error("Error in fetchSupplierProductsDetailed", e); return
	 * java.util.Collections.emptyList(); } }
	 * 
	 * // helpers private static String nz(String s) { return (s == null) ? "" : s;
	 * } private static Long toLong(String s) { try { return (s == null ||
	 * s.trim().isEmpty()) ? null : Long.valueOf(s.trim()); } catch (Exception ex) {
	 * return null; } } private static Double toDouble(String s) { try { return (s
	 * == null || s.trim().isEmpty()) ? null : Double.valueOf(s.trim()); } catch
	 * (Exception ex) { return null; } }
	 */

	/*
	 * @Override public int fetchSupplierProductsDetailedCount( int minLimit, int
	 * maxLimit, Pageable pageable, Map<String, String> requestMap,
	 * HttpServletRequest request) {
	 * 
	 * try { String compQuery = " WHERE pms.status = 2 ";
	 * 
	 * String searchBoxVal = requestMap.get("searchBoxVal"); if (searchBoxVal !=
	 * null && !searchBoxVal.trim().isEmpty()) { String s = searchBoxVal.trim();
	 * compQuery += " AND (pms.keywords LIKE '%" + s + "%' " +
	 * "  OR pms.description LIKE '%" + s + "%' " + "  OR pm.product_name LIKE '%" +
	 * s + "%') "; }
	 * 
	 * String category = requestMap.get("category"); if (category != null &&
	 * !category.trim().isEmpty()) { compQuery += " AND pm.category_id = " +
	 * category.trim(); }
	 * 
	 * String shg = requestMap.get("shg"); if (shg != null && !shg.trim().isEmpty())
	 * { compQuery += " AND pms.supplier_id = '" + shg.trim() + "' "; }
	 * 
	 * String district = requestMap.get("district"); if (district != null &&
	 * !district.trim().isEmpty()) { compQuery += " AND pms.supplier_id IN ( " +
	 * "   SELECT shg_group_code FROM srlm_shg_master " +
	 * "   WHERE district_demography_id = " + district.trim() + " ) "; }
	 * 
	 * String countSql = "SELECT COUNT(*) AS cnt " + "FROM trade_product_master pm "
	 * +
	 * " LEFT JOIN trade_product_supplier_mapping pms ON pms.product_master_id = pm.id "
	 * + " LEFT JOIN srlm_shg_master shg ON shg.shg_group_code = pms.supplier_id " +
	 * compQuery;
	 * 
	 * // IMPORTANT: columns string EXACT "cnt" (no spaces, no duplicates)
	 * List<Map<String, String>> rs =
	 * commonDAO.getTableDataBySqlAndColumnNames(countSql, "cnt");
	 * 
	 * if (rs != null && !rs.isEmpty()) { String v = rs.get(0).get("cnt"); if (v !=
	 * null && !v.trim().isEmpty()) { return Integer.parseInt(v.trim()); } } return
	 * 0;
	 * 
	 * } catch (Exception e) {
	 * logger.error("Error in fetchSupplierProductsDetailedCount", e); return 0; } }
	 */
	@Override
	public List<CategoryWiseProductBean> fetchSupplierProducts(int minLimit, int maxLimit, Pageable pageable,
			Map<String, String> requestMap, HttpServletRequest request) {
		try {

			int size = pageable.getPageSize();
			int page = pageable.getPageNumber();
			int offset = (page == 0) ? page : ((size * page) - 1);
			Long index = (long) (pageable.getPageNumber() * pageable.getPageSize());

			String compQuery = " WHERE pms.status=2 ";

			String searchBoxVal = requestMap.get("searchBoxVal");
			if (searchBoxVal != null && !searchBoxVal.equals("")) {
				compQuery += " AND( pms.keywords like  '%" + searchBoxVal.trim() + "%' OR pms.description like  '%"
						+ searchBoxVal.trim() + "%' OR pm.product_name like '%" + searchBoxVal.trim() + "%' ) ";
			}

			String category = requestMap.get("category");
			if (category != null && !category.equals("")) {
				compQuery += " AND pm.category_id= " + category;
			}

			String shg = requestMap.get("shg");
			if (shg != null && !shg.equals("")) {
				compQuery += " AND pms.supplier_id =" + shg;
			}
			String district = requestMap.get("district");
			if (district != null && !district.equals("")) {
				compQuery += " AND pms.supplier_id in (select shg_group_code from srlm_shg_master where district_demography_id=  "
						+ district + ")";
			}

			String sql = "SELECT pm.product_name as product_name,\r\n" + "unit.name as unit_name,\r\n"
					+ "category.name as category_name,\r\n" + "pm.hindi_name as product_hindi_name,\r\n"
					+ "pms.description as description," + "category.name_hindi as category_hindi_name,"
					+ "pms.image1 as image1,\r\n" + "pms.image2 as image2,\r\n" + "pms.price_mrp as product_mrp,\r\n"
					+ "pms.price_msp as product_msp,\r\n" + "pms.qunatity as quantity,\r\n"
					+ "pm.id as product_master_id,\r\n" + "pms.id as pms_id,\r\n" + "pms.from_date as fromDate,\r\n"
					+ "pms.to_date as toDate,\r\n" + "pms.is_new_arrival as newArrival\r\n"
					+ "FROM trade_product_master pm\r\n"
					+ "left join trade_product_supplier_mapping pms on pms.product_master_id= pm.id \r\n"
					+ "left join trade_mst_unit unit on unit.id=pms.uom_id\r\n"
					+ "left join trade_category category on category.id = pm.category_id " + compQuery
					+ " order by pm.id desc limit " + minLimit + "," + maxLimit;

			String columns = "description,pms_id,product_master_id,quantity,product_mrp,product_msp,image2,image1,category_name,unit_name,product_name,product_hindi_name,category_hindi_name,newArrival,fromDate,toDate";
			List<Map<String, String>> rcData = commonDAO.getTableDataBySqlAndColumnNames(sql, columns);

			List<CategoryWiseProductBean> list = new ArrayList<>();

			for (Map<String, String> map : rcData) {
				CategoryWiseProductBean psb = new CategoryWiseProductBean();
				ProductMasterBean pmb = new ProductMasterBean();
				pmb.setProductName(map.get("product_name").toString());
				if (map.get("product_master_id") != null && map.get("product_master_id") != "")
					pmb.setId(Long.parseLong(map.get("product_master_id").toString()));
				pmb.setProductNameHindi(map.get("product_hindi_name").toString());
				Category cat = new Category();
				cat.setCategoryName(map.get("category_name").toString());
				cat.setCategoryNameHindi(map.get("category_hindi_name").toString());

				pmb.setCategory(cat);
				Date newDate = new Date();
				if (map.get("newArrival") != null && map.get("fromDate") != "" && map.get("toDate") != "") {
					if (SUPUtil.convertStringToDate(map.get("fromDate"), "yyyy-MM-dd").before(newDate)
							&& SUPUtil.convertStringToDate(map.get("toDate"), "yyyy-MM-dd").after(newDate)) {

						pmb.setIsNewArrival(map.get("newArrival"));
					}
				}

				psb.setProductMasterBean(pmb);
				if (map.get("pms_id") != null && map.get("pms_id") != "")
					psb.setId(Long.parseLong(map.get("pms_id").toString()));
				UnitBean unit = new UnitBean();
				unit.setName(map.get("unit_name").toString());
				if (unit != null) {
					psb.setUnitBean(unit);
				}
				if (map.get("product_msp") != null && map.get("product_msp") != "")
					psb.setPrice(Double.parseDouble(map.get("product_msp").toString()));
				psb.setDescription(map.get("description").toString());
				String baseUrl = null;
				if (map.get("pms_id") != null && map.get("pms_id") != "") {
					try {
						baseUrl = getURLBase(request) + "/mpmart/downloadImg" + "/"
								+ Long.parseLong(map.get("pms_id").toString());
					} catch (MalformedURLException e) {
						logger.error("Error in prepraring base URL {}", e);
					}
					if (map.get("image1") != null && map.get("image1") != "") {
						psb.setImage1(baseUrl + "/1");
					}
					if (map.get("image2") != null && map.get("image2") != "") {
						psb.setImage2(baseUrl + "/2");
					}
				}
				list.add(psb);
			}

			return list;
		} catch (Exception e) {
			logger.error("Error in getting SHG products {}", e);
			return null;
		}
	}

	@Override
	public List<CategoryWiseProductBean> fetchSupplierProducts(Long categoryId, HttpServletRequest request) {
		try {
			List<ProductSupplierMapping> spList = new ArrayList<ProductSupplierMapping>();

			List<ProductMaster> productList = productMasterRepository
					.findByCategoryIdAndIsEnabledOrderByProductNameAsc(categoryId, Constants.STATUS_ACTIVE);

			for (ProductMaster productMaster : productList) {
				spList.addAll(supplierProductRepository.findByProductMasterAndStatus(productMaster,
						Constants.STATUS_PRODUCT_PUBLISHED));
			}
			List<CategoryWiseProductBean> list = new ArrayList<>();
			spList.forEach(data -> {

				CategoryWiseProductBean psb = new CategoryWiseProductBean();

				psb.setProductMasterBean(modelMapper.map(data.getProductMaster(), ProductMasterBean.class));

				List<ProductSupplierAttribute> attibutes = productSupplierAttributeRepository
						.findByProductSupplierMapping(data);
				Map<String, String> map = new HashMap<String, String>();
				if (attibutes != null && attibutes.size() > 0) {
					attibutes.forEach(att -> {
						map.put(att.getAttributeName(), att.getAttributeValue());
					});
					psb.setAttributes(map);
				}

				psb.setId(data.getId());
				Optional<Unit> unit = unitRepository.findById(data.getUnit().getId());
				if (unit.isPresent()) {
					psb.setUnitBean(modelMapper.map(unit.get(), UnitBean.class));
				}
				psb.setPrice(data.getPriceMSP());
				psb.setDescription(data.getDescription());
				String baseUrl = null;
				try {
					baseUrl = getURLBase(request) + "/mpmart/downloadImg" + "/" + data.getId();
				} catch (MalformedURLException e) {
					logger.error("Error in prepraring base URL {}", e);
				}
				if (data.getImage1() != null) {
					psb.setImage1(baseUrl + "/1");
				}
				if (data.getImage2() != null) {
					psb.setImage2(baseUrl + "/2");
				}
				if (data.getImage3() != null) {
					psb.setImage3(baseUrl + "/3");
				}
				if (data.getImage4() != null) {
					psb.setImage4(baseUrl + "/4");
				}
				if (data.getImage5() != null) {
					psb.setImage5(baseUrl + "/5");
				}
				list.add(psb);
			});
			return list;
		} catch (Exception e) {
			logger.error("Error in getting SHG products {}", e);
			return null;
		}
	}

	@Override
	public String getURLBase(HttpServletRequest request) throws MalformedURLException {
		URL requestURL = new URL(request.getRequestURL().toString());
		String port = requestURL.getPort() == -1 ? "" : ":" + requestURL.getPort();
		// return "http://shgjivika.mp.gov.in";
		return imageUrl;

	}

	@Override
	public List<CategoryWiseProductBean> getAllNewArrivalProduct(HttpServletRequest request) {
		try {

			String sql = "SELECT pm.product_name as product_name,\r\n" + "unit.name as unit_name,\r\n"
					+ "category.name as category_name,\r\n" + "pm.hindi_name as product_hindi_name,\r\n"
					+ "pms.description as description," + "category.name_hindi as category_hindi_name,"
					+ "pms.image1 as image1,\r\n" + "pms.image2 as image2,\r\n" + "pms.price_mrp as product_mrp,\r\n"
					+ "pms.price_msp as product_msp,\r\n" + "pms.qunatity as quantity,\r\n"
					+ "pm.id as product_master_id,\r\n" + "pms.id as pms_id,\r\n" + "pms.from_date as fromDate,\r\n"
					+ "pms.to_date as toDate,\r\n" + "pms.new_arrival_image as newArrivalImg,\r\n"
					+ "pms.is_new_arrival as newArrival\r\n" + "FROM trade_product_master pm\r\n"
					+ "left join trade_product_supplier_mapping pms on pms.product_master_id= pm.id \r\n"
					+ "left join trade_mst_unit unit on unit.id=pms.uom_id\r\n"
					+ "left join trade_category category on category.id = pm.category_id\r\n"
					+ "WHERE pms.status=2 AND pms.is_new_arrival = true AND pms.from_date <= now() AND pms.to_date >= now() \r\n"
					+ "order by pm.id desc ";

			String columns = "description,pms_id,product_master_id,quantity,product_mrp,product_msp,image2,image1,category_name,unit_name,product_name,product_hindi_name,category_hindi_name,newArrival,fromDate,toDate,newArrivalImg";
			List<Map<String, String>> rcData = commonDAO.getTableDataBySqlAndColumnNames(sql, columns);

			List<CategoryWiseProductBean> list = new ArrayList<>();

			for (Map<String, String> map : rcData) {
				CategoryWiseProductBean psb = new CategoryWiseProductBean();
				ProductMasterBean pmb = new ProductMasterBean();
				pmb.setProductName(map.get("product_name").toString());
				if (map.get("product_master_id") != null && map.get("product_master_id") != "")
					pmb.setId(Long.parseLong(map.get("product_master_id").toString()));
				pmb.setProductNameHindi(map.get("product_hindi_name").toString());
				Category cat = new Category();
				cat.setCategoryName(map.get("category_name").toString());
				cat.setCategoryNameHindi(map.get("category_hindi_name").toString());

				pmb.setCategory(cat);

				if (map.get("newArrival") != null) {

					pmb.setIsNewArrival(map.get("newArrival"));
				}

				psb.setProductMasterBean(pmb);

				if (map.get("pms_id") != null && map.get("pms_id") != "")
					psb.setId(Long.parseLong(map.get("pms_id").toString()));
				UnitBean unit = new UnitBean();
				unit.setName(map.get("unit_name").toString());
				if (unit != null) {
					psb.setUnitBean(unit);
				}
				if (map.get("product_msp") != null && map.get("product_msp") != "")
					psb.setPrice(Double.parseDouble(map.get("product_msp").toString()));
				psb.setDescription(map.get("description").toString());
				String baseUrl = null;
				if (map.get("pms_id") != null && map.get("pms_id") != "") {
					try {
						baseUrl = getURLBase(request) + "/mpmart/downloadImg" + "/"
								+ Long.parseLong(map.get("pms_id").toString());
					} catch (MalformedURLException e) {
						logger.error("Error in prepraring base URL {}", e);
					}
					if (map.get("image1") != null && map.get("image1") != "") {
						psb.setImage1(baseUrl + "/1");
					}
					if (map.get("image2") != null && map.get("image2") != "") {
						psb.setImage2(baseUrl + "/2");
					}
					if (map.get("newArrivalImg") != null && map.get("newArrivalImg") != "") {
						psb.setNewArrivalImg(baseUrl + "/NA");
					}
				}
				list.add(psb);
			}

			return list;
		} catch (Exception e) {
			logger.error("Error in getting SHG products {}", e);
			return null;
		}
	}

	@Override
	public int fetchSupplierProductsCount(int minLimit, int maxLimit, Pageable pageable, Map<String, String> requestMap,
			HttpServletRequest request) {
		try {
			int totalRecords = 0;
			int size = pageable.getPageSize();
			int page = pageable.getPageNumber();
			int offset = (page == 0) ? page : ((size * page) - 1);
			Long index = (long) (pageable.getPageNumber() * pageable.getPageSize());

			String compQuery = " WHERE pms.status=2 ";

			String searchBoxVal = requestMap.get("searchBoxVal");
			if (searchBoxVal != null && !searchBoxVal.equals("")) {
				compQuery += " AND( pms.keywords like  '%" + searchBoxVal.trim() + "%' OR pms.description like  '%"
						+ searchBoxVal.trim() + "%' OR pm.product_name like '%" + searchBoxVal.trim() + "%' ) ";
			}

			String category = requestMap.get("category");
			if (category != null && !category.equals("")) {
				compQuery += " AND pm.category_id= " + category;
			}

			String shg = requestMap.get("shg");
			if (shg != null && !shg.equals("")) {
				compQuery += " AND pms.supplier_id =" + shg;
			}
			String district = requestMap.get("district");
			if (district != null && !district.equals("")) {
				compQuery += " AND pms.supplier_id in (select shg_group_code from srlm_shg_master where district_demography_id=  "
						+ district + ")";
			}

			String sql = "SELECT count(*) AS totalRecords " + "FROM trade_product_master pm\r\n"
					+ "left join trade_product_supplier_mapping pms on pms.product_master_id= pm.id \r\n"
					+ "left join trade_mst_unit unit on unit.id=pms.uom_id\r\n"
					+ "left join trade_category category on category.id = pm.category_id " + compQuery
					+ " order by pm.id desc ";

			totalRecords = commonDAO.getCountTblDataWithSqlForUpdate(sql);

			return totalRecords;
		} catch (Exception e) {
			logger.error("Error in getting SHG products {}", e);
			return 0;
		}
	}

	@Override
	public List<shgUserReportDTO> fetchshgUserReportData(int minLimit, int maxLimit, Pageable pageable,
			Map<String, String> requestMap, HttpServletRequest request) {

		try {

			String compQuery = " WHERE A.shg_active = 'Y' ";

			// ---------------- SEARCH ----------------
			String searchBoxVal = requestMap.get("searchBoxVal");
			if (searchBoxVal != null && !searchBoxVal.trim().isEmpty()) {
				String s = searchBoxVal.trim();
				compQuery += " AND (SC.shg_group_name LIKE '%" + s + "%' " + "  OR SC.mobile_no LIKE '%" + s + "%' "
						+ "  OR SC.shg_group_code LIKE '%" + s + "%') ";
			}

			// ---------------- DISTRICT ----------------
			String district = requestMap.get("district");
			if (district != null && !district.trim().isEmpty()) {
				compQuery += " AND A.district_demography_id = " + district.trim() + " ";
			}

			// ---------------- BLOCK ----------------
			String block = requestMap.get("block");
			if (block != null && !block.trim().isEmpty()) {
				compQuery += " AND A.block_demography_id = " + block.trim() + " ";
			}

			// ---------------- DATE RANGE ----------------
			String fromDate = requestMap.get("fromDate");
			String toDate = requestMap.get("toDate");
			if (fromDate != null && toDate != null && !fromDate.isEmpty() && !toDate.isEmpty()) {

				compQuery += " AND SC.registration_date BETWEEN '" + fromDate.trim() + "' AND '" + toDate.trim() + "' ";
			}

			// ---------------- MAIN SQL ----------------
			String sql = "WITH order_summary AS ( " + "    SELECT o.seller_id, COUNT(*) AS total_orders_received, "
					+ "           SUM(o.total_amount) AS total_revenue, "
					+ "           MAX(o.warehouse_id) AS max_warehouse_id " + "    FROM tbl_orders o "
					+ "    WHERE o.order_status_id = 2 " + "    GROUP BY o.seller_id " + "), " +

					"product_summary AS ( " + "    SELECT tpsm.supplier_id, COUNT(*) AS total_products_published "
					+ "    FROM trade_product_supplier_mapping tpsm "
					+ "    JOIN trade_product_master pm ON pm.id = tpsm.product_master_id "
					+ "        AND pm.is_enabled = 'Active' " + "    GROUP BY tpsm.supplier_id " + "), " +

					"top_products AS ( " + "    SELECT t.seller_id, pm.product_name, t.total_sold, t.rn "
					+ "    FROM ( " + "        SELECT o.seller_id, oi.product_id, SUM(oi.quantity) AS total_sold, "
					+ "               ROW_NUMBER() OVER (PARTITION BY o.seller_id "
					+ "               ORDER BY SUM(oi.quantity) DESC) AS rn " + "        FROM tbl_orders o "
					+ "        JOIN tbl_order_items oi ON oi.order_id = o.order_id "
					+ "        WHERE o.order_status_id = 2 " + "        GROUP BY o.seller_id, oi.product_id "
					+ "    ) t " + "    JOIN trade_product_master pm ON pm.id = t.product_id " + "    WHERE t.rn <= 3 "
					+ ") " +

					"SELECT " + "    A.district_demography_id, A.district_name, "
					+ "    A.block_demography_id, A.block_name, "
					+ "    SC.state_id, SC.shg_group_code AS reg_shg_group_code, "
					+ "    SC.shg_group_name AS reg_shg_group_name, "
					+ "    SC.mobile_no AS reg_mobile_no, SC.alt_mobile_no, "
					+ "    SC.mobile_holder_name AS contact_person, "
					+ "    SC.registration_date, SC.is_approved_by_block, "
					+ "    SC.is_approved_by_district, SC.is_approved_by_state, "
					+ "    SC.approved_by_state_date AS on_boarding_date, " + "    SC.approved_by_state_user_id, " +

					"    COALESCE(ps.total_products_published, 0) AS total_products_published, "
					+ "    COALESCE(os.total_orders_received, 0) AS total_orders_received, " +

					"    (SELECT name FROM tbl_warehouse tw WHERE tw.id = os.max_warehouse_id) "
					+ "      AS warehouse_name, " +

					"    COALESCE(os.total_revenue, 0) AS total_revenue, " +

					"    (SELECT GROUP_CONCAT(tp.product_name ORDER BY tp.total_sold DESC SEPARATOR ', ') "
					+ "     FROM top_products tp WHERE tp.seller_id = A.shg_group_code) " + "      AS top_3_products " +

					"FROM srlm_shg_master A " + "INNER JOIN tbl_shg_registration_details SC "
					+ "        ON A.shg_group_code = SC.shg_group_code "
					+ "LEFT JOIN demography B ON B.demographyid = A.demographyid "
					+ "LEFT JOIN demography D ON D.demographyid = A.district_demography_id "
					+ "LEFT JOIN order_summary os ON os.seller_id = A.shg_group_code "
					+ "LEFT JOIN product_summary ps ON ps.supplier_id = A.shg_group_code " + compQuery
					+ " ORDER BY A.shg_group_code DESC " + " LIMIT " + minLimit + "," + maxLimit;

			// ---------------- COLUMN LIST ----------------
			String columns = "district_demography_id,district_name,block_demography_id,block_name,"
					+ "state_id,reg_shg_group_code,reg_shg_group_name,reg_mobile_no,alt_mobile_no,"
					+ "contact_person,registration_date,is_approved_by_block,is_approved_by_district,"
					+ "is_approved_by_state,on_boarding_date,approved_by_state_user_id,"
					+ "total_products_published,total_orders_received,warehouse_name,total_revenue,top_3_products";

			// ---------------- EXECUTE SQL ----------------
			List<Map<String, String>> rows = commonDAO.getTableDataBySqlAndColumnNames(sql, columns);

			List<shgUserReportDTO> out = new ArrayList<>();

			if (rows != null) {
				for (Map<String, String> m : rows) {

					shgUserReportDTO d = new shgUserReportDTO();

					// STRING GETTER (inline null-safe)
					java.util.function.Function<String, String> S = key -> m.get(key) == null ? "" : m.get(key).trim();

					// INT GETTER (inline parse-safe)
					java.util.function.Function<String, Integer> I = key -> {
						String v = m.get(key);
						return (v == null || v.trim().isEmpty()) ? 0 : (int) Double.parseDouble(v);
					};

					// DOUBLE GETTER
					java.util.function.Function<String, Double> D = key -> {
						String v = m.get(key);
						return (v == null || v.trim().isEmpty()) ? 0.0 : Double.parseDouble(v);
					};

					// -------- LOCATION --------
					d.setDistrictDemographyId(S.apply("district_demography_id"));
					d.setDistrictName(S.apply("district_name"));
					d.setBlockDemographyId(S.apply("block_demography_id"));
					d.setBlockName(S.apply("block_name"));

					// -------- REGISTRATION DETAILS --------
					d.setStateId(S.apply("state_id"));
					d.setRegShgGroupCode(S.apply("reg_shg_group_code"));
					d.setRegShgGroupName(S.apply("reg_shg_group_name"));
					d.setRegMobileNo(S.apply("reg_mobile_no"));
					d.setAltMobileNo(S.apply("alt_mobile_no"));
					d.setContactPerson(S.apply("contact_person"));
					d.setRegistrationDate(S.apply("registration_date"));
					d.setIsApprovedByBlock(S.apply("is_approved_by_block"));
					d.setIsApprovedByDistrict(S.apply("is_approved_by_district"));
					d.setIsApprovedByState(S.apply("is_approved_by_state"));
					d.setOnBoardingDate(S.apply("on_boarding_date"));
					d.setApprovedByStateUserId(S.apply("approved_by_state_user_id"));

					// -------- SUMMARY VALUES --------
					d.setTotalProductsPublished(I.apply("total_products_published"));
					d.setTotalOrdersReceived(I.apply("total_orders_received"));
					d.setWarehouseName(S.apply("warehouse_name"));
					d.setTotalRevenue(D.apply("total_revenue"));
					d.setTop3Products(S.apply("top_3_products"));

					out.add(d);
				}
			}
			return out;

		} catch (Exception e) {
			logger.error("Error in fetchshgUserReportData", e);
			return java.util.Collections.emptyList();
		}
	}

	@Override
	public int fetchshgUserReportDataCount(int minLimit, int maxLimit, Pageable pageable,
			Map<String, String> requestMap, HttpServletRequest request) {

		try {

			StringBuilder comp = new StringBuilder(" WHERE A.shg_active = 'Y' ");

			// -------- SEARCH FILTER --------
			String s = requestMap.get("searchBoxVal");
			if (s != null && !s.trim().isEmpty()) {
				s = s.trim();
				comp.append(" AND (SC.shg_group_name LIKE '%").append(s).append("%' OR SC.mobile_no LIKE '%").append(s)
						.append("%' OR SC.shg_group_code LIKE '%").append(s).append("%') ");
			}

			// -------- DISTRICT --------
			String district = requestMap.get("district");
			if (district != null && !district.trim().isEmpty()) {
				comp.append(" AND A.district_demography_id = ").append(district.trim()).append(" ");
			}

			// -------- BLOCK --------
			String block = requestMap.get("block");
			if (block != null && !block.trim().isEmpty()) {
				comp.append(" AND A.block_demography_id = ").append(block.trim()).append(" ");
			}

			// -------- DATE RANGE --------
			String from = requestMap.get("fromDate");
			String to = requestMap.get("toDate");
			if (from != null && to != null && !from.isEmpty() && !to.isEmpty()) {
				comp.append(" AND SC.registration_date BETWEEN '").append(from.trim()).append("' AND '")
						.append(to.trim()).append("' ");
			}

			String countSql = "WITH order_summary AS ( " + "    SELECT o.seller_id, COUNT(*) AS total_orders_received, "
					+ "           SUM(o.total_amount) AS total_revenue, "
					+ "           MAX(o.warehouse_id) AS max_warehouse_id " + "    FROM tbl_orders o "
					+ "    WHERE o.order_status_id = 2 " + "    GROUP BY o.seller_id " + "), " + "product_summary AS ( "
					+ "    SELECT tpsm.supplier_id, COUNT(*) AS total_products_published "
					+ "    FROM trade_product_supplier_mapping tpsm "
					+ "    JOIN trade_product_master pm ON pm.id = tpsm.product_master_id "
					+ "        AND pm.is_enabled = 'Active' " + "    GROUP BY tpsm.supplier_id " + "), "
					+ "top_products AS ( " + "    SELECT t.seller_id, pm.product_name, t.total_sold, t.rn "
					+ "    FROM ( " + "        SELECT o.seller_id, oi.product_id, SUM(oi.quantity) AS total_sold, "
					+ "               ROW_NUMBER() OVER (PARTITION BY o.seller_id ORDER BY SUM(oi.quantity) DESC) AS rn "
					+ "        FROM tbl_orders o " + "        JOIN tbl_order_items oi ON oi.order_id = o.order_id "
					+ "        WHERE o.order_status_id = 2 " + "        GROUP BY o.seller_id, oi.product_id "
					+ "    ) t " + "    JOIN trade_product_master pm ON pm.id = t.product_id " + "    WHERE t.rn <= 3 "
					+ ") " + "SELECT COUNT(*) AS cnt " + "FROM srlm_shg_master A "
					+ "INNER JOIN tbl_shg_registration_details SC ON A.shg_group_code = SC.shg_group_code "
					+ "LEFT JOIN demography B ON B.demographyid = A.demographyid "
					+ "LEFT JOIN demography D ON D.demographyid = A.district_demography_id "
					+ "LEFT JOIN order_summary os ON os.seller_id = A.shg_group_code "
					+ "LEFT JOIN product_summary ps ON ps.supplier_id = A.shg_group_code " + comp.toString();

			List<Map<String, String>> rs = commonDAO.getTableDataBySqlAndColumnNames(countSql, "cnt");

			if (rs != null && !rs.isEmpty()) {
				String val = rs.get(0).get("cnt");
				if (val != null && !val.trim().isEmpty()) {
					return Integer.parseInt(val.trim());
				}
			}

			return 0;

		} catch (Exception e) {
			logger.error("Error in fetchSellerDashboardCount", e);
			return 0;
		}
	}

	@Override
	public List<ProductCatlogReportDTO> fetchProductSupplierReportData(int minLimit, int maxLimit, Pageable pageable,
			Map<String, String> filters, HttpServletRequest request) {
		try {
			String compQuery = " WHERE 1=1 ";

			if (filters.get("searchBoxVal") != null) {
				String s = filters.get("searchBoxVal");
				compQuery += " AND (pm.product_name LIKE '%" + s + "%' OR shg.group_name LIKE '%" + s + "%') ";
			}
			if (filters.get("status") != null) {
				compQuery += " AND A.status = " + filters.get("status") + " ";
			}
			if (filters.get("district") != null) {
				compQuery += " AND shg.district_name = '" + filters.get("district") + "' ";
			}
			if (filters.get("fromDate") != null && filters.get("toDate") != null) {
				compQuery += " AND A.created_date BETWEEN '" + filters.get("fromDate") + "' AND '"
						+ filters.get("toDate") + "' ";
			}

			String sql = "SELECT pm.id AS product_id, pm.product_name, ctr.name AS category_name, "
					+ "shg.shg_group_code, shg.group_name AS shg_name, shg.district_name AS shg_district, "
					+ "A.status AS mapping_status, A.created_date AS data_submitted_date, "
					+ "tw.name AS warehouse_name, "
					+ "CASE WHEN A.status = 2 THEN A.modified_date ELSE NULL END AS listing_date, "
					+ "pm.default_amount AS price, pm.is_enabled AS product_status, "
					+ "A.created_date AS submission_date, A.modified_date AS verified_date, "
					+ "CASE WHEN A.status IN (1,2,4) THEN A.modified_date ELSE NULL END AS approve_reject_date, "
					+ "TIMESTAMPDIFF(HOUR, A.created_date, CASE WHEN A.status IN (1,2,4) THEN A.modified_date ELSE SYSDATE() END) AS time_taken "
					+ "FROM trade_product_supplier_mapping A "
					+ "LEFT JOIN trade_product_master pm ON pm.id = A.product_master_id "
					+ "LEFT JOIN trade_category ctr ON ctr.id = pm.category_id "
					+ "LEFT JOIN srlm_shg_master shg ON shg.shg_group_code = A.supplier_id "
					+ "LEFT JOIN tbl_inventory tin ON tin.product_master_id = A.product_master_id AND tin.supplier_id = A.supplier_id AND tin.sub_category_id = pm.category_id "
					+ "LEFT JOIN tbl_warehouse tw ON tin.warehouse_id = tw.id " + compQuery
					+ " ORDER BY A.created_date DESC " + " LIMIT " + minLimit + "," + maxLimit;

			String columns = "product_id,product_name,category_name,shg_group_code,shg_name,shg_district,"
					+ "mapping_status,data_submitted_date,warehouse_name,listing_date,price,product_status,"
					+ "submission_date,verified_date,approve_reject_date,time_taken";

			List<Map<String, String>> rows = commonDAO.getTableDataBySqlAndColumnNames(sql, columns);
			List<ProductCatlogReportDTO> out = new ArrayList<>();

			if (rows != null) {
				for (Map<String, String> m : rows) {
					ProductCatlogReportDTO dto = new ProductCatlogReportDTO();
					dto.setProductId(m.get("product_id"));
					dto.setProductName(m.get("product_name"));
					dto.setCategoryName(m.get("category_name"));
					dto.setShgGroupCode(m.get("shg_group_code"));
					dto.setShgName(m.get("shg_name"));
					dto.setShgDistrict(m.get("shg_district"));
					dto.setMappingStatus(m.get("mapping_status"));
					dto.setDataSubmittedDate(m.get("data_submitted_date"));
					dto.setWarehouseName(m.get("warehouse_name"));
					dto.setListingDate(m.get("listing_date"));
					dto.setPrice(m.get("price") == null ? "0.0" : m.get("price"));
					dto.setProductStatus(m.get("product_status"));
					dto.setSubmissionDate(m.get("submission_date"));
					dto.setVerifiedDate(m.get("verified_date"));
					dto.setApproveRejectDate(m.get("approve_reject_date"));
					dto.setTimeTaken(m.get("time_taken") == null ? "0" : m.get("time_taken"));

					out.add(dto);
				}
			}
			return out;

		} catch (Exception e) {
			e.printStackTrace();
			return Collections.emptyList();
		}
	}

	@Override
	public int fetchProductSupplierReportDataCount(int minLimit, int maxLimit, Pageable pageable,
			Map<String, String> filters, HttpServletRequest request) {
		try {
			String compQuery = " WHERE 1=1 ";

			if (filters.get("searchBoxVal") != null) {
				String s = filters.get("searchBoxVal");
				compQuery += " AND (pm.product_name LIKE '%" + s + "%' OR shg.group_name LIKE '%" + s + "%') ";
			}
			if (filters.get("status") != null) {
				compQuery += " AND A.status = " + filters.get("status") + " ";
			}
			if (filters.get("district") != null) {
				compQuery += " AND shg.district_name = '" + filters.get("district") + "' ";
			}
			if (filters.get("fromDate") != null && filters.get("toDate") != null) {
				compQuery += " AND A.created_date BETWEEN '" + filters.get("fromDate") + "' AND '"
						+ filters.get("toDate") + "' ";
			}

			String countSql = "SELECT COUNT(*) AS cnt " + "FROM trade_product_supplier_mapping A "
					+ "LEFT JOIN trade_product_master pm ON pm.id = A.product_master_id "
					+ "LEFT JOIN srlm_shg_master shg ON shg.shg_group_code = A.supplier_id "
					+ "LEFT JOIN trade_category ctr ON ctr.id = pm.category_id " + compQuery;

			List<Map<String, String>> rs = commonDAO.getTableDataBySqlAndColumnNames(countSql, "cnt");

			if (rs != null && !rs.isEmpty()) {
				String v = rs.get(0).get("cnt");
				if (v != null && !v.trim().isEmpty())
					return Integer.parseInt(v.trim());
			}

			return 0;

		} catch (Exception e) {
			e.printStackTrace();
			return 0;
		}
	}
	@Override
	public SHGProductDetailDTO fetchSupplierProductDetailByPmsId(Long pmsId) {

	    if (pmsId == null || pmsId <= 0) {
	        return null;
	    }

	    try {

	        String sql =
	                "SELECT " +

	                " pm.product_name AS product_name, " +
	                " pm.hindi_name AS product_hindi_name, " +

	                " CASE " +
	                "   WHEN child_category.parent_id IS NULL " +
	                "        OR child_category.parent_id = 0 " +
	                "   THEN child_category.id " +
	                "   ELSE child_category.parent_id " +
	                " END AS category_id, " +

	                " CASE " +
	                "   WHEN child_category.parent_id IS NULL " +
	                "        OR child_category.parent_id = 0 " +
	                "   THEN NULL " +
	                "   ELSE child_category.id " +
	                " END AS sub_category_id, " +

	                " CASE " +
	                "   WHEN child_category.parent_id IS NULL " +
	                "        OR child_category.parent_id = 0 " +
	                "   THEN child_category.name " +
	                "   ELSE COALESCE(parent_category.name, child_category.name) " +
	                " END AS category_name, " +

	                " CASE " +
	                "   WHEN child_category.parent_id IS NULL " +
	                "        OR child_category.parent_id = 0 " +
	                "   THEN child_category.name_hindi " +
	                "   ELSE COALESCE(parent_category.name_hindi, child_category.name_hindi) " +
	                " END AS category_hindi_name, " +

	                " CASE " +
	                "   WHEN child_category.parent_id IS NULL " +
	                "        OR child_category.parent_id = 0 " +
	                "   THEN NULL " +
	                "   ELSE child_category.name " +
	                " END AS sub_category_name, " +

	                " unit.name AS unit_name, " +
	                " pms.description AS description, " +

	                " pms.image1 AS image1, " +
	                " pms.image2 AS image2, " +
	                " pms.image3 AS image3, " +
	                " pms.image4 AS image4, " +
	                " pms.image5 AS image5, " +

	                " pms.uom_id AS uom_id, " +
	                " pms.price_mrp AS product_mrp, " +
	                " pms.price_msp AS product_msp, " +
	                " pms.qunatity AS quantity, " +

	                " pm.id AS product_master_id, " +
	                " pms.id AS pms_id, " +

	                " pms.from_date AS fromDate, " +
	                " pms.to_date AS toDate, " +
	                " pms.is_new_arrival AS newArrival, " +

	                " shg.shg_group_code AS shg_group_code, " +
	                " shg.group_name AS shg_name, " +
	                " COALESCE(shg.new_mobile_no, shg.mobile_no) AS shg_mobile, " +

	                " shg.state_demography_id AS state_demography_id, " +
	                " shg.district_demography_id AS district_demography_id, " +
	                " shg.block_demography_id AS block_demography_id, " +
	                " shg.localbody_demography_id AS localbody_demography_id, " +

	                " shg.bank_account_no AS bank_account_no, " +
	                " shg.district_name AS district_name, " +
	                " shg.block_name AS block_name, " +
	                " pms.flipkart_product_link AS flipkart_product_link, " +
	                " pms.amazon_product_link AS amazon_product_link, " +
	                " pms.other_ecommerce_link AS other_ecommerce_link " +

	                " FROM trade_product_master pm " +

	                " LEFT JOIN trade_product_supplier_mapping pms " +
	                " ON pms.product_master_id = pm.id " +

	                " LEFT JOIN trade_mst_unit unit " +
	                " ON unit.id = pms.uom_id " +

	                " LEFT JOIN trade_category child_category " +
	                " ON child_category.id = pm.category_id " +

	                " LEFT JOIN trade_category parent_category " +
	                " ON parent_category.id = child_category.parent_id " +

	                " LEFT JOIN srlm_shg_master shg " +
	                " ON shg.shg_group_code = pms.supplier_id " +

	                " WHERE pms.id = " + pmsId +
	                " AND pms.status = 7 " +
	                " LIMIT 1 ";

	        String columns =
	                "product_name,product_hindi_name," +
	                "category_id,sub_category_id," +
	                "category_name,category_hindi_name,sub_category_name," +
	                "unit_name,description," +
	                "image1,image2,image3,image4,image5," +
	                "uom_id,product_mrp,product_msp,quantity," +
	                "product_master_id,pms_id," +
	                "fromDate,toDate,newArrival," +
	                "shg_group_code,shg_name,shg_mobile," +
	                "state_demography_id,district_demography_id," +
	                "block_demography_id,localbody_demography_id," +
	                "bank_account_no,district_name,block_name," +
	                "flipkart_product_link,amazon_product_link,other_ecommerce_link";

	        List<Map<String, String>> rows =
	                commonDAO.getTableDataBySqlAndColumnNames(sql, columns);

	        if (rows == null || rows.isEmpty()) {
	            return null;
	        }

	        Map<String, String> m = rows.get(0);

	        SHGProductDetailDTO d = new SHGProductDetailDTO();

	        d.setPmsId(toLong(m.get("pms_id")));
	        d.setProductMasterId(toLong(m.get("product_master_id")));

	        d.setProductName(nz(m.get("product_name")));
	        d.setProductNameHindi(nz(m.get("product_hindi_name")));

	        d.setCategoryId(toLong(m.get("category_id")));
	        d.setSubCategoryId(toLong(m.get("sub_category_id")));

	        d.setCategoryName(nz(m.get("category_name")));
	        d.setCategoryNameHindi(nz(m.get("category_hindi_name")));
	        d.setSubCategoryName(nz(m.get("sub_category_name")));

	        d.setUnitName(nz(m.get("unit_name")));
	        d.setUomId(toLong(m.get("uom_id")));

	        d.setDescription(nz(m.get("description")));

	        d.setImage1(makeImageUrl(nz(m.get("image1"))));
	        d.setImage2(makeImageUrl(nz(m.get("image2"))));
	        d.setImage3(makeImageUrl(nz(m.get("image3"))));
	        d.setImage4(makeImageUrl(nz(m.get("image4"))));
	        d.setImage5(makeImageUrl(nz(m.get("image5"))));

	        d.setPriceMRP(toDouble(m.get("product_mrp")));
	        d.setPriceMSP(toDouble(m.get("product_msp")));
	        d.setQuantity(toDouble(m.get("quantity")));

	        d.setFromDateStr(nz(m.get("fromDate")));
	        d.setToDateStr(nz(m.get("toDate")));
	        d.setNewArrivalFlag(nz(m.get("newArrival")));

	        d.setShgGroupCode(nz(m.get("shg_group_code")));
	        d.setGroupName(nz(m.get("shg_name")));
	        d.setMobileNo(nz(m.get("shg_mobile")));

	        d.setStateDemographyId(toLong(m.get("state_demography_id")));
	        d.setDistrictDemographyId(toLong(m.get("district_demography_id")));
	        d.setBlockDemographyId(toLong(m.get("block_demography_id")));
	        d.setLocalbodyDemographyId(toLong(m.get("localbody_demography_id")));

	        d.setBankAccountNo(nz(m.get("bank_account_no")));
	        d.setDistrictName(nz(m.get("district_name")));
	        d.setBlockName(nz(m.get("block_name")));
	        d.setFlipkartProductLink(nz(m.get("flipkart_product_link")));
	        d.setAmazonProductLink(nz(m.get("amazon_product_link")));
	        d.setOtherEcommerceLink(nz(m.get("other_ecommerce_link")));

	        return d;

	    } catch (Exception e) {

	        logger.error("Error in fetchSupplierProductDetailByPmsId", e);
	        throw new RuntimeException("Unable to fetch product details", e);
	    }
	}
}
