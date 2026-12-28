package com.mapit.sup.trade.serviceimpl;

import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.mapit.sup.bean.ResponseObject;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.entity.SHGRegistrationDetails;
import com.mapit.sup.exception.SUPBusinessException;
import com.mapit.sup.repository.ShgRegistrationDetailsRepository;
import com.mapit.sup.trade.bean.ListBean;
import com.mapit.sup.trade.bean.ProductMappingBean;
import com.mapit.sup.trade.bean.ProductMasterBean;
import com.mapit.sup.trade.bean.ShgSrlmMemberActivityBean;
import com.mapit.sup.trade.dao.InventoryDao;
import com.mapit.sup.trade.dto.CategoryWiseInventoryProductsDto;
import com.mapit.sup.trade.dto.CategoryWiseProductsDto;
import com.mapit.sup.trade.dto.DistrictProductCountDto;
import com.mapit.sup.trade.dto.InventoryProductDTO;
import com.mapit.sup.trade.dto.ProductMasterDTO;
import com.mapit.sup.trade.entity.ActivityListEntity;
import com.mapit.sup.trade.entity.Category;
import com.mapit.sup.trade.entity.FinancialYear;
import com.mapit.sup.trade.entity.ProductMaster;
import com.mapit.sup.trade.entity.ProductSHGMemberMapping;
import com.mapit.sup.trade.entity.ProductSupplierAttribute;
import com.mapit.sup.trade.entity.ProductSupplierMapping;
import com.mapit.sup.util.EcommerceLinkValidator;
import com.mapit.sup.trade.entity.ShgSrlmMemberActivity;
import com.mapit.sup.trade.entity.Unit;
import com.mapit.sup.trade.mapper.ProductMasterMapper;
import com.mapit.sup.trade.repository.ActivityListRepository;
import com.mapit.sup.trade.repository.CategoryRepository;
import com.mapit.sup.trade.repository.FinancialYearRepository;
import com.mapit.sup.trade.repository.InventoryRepository;
import com.mapit.sup.trade.repository.MemberActivityRepository;
import com.mapit.sup.trade.repository.ProductFeedbackRepository;
import com.mapit.sup.trade.repository.ProductMasterAttributeRepository;
import com.mapit.sup.trade.repository.ProductMasterRepository;
import com.mapit.sup.trade.repository.ProductSHGMemberMappingRepository;
import com.mapit.sup.trade.repository.ProductSupplierAttributeRepository;
import com.mapit.sup.trade.repository.SupplierProductMappingRepository;
import com.mapit.sup.trade.enums.SmsEvent;
import com.mapit.sup.trade.service.ProductMasterService;
import com.mapit.sup.trade.service.SendSmsMessageNotifications;
import com.mapit.sup.util.SUPUtil;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;

@Service
public class ProductMasterServiceImpl implements ProductMasterService {

	public static final Logger logger = LoggerFactory.getLogger(ProductMasterServiceImpl.class);

	@Value("${document.upload.productImages}")
	private String productImagesPath;
	@Value("${document.upload.productImagesNA}")
	private String productImagesPathNA;
	@Autowired
	private ProductMasterRepository productMasterRepository;
	@Autowired
	private ModelMapper modelMapper;
	@Autowired
	private CategoryRepository categoryRepository;
	@Autowired
	SupplierProductMappingRepository supplierProductMappingRepository;
	@Autowired
	ProductMasterAttributeRepository productMasterAttributeRepository;
	@Autowired
	InventoryRepository inventoryRepository;
	@Autowired
	ProductSHGMemberMappingRepository productMemberRepository;
	@Autowired
	InventoryDao inventoryDao;
	@Autowired
	ProductSupplierAttributeRepository productSupplierAttributeRepository;
	@Autowired
	MemberActivityRepository memberActivityRepository;

	
	@Autowired
	private FinancialYearRepository financialYearRepository;
	
	@Autowired
	private ProductFeedbackRepository productFeedbackRepository;

	@Autowired
	ActivityListRepository activityListRepository;

	@Autowired
	private SendSmsMessageNotifications sendSmsMessageNotifications;

	@Autowired
	private ShgRegistrationDetailsRepository shgRegistrationDetailsRepository;

	@Override
	public List<ProductMasterBean> fetchMasterProducts(Long categoryId) {
		try {
			return productMasterRepository
					.findByCategoryIdAndIsEnabledOrderByProductNameAsc(categoryId, Constants.STATUS_ACTIVE).stream()
					.map(product -> modelMapper.map(product, ProductMasterBean.class)).collect(Collectors.toList());
		} catch (Exception e) {
			logger.error("An exception occurred.", e);
			return null;
		}
	}

	@Override
	public ProductMasterBean getProductDetails(Long productId) {
		try {
			Optional<ProductMaster> o = productMasterRepository.findById(productId);
			if (o.isPresent()) {
				return modelMapper.map(o.get(), ProductMasterBean.class);
			}
			return null;
		} catch (Exception e) {
			logger.error("An exception occurred.", e);
			return null;
		}
	}

	private boolean hasText(String s) {
		return s != null && !s.trim().isEmpty();
	}

	@Override
	public List<ProductMasterBean> getProductMasterList(Long subCategoryId, String shgGroupCode) {
		// List<ProductSupplierMapping> productMappingList =
		// supplierProductMappingRepository.findBySupplierId(Long.parseLong(shgGroupCode));
		List<ProductMaster> productList = new ArrayList<>();
		List<ProductMasterBean> productMasterBeanList = new ArrayList<>();
		Category category = new Category();
		category.setId(subCategoryId);
		// if (productMappingList.size() == 0) {
		productList = productMasterRepository.findByCategoryAndIsSHG(category, "Yes");
		productMasterBeanList = convertProductMasterEntityToBean(productList);
		return productMasterBeanList;
//		} else {
//			System.out.println("TO Do");
//		}
		// return null;
	}

	private List<ProductMasterBean> convertProductMasterEntityToBean(List<ProductMaster> productList) {
		List<ProductMasterBean> beanList = new ArrayList<ProductMasterBean>();

		if (productList != null) {

			for (ProductMaster entity : productList) {
				ProductMasterBean bean = new ProductMasterBean();
				bean.setProductCode(entity.getProductCode());
				bean.setProductName(entity.getProductName());
				bean.setId(entity.getId());
				// toDO More
				beanList.add(bean);
			}
		}
		return beanList;
	}

	@Transactional
	@Override
	public String submitSHGProductMapping(ProductMappingBean productMappingBean) {

		String linkError = EcommerceLinkValidator.validate(productMappingBean.getFlipkartProductLink(),
				productMappingBean.getAmazonProductLink(), productMappingBean.getOtherEcommerceLink());
		if (linkError != null) {
			return linkError;
		}

		if (productMappingBean.getProductId() != null) {
			ProductSupplierMapping psmEntity = new ProductSupplierMapping();
			
	        // 🔽 ADD THIS BLOCK
	        Date today = new Date();
	        FinancialYear fy = financialYearRepository.findByDate(today);
	        if (fy != null) {
	            psmEntity.setFinancialYearId(fy.getId().intValue());
	        }
	        
			psmEntity.setSubDepartmentId(1L);
			psmEntity.setDescription(productMappingBean.getProductDescription());
			psmEntity.setIsEnabled(false);
			psmEntity.setKeywords(productMappingBean.getProductKeyWords());
			psmEntity.setProductMetaTag(productMappingBean.getProductMetaTag());
			psmEntity.setFlipkartProductLink(StringUtils.trimToNull(productMappingBean.getFlipkartProductLink()));
			psmEntity.setAmazonProductLink(StringUtils.trimToNull(productMappingBean.getAmazonProductLink()));
			psmEntity.setOtherEcommerceLink(StringUtils.trimToNull(productMappingBean.getOtherEcommerceLink()));
			// Pending
			psmEntity.setStatusCode("0");
			if (productMappingBean.getAvailableQuantity() != null)
				psmEntity.setQunatity(Double.parseDouble(productMappingBean.getAvailableQuantity()));
			if (productMappingBean.getProductMRP() != null)
				psmEntity.setPriceMRP(Double.parseDouble(productMappingBean.getProductMRP()));
			if (productMappingBean.getProductMSP() != null)
				psmEntity.setPriceMSP(Double.parseDouble(productMappingBean.getProductMSP()));
			if (productMappingBean.getProductUnit() != null) {
				Unit unit = new Unit();
				unit.setId(Long.parseLong(productMappingBean.getProductUnit()));
				psmEntity.setUnit(unit);
			}

			if (productMappingBean.getNotificationMobileNo() != null) {
				psmEntity.setNotificationMobileNo(productMappingBean.getNotificationMobileNo());
			}

			ProductMaster pm = new ProductMaster();
			pm.setId(Long.parseLong(productMappingBean.getProductId()));
			psmEntity.setProductMaster(pm);

			String groupCode = SUPUtil.getBetweenStrings(productMappingBean.getShgGroupCode(), "[", "]");
			psmEntity.setSupplierId(groupCode);
			psmEntity.setSupplierEntityType(productMappingBean.getEntityType());
			psmEntity.setIsNewArrival(
					productMappingBean.getNewArrival() != null && productMappingBean.getNewArrival().equals("true")
							? Boolean.TRUE
							: Boolean.FALSE);

			if (productMappingBean.getNewArrivalFrom() != null) {
//				psmEntity.setFromDate(SUPUtil.convertStringToDate(productMappingBean.getNewArrivalFrom()));
				psmEntity.setFromDate(productMappingBean.getNewArrivalFrom());
			}
			if (productMappingBean.getNewArrivalTill() != null) {
//				psmEntity.setToDate(SUPUtil.convertStringToDate(productMappingBean.getNewArrivalTill()));
				psmEntity.setToDate(productMappingBean.getNewArrivalTill());
			}
			// Image Upload
			if (productMappingBean.getImg1() != null || productMappingBean.getImg2() != null
					|| productMappingBean.getImg3() != null || productMappingBean.getImg4() != null
					|| productMappingBean.getImg5() != null) {
				File dir = new File(productImagesPath + File.separator + groupCode);

				if (productMappingBean.getImg1() != null) {

					if (dir.exists()) {
						File img1 = new File(dir.getAbsolutePath() + File.separator + productMappingBean.getImg1());
						if (img1.exists()) {
							img1.delete();
						}
					}

//					String fileName1 = "";
//					try {
//						fileName1 = SUPUtil.saveFileUnq(productImagesPath + File.separator, String.valueOf(groupCode), productMappingBean.getImg1());
//					} catch (SUPBusinessException e) {
//						e.printStackTrace();
//					}
//					psmEntity.setImage1(fileName1);
					MultipartFile img1 = productMappingBean.getImg1();

					String originalName1 = img1.getOriginalFilename();

					String ext1 = originalName1.substring(originalName1.lastIndexOf("."));

					String fileName1 = "img1_" + System.currentTimeMillis() + ext1;

					try {
						File dir1 = new File(productImagesPath);
						if (!dir1.exists())
							dir1.mkdirs();

						File dest1 = new File(dir1, fileName1);
						img1.transferTo(dest1);

					} catch (Exception e) {
						e.printStackTrace();
					}

					psmEntity.setImage1(fileName1);

				}
				if (productMappingBean.getImg2() != null) {

					if (dir.exists()) {
						File img2 = new File(dir.getAbsolutePath() + File.separator + productMappingBean.getImg2());
						if (img2.exists()) {
							img2.delete();
						}
					}

//					String fileName2 = "";
//					try {
//						fileName2 = SUPUtil.saveFileUnq(productImagesPath + File.separator, String.valueOf(groupCode),
//								productMappingBean.getImg2());
//					} catch (SUPBusinessException e) {
//						// TODO Auto-generated catch block
//						e.printStackTrace();
//					}
//					psmEntity.setImage2(fileName2);
					MultipartFile img2 = productMappingBean.getImg2();

					String originalName2 = img2.getOriginalFilename();

					String ext2 = originalName2.substring(originalName2.lastIndexOf("."));

					String fileName2 = "img2_" + System.currentTimeMillis() + ext2;

					try {
						File dir2 = new File(productImagesPath);
						if (!dir2.exists())
							dir2.mkdirs();

						File dest2 = new File(dir2, fileName2);
						img2.transferTo(dest2);

					} catch (Exception e) {
						e.printStackTrace();
					}

					psmEntity.setImage2(fileName2);

				}
				if (productMappingBean.getImg3() != null) {

					if (dir.exists()) {
						File img3 = new File(dir.getAbsolutePath() + File.separator + productMappingBean.getImg3());
						if (img3.exists()) {
							img3.delete();
						}
					}

//					String fileName3 = "";
//					try {
//						fileName3 = SUPUtil.saveFileUnq(productImagesPath + File.separator, String.valueOf(groupCode),
//								productMappingBean.getImg3());
//					} catch (SUPBusinessException e) {
//						// TODO Auto-generated catch block
//						e.printStackTrace();
//					}
//					psmEntity.setImage3(fileName3);
					MultipartFile img3 = productMappingBean.getImg3();

					String originalName3 = img3.getOriginalFilename();

					String ext3 = originalName3.substring(originalName3.lastIndexOf("."));

					String fileName3 = "img3_" + System.currentTimeMillis() + ext3;

					try {
						File dir3 = new File(productImagesPath);
						if (!dir3.exists())
							dir3.mkdirs();

						File dest3 = new File(dir3, fileName3);
						img3.transferTo(dest3);

					} catch (Exception e) {
						e.printStackTrace();
					}

					psmEntity.setImage3(fileName3);

				}
				if (productMappingBean.getImg4() != null) {

					if (dir.exists()) {
						File img4 = new File(dir.getAbsolutePath() + File.separator + productMappingBean.getImg4());
						if (img4.exists()) {
							img4.delete();
						}
					}

//					String fileName4 = "";
//					try {
//						fileName4 = SUPUtil.saveFileUnq(productImagesPath + File.separator, String.valueOf(groupCode),
//								productMappingBean.getImg4());
//					} catch (SUPBusinessException e) {
//						// TODO Auto-generated catch block
//						e.printStackTrace();
//					}
//					psmEntity.setImage4(fileName4);
					MultipartFile img4 = productMappingBean.getImg4();

					String originalName4 = img4.getOriginalFilename();

					String ext4 = originalName4.substring(originalName4.lastIndexOf("."));

					String fileName4 = "img4_" + System.currentTimeMillis() + ext4;

					try {
						File dir4 = new File(productImagesPath);
						if (!dir4.exists())
							dir4.mkdirs();

						File dest4 = new File(dir4, fileName4);
						img4.transferTo(dest4);

					} catch (Exception e) {
						e.printStackTrace();
					}

					psmEntity.setImage4(fileName4);

				}
				if (productMappingBean.getImg5() != null) {

					if (dir.exists()) {
						File img5 = new File(dir.getAbsolutePath() + File.separator + productMappingBean.getImg5());
						if (img5.exists()) {
							img5.delete();
						}
					}

//					String fileName5 = "";
//					try {
//						fileName5 = SUPUtil.saveFileUnq(productImagesPath + File.separator, String.valueOf(groupCode),
//								productMappingBean.getImg5());
//					} catch (SUPBusinessException e) {
//						// TODO Auto-generated catch block
//						e.printStackTrace();
//					}
//					psmEntity.setImage5(fileName5);
					MultipartFile img5 = productMappingBean.getImg5();

					String originalName5 = img5.getOriginalFilename();

					String ext5 = originalName5.substring(originalName5.lastIndexOf("."));

					String fileName5 = "img5_" + System.currentTimeMillis() + ext5;

					try {
						File dir5 = new File(productImagesPath);
						if (!dir5.exists())
							dir5.mkdirs();

						File dest5 = new File(dir5, fileName5);
						img5.transferTo(dest5);

					} catch (Exception e) {
						e.printStackTrace();
					}

					psmEntity.setImage5(fileName5);

				}
				if (productMappingBean.getNewArrivalImg() != null) {

					if (dir.exists()) {
						File imgN = new File(
								dir.getAbsolutePath() + File.separator + productMappingBean.getNewArrivalImg());
						if (imgN.exists()) {
							imgN.delete();
						}
					}

//					String fileNameN = "";
//					try {
//						fileNameN = SUPUtil.saveFileUnq(productImagesPathNA + File.separator, String.valueOf(groupCode), productMappingBean.getNewArrivalImg());
//					} catch (SUPBusinessException e) {
//						e.printStackTrace();
//					}
//					psmEntity.setNewArrivalImage(fileNameN);
					MultipartFile imgN = productMappingBean.getNewArrivalImg();

					String originalNameN = imgN.getOriginalFilename();

					String extN = originalNameN.substring(originalNameN.lastIndexOf("."));

					String fileNameN = "newArrival_" + System.currentTimeMillis() + extN;

					try {
						File dirN = new File(productImagesPathNA);
						if (!dirN.exists())
							dirN.mkdirs();

						File destN = new File(dirN, fileNameN);
						imgN.transferTo(destN);

					} catch (Exception e) {
						e.printStackTrace();
					}

					psmEntity.setNewArrivalImage(fileNameN);

				}

			}
			if (productMappingBean.getImg1() == null && productMappingBean.getImg2() == null
					&& productMappingBean.getImg3() == null && productMappingBean.getImg4() == null
					&& productMappingBean.getImg5() == null && productMappingBean.getNewArrivalImg() == null) {
				return "Please Upload Atleast One Image with type 'jpg','bmp','png','jpeg' only";
			}

			// String extension[] =
			// productMappingBean.getImg1().getOriginalFilename().split(".");
			// System.out.println(extension);
			if (productMappingBean.getImg1() != null) {
				String imageName1 = productMappingBean.getImg1().getOriginalFilename();
				String replace1 = imageName1.replace('.', '~');
				String[] split1 = replace1.split("~");
				String ext = split1[1];
				if (ext == "gif" || ext == "GIF" || ext == "PDF" || ext == "pdf" || ext == "XLSX" || ext == "xlsx") {
					return "Please Upload  Photograph 1 with type 'jpg','bmp','png','jpeg' only";
				}
			}
			if (productMappingBean.getImg2() != null) {
				String imageName2 = productMappingBean.getImg2().getOriginalFilename();
				String replace2 = imageName2.replace('.', '~');
				String[] split2 = replace2.split("~");
				String ext2 = split2[1];
				if (ext2 == "gif" || ext2 == "GIF" || ext2 == "PDF" || ext2 == "pdf" || ext2 == "XLSX"
						|| ext2 == "xlsx") {
					return "Please Upload  Photograph 2 with type 'jpg','bmp','png','jpeg' only";
				}
			}
			if (productMappingBean.getImg3() != null) {
				String imageName3 = productMappingBean.getImg3().getOriginalFilename();
				String replace3 = imageName3.replace('.', '~');
				String[] split3 = replace3.split("~");
				String ext3 = split3[1];
				if (ext3 == "gif" || ext3 == "GIF" || ext3 == "PDF" || ext3 == "pdf" || ext3 == "XLSX"
						|| ext3 == "xlsx") {
					return "Please Upload  Photograph 3 with type 'jpg','bmp','png','jpeg' only";
				}
			}
			if (productMappingBean.getImg4() != null) {
				String imageName4 = productMappingBean.getImg4().getOriginalFilename();
				String replace4 = imageName4.replace('.', '~');
				String[] split4 = replace4.split("~");
				String ext4 = split4[1];
				if (ext4 == "gif" || ext4 == "GIF" || ext4 == "PDF" || ext4 == "pdf" || ext4 == "XLSX"
						|| ext4 == "xlsx") {
					return "Please Upload  Photograph 4 with type 'jpg','bmp','png','jpeg' only";
				}
			}
			if (productMappingBean.getImg5() != null) {
				String imageName5 = productMappingBean.getImg5().getOriginalFilename();
				String replace5 = imageName5.replace('.', '~');
				String[] split5 = replace5.split("~");
				String ext5 = split5[1];
				if (ext5 == "gif" || ext5 == "GIF" || ext5 == "PDF" || ext5 == "pdf" || ext5 == "XLSX"
						|| ext5 == "xlsx") {
					return "Please Upload  Photograph 5 with type 'jpg','bmp','png','jpeg' only";
				}
			}
			if (productMappingBean.getNewArrivalImg() != null) {
				String imageNameN = productMappingBean.getNewArrivalImg().getOriginalFilename();
				String replaceN = imageNameN.replace('.', '~');
				String[] splitN = replaceN.split("~");
				String extN = splitN[1];
				if (extN == "gif" || extN == "GIF" || extN == "PDF" || extN == "pdf" || extN == "XLSX"
						|| extN == "xlsx") {
					return "Please Upload Photograph for New Arrival with type 'jpg','bmp','png','jpeg' only";
				}
			}

			ProductSupplierMapping psmEntityDB = supplierProductMappingRepository.save(psmEntity);
			List<ProductSHGMemberMapping> pmaList2 = new ArrayList<>();
			if (productMappingBean.getProductCreators() != null && !productMappingBean.getProductCreators().isEmpty()
					&& !"".equals(productMappingBean.getProductCreators())) {
				String arr[] = productMappingBean.getProductCreators().split("#");

				for (String memberId : arr) {
					ProductSHGMemberMapping pmsh = new ProductSHGMemberMapping();
					pmsh.setMemberId(Long.parseLong(memberId));
					pmsh.setProductId(psmEntityDB.getId());
					pmsh.setShgGroupCode(Long.parseLong(groupCode));
					pmaList2.add(pmsh);
				}
			}

			List<ProductSupplierAttribute> pmaList = new ArrayList<>();
			if (productMappingBean.getAttribute1() != null && productMappingBean.getAttributeValue1() != null) {
				ProductSupplierAttribute pma = new ProductSupplierAttribute();
				pma.setAttributeName(productMappingBean.getAttribute1());
				pma.setAttributeValue(productMappingBean.getAttributeValue1());
				pma.setProductSupplierMapping(psmEntityDB);
				pmaList.add(pma);
			}
			if (productMappingBean.getAttribute2() != null && productMappingBean.getAttributeValue2() != null) {
				ProductSupplierAttribute pma = new ProductSupplierAttribute();
				pma.setAttributeName(productMappingBean.getAttribute2());
				pma.setAttributeValue(productMappingBean.getAttributeValue2());
				pma.setProductSupplierMapping(psmEntityDB);
				pmaList.add(pma);
			}
			if (productMappingBean.getAttribute3() != null && productMappingBean.getAttributeValue3() != null) {
				ProductSupplierAttribute pma = new ProductSupplierAttribute();
				pma.setAttributeName(productMappingBean.getAttribute3());
				pma.setAttributeValue(productMappingBean.getAttributeValue3());
				pma.setProductSupplierMapping(psmEntityDB);
				pmaList.add(pma);
			}
			if (productMappingBean.getAttribute4() != null && productMappingBean.getAttributeValue4() != null) {
				ProductSupplierAttribute pma = new ProductSupplierAttribute();
				pma.setAttributeName(productMappingBean.getAttribute4());
				pma.setAttributeValue(productMappingBean.getAttributeValue4());
				pma.setProductSupplierMapping(psmEntityDB);
				pmaList.add(pma);
			}
			if (productMappingBean.getAttribute5() != null && productMappingBean.getAttributeValue5() != null) {
				ProductSupplierAttribute pma = new ProductSupplierAttribute();
				pma.setAttributeName(productMappingBean.getAttribute5());
				pma.setAttributeValue(productMappingBean.getAttributeValue5());
				pma.setProductSupplierMapping(psmEntityDB);
				pmaList.add(pma);
			}
			if (productMappingBean.getAttribute6() != null && productMappingBean.getAttributeValue6() != null) {
				ProductSupplierAttribute pma = new ProductSupplierAttribute();
				pma.setAttributeName(productMappingBean.getAttribute6());
				pma.setAttributeValue(productMappingBean.getAttributeValue6());
				pma.setProductSupplierMapping(psmEntityDB);
				pmaList.add(pma);
			}
			if (productMappingBean.getAttribute7() != null && productMappingBean.getAttributeValue7() != null) {
				ProductSupplierAttribute pma = new ProductSupplierAttribute();
				pma.setAttributeName(productMappingBean.getAttribute7());
				pma.setAttributeValue(productMappingBean.getAttributeValue7());
				pma.setProductSupplierMapping(psmEntityDB);
				pmaList.add(pma);
			}
			if (productMappingBean.getAttribute8() != null && productMappingBean.getAttributeValue8() != null) {
				ProductSupplierAttribute pma = new ProductSupplierAttribute();
				pma.setAttributeName(productMappingBean.getAttribute8());
				pma.setAttributeValue(productMappingBean.getAttributeValue8());
				pma.setProductSupplierMapping(psmEntityDB);
				pmaList.add(pma);
			}
			if (productMappingBean.getAttribute9() != null && productMappingBean.getAttributeValue9() != null) {
				ProductSupplierAttribute pma = new ProductSupplierAttribute();
				pma.setAttributeName(productMappingBean.getAttribute9());
				pma.setAttributeValue(productMappingBean.getAttributeValue9());
				pma.setProductSupplierMapping(psmEntityDB);
				pmaList.add(pma);
			}
			if (productMappingBean.getAttribute10() != null && productMappingBean.getAttributeValue10() != null) {
				ProductSupplierAttribute pma = new ProductSupplierAttribute();
				pma.setAttributeName(productMappingBean.getAttribute10());
				pma.setAttributeValue(productMappingBean.getAttributeValue10());
				pma.setProductSupplierMapping(psmEntityDB);
				pmaList.add(pma);
			}

			try {

				if (pmaList.size() >= 1)
					productSupplierAttributeRepository.saveAll(pmaList);
				if (pmaList2.size() >= 1)
					productMemberRepository.saveAll(pmaList2);

			} catch (Exception e) {
				return "Error to Save";
			}

			// First-time SHG product mapping SMS
			try {
				String mobile = psmEntityDB.getNotificationMobileNo();
				if (StringUtils.isBlank(mobile)) {
					SHGRegistrationDetails shgReg =
							shgRegistrationDetailsRepository.findByShgGroupCode(groupCode);
					if (shgReg != null) {
						mobile = shgReg.getMobileNo();
					}
				}
				String productName = "";
				Optional<ProductMaster> pmOpt =
						productMasterRepository.findById(Long.parseLong(productMappingBean.getProductId()));
				if (pmOpt.isPresent() && pmOpt.get().getProductName() != null) {
					productName = pmOpt.get().getProductName();
				}
				if (StringUtils.isNotBlank(mobile)) {
					sendSmsMessageNotifications.sendSmsMessage(
							SmsEvent.SHG_PRODUCT_ADDED,
							"en",
							mobile,
							Collections.singletonList(productName));
				}
			} catch (Exception smsEx) {
				logger.error("Failed to send SHG_PRODUCT_ADDED SMS for groupCode={}", groupCode, smsEx);
			}

		} // End if

		return null;
	}

	@Override
	public List<ProductMasterBean> getProductList(List<Map<String, String>> searchMap) {
		List<ProductMasterBean> beanList = new ArrayList<ProductMasterBean>();

		beanList.addAll(productMasterRepository.findAll().stream()
				.map(product -> modelMapper.map(product, ProductMasterBean.class)).collect(Collectors.toList()));

		return beanList;
	}

	// ***********************************************
	@Override
	public List<ProductMasterBean> getProductListByCategory(Long categoryId) {
		List<ProductMasterBean> beanList = new ArrayList<>();

		if (categoryId != null) {
			List<ProductMaster> products = productMasterRepository.findByCategoryId(categoryId);

			beanList = products.stream().map(product -> modelMapper.map(product, ProductMasterBean.class))
					.collect(Collectors.toList());
		}

		return beanList;
	}

	// ***********************************************

	public List<ProductMasterBean> getProductMasterUsingCategoryStr(String categoryStr) {
		List<ProductMasterBean> beanList = new ArrayList<ProductMasterBean>();
		String[] categoryIds = categoryStr.split(",");
		for (String categoryId : categoryIds) {
			beanList.addAll(productMasterRepository
					.findByCategoryIdAndIsEnabledOrderByProductNameAsc(Long.parseLong(categoryId),
							Constants.STATUS_ACTIVE)
					.stream().map(product -> modelMapper.map(product, ProductMasterBean.class))
					.collect(Collectors.toList()));
		}
		return beanList;
	}

	@Transactional
	@Override
	public String submitSHGMemberActivity(ShgSrlmMemberActivityBean memberActivityBean) {

		// if (productMappingBean.getProductId() != null) {
		ShgSrlmMemberActivity activity = memberActivityRepository.findByActivityIdAndMemberCodeAndIsActive(
				memberActivityBean.getActivityId(), memberActivityBean.getMemberCode(), "1");
		if (activity != null) {
			return "Activity Already Exist";
		}
		ShgSrlmMemberActivity ssmaEntity = new ShgSrlmMemberActivity();
		ssmaEntity.setActivityId(memberActivityBean.getActivityId());
		ssmaEntity.setCategoryId(memberActivityBean.getCategoryId());
		ssmaEntity.setDescription(memberActivityBean.getDescription());
		ssmaEntity.setShgGroupCode("");
		ssmaEntity.setMemberCode(memberActivityBean.getMemberCode());
		ssmaEntity.setSubCategoryId(memberActivityBean.getSubCategoryId());
		ssmaEntity.setMonthlyIncome(memberActivityBean.getMonthlyIncome().toString());
		ssmaEntity.setRemark(memberActivityBean.getRemark());
		ssmaEntity.setMemberName(memberActivityBean.getMemberName());
		ssmaEntity.setIsActive("1");
		String groupCode = memberActivityBean.getShgGroupCode();
		// String groupCode =
		// SUPUtil.getBetweenStrings(memberActivityBean.getShgGroupCode(), "[", "]");
		ssmaEntity.setShgGroupCode(groupCode);
		// Image Upload
		if (memberActivityBean.getImg1() != null || memberActivityBean.getImg2() != null
				|| memberActivityBean.getImg3() != null) {
			File dir = new File(productImagesPath + File.separator + groupCode);

			if (memberActivityBean.getImg1() != null) {

				if (dir.exists()) {
					File img1 = new File(dir.getAbsolutePath() + File.separator + memberActivityBean.getImg1());
					if (img1.exists()) {
						img1.delete();
					}
				}

				String fileName1 = "";
				try {
					fileName1 = SUPUtil.saveFileUnq(productImagesPath + File.separator, String.valueOf(groupCode),
							memberActivityBean.getImg1());
				} catch (SUPBusinessException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				ssmaEntity.setActivityPic1(fileName1);

			}
			if (memberActivityBean.getImg2() != null) {

				if (dir.exists()) {
					File img2 = new File(dir.getAbsolutePath() + File.separator + memberActivityBean.getImg2());
					if (img2.exists()) {
						img2.delete();
					}
				}

				String fileName2 = "";
				try {
					fileName2 = SUPUtil.saveFileUnq(productImagesPath + File.separator, String.valueOf(groupCode),
							memberActivityBean.getImg2());
				} catch (SUPBusinessException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				ssmaEntity.setActivityPic2(fileName2);

			}
			if (memberActivityBean.getImg3() != null) {

				if (dir.exists()) {
					File img3 = new File(dir.getAbsolutePath() + File.separator + memberActivityBean.getImg3());
					if (img3.exists()) {
						img3.delete();
					}
				}

				String fileName3 = "";
				try {
					fileName3 = SUPUtil.saveFileUnq(productImagesPath + File.separator, String.valueOf(groupCode),
							memberActivityBean.getImg3());
				} catch (SUPBusinessException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				ssmaEntity.setActivityPic3(fileName3);

			}

		}
		if (memberActivityBean.getImg1() != null) {
			String imageName1 = memberActivityBean.getImg1().getOriginalFilename();
			String replace1 = imageName1.replace('.', '~');
			String[] split1 = replace1.split("~");
			String ext = split1[1];
			if (ext == "gif" || ext == "GIF" || ext == "PDF" || ext == "pdf" || ext == "XLSX" || ext == "xlsx") {
				return "Please Upload  Photograph 1 with type 'jpg','bmp','png','jpeg' only";
			}
		}
		if (memberActivityBean.getImg2() != null) {
			String imageName2 = memberActivityBean.getImg2().getOriginalFilename();
			String replace2 = imageName2.replace('.', '~');
			String[] split2 = replace2.split("~");
			String ext2 = split2[1];
			if (ext2 == "gif" || ext2 == "GIF" || ext2 == "PDF" || ext2 == "pdf" || ext2 == "XLSX" || ext2 == "xlsx") {
				return "Please Upload  Photograph 2 with type 'jpg','bmp','png','jpeg' only";
			}
		}
		if (memberActivityBean.getImg3() != null) {
			String imageName3 = memberActivityBean.getImg3().getOriginalFilename();
			String replace3 = imageName3.replace('.', '~');
			String[] split3 = replace3.split("~");
			String ext3 = split3[1];
			if (ext3 == "gif" || ext3 == "GIF" || ext3 == "PDF" || ext3 == "pdf" || ext3 == "XLSX" || ext3 == "xlsx") {
				return "Please Upload  Photograph 3 with type 'jpg','bmp','png','jpeg' only";
			}
		}

		if (memberActivityBean.getImg1() == null && memberActivityBean.getImg2() == null
				&& memberActivityBean.getImg3() == null) {
			return "Please Upload Atleast One Image ";
		}

		memberActivityRepository.save(ssmaEntity);

		// } // End if

		return null;
	}

	@Override
	public List<ShgSrlmMemberActivityBean> getViewMemberActivity(String memberCode) {

		List<ShgSrlmMemberActivityBean> listSrlmShgMemberBean = new ArrayList<>();
		try {
			if (memberCode != null) {
				List<ShgSrlmMemberActivity> listSrlmShgMember = memberActivityRepository
						.findByMemberCodeAndIsActive(Long.parseLong(memberCode), "1");
				if (listSrlmShgMember != null && listSrlmShgMember.size() > 0) {
					for (ShgSrlmMemberActivity srlmShgMember : listSrlmShgMember) {
						listSrlmShgMemberBean.add(srlmShgMemberActivityEntityToBean(srlmShgMember));

					}

				}

			}
		} catch (Exception e) {
			logger.error("Exception Occured while fetching Srlm SHG Member By ShgGroupCode " + e);
		}
		return listSrlmShgMemberBean;
	}

	public ShgSrlmMemberActivityBean srlmShgMemberActivityEntityToBean(ShgSrlmMemberActivity entity) {
		ShgSrlmMemberActivityBean bean = new ShgSrlmMemberActivityBean();
		bean.setDescription(entity.getDescription());
		bean.setMemberCode(entity.getMemberCode());
		bean.setMonthlyIncome(Long.parseLong(entity.getMonthlyIncome()));
		bean.setMemberName(entity.getMemberName());
		Optional<ActivityListEntity> activity = activityListRepository.findById(entity.getActivityId());
		if (activity.isPresent()) {
			bean.setActivityName(activity.get().getActivityName());
			bean.setActivityId(activity.get().getId());
		}

		return bean;
	}

	@Override
	public ListBean getAllProducts(Pageable pageable, String name, String status) {
		ListBean bean = null;

		if ("".equals(status)) {
			status = null;
		}
		try {
			Page<ProductMaster> products = null;
			if (!StringUtils.isEmpty(name)) {
				products = productMasterRepository.findByProductName(pageable, name);
			} else {
				products = productMasterRepository.findAll(pageable);
			}
			if (products != null) {
				List<ProductMaster> entityList = products.getContent();
				bean = new ListBean();
				bean.setiTotalDisplayRecords(products.getTotalElements());
				bean.setiTotalRecords(productMasterRepository.count());
				List<ProductMasterBean> d = entityList.stream()
						.map(category -> modelMapper.map(category, ProductMasterBean.class))
						.collect(Collectors.toList());
				List<ProductMasterBean> list = new ArrayList<ProductMasterBean>();
				Long index = (long) (pageable.getPageNumber() * pageable.getPageSize());
				for (ProductMasterBean bean1 : d) {
					index = index + 1;
					bean1.setIndex(index);
					list.add(bean1);
				}
				bean.setAaData(list);

			}
			return bean;
		} catch (Exception e) {
			logger.error("An exception occurred.", e);
			return bean;
		}
	}

	@Override
	public ResponseObject addProduct(HttpServletRequest request, ProductMasterBean bean) throws Exception {
		ResponseObject responseObject = new ResponseObject();
		try {
			ProductMaster product = modelMapper.map(bean, ProductMaster.class);
			Optional<Category> category = categoryRepository.findById((bean.getSubCategoryId()));
			product.setCategory(category.isPresent() ? category.get() : null);
			product.setIsSHG("Yes");

//			if (bean.getImg1() != null ) {
//				File dir = new File(productImagesPath + File.separator + bean.getProductName());
//
//				if (bean.getImg1() != null) {
//
//					if (dir.exists()) {
//						File img1 = new File(dir.getAbsolutePath() + File.separator + bean.getImg1());
//						if (img1.exists()) {
//							img1.delete();
//						}
//					}
//
//					String fileName1 = "";
//					try {
//						fileName1 = SUPUtil.saveFileUnq(productImagesPath + File.separator, String.valueOf(bean.getProductName()),
//								bean.getImg1());
//					} catch (SUPBusinessException e) {
//						 //TODO Auto-generated catch block
//						e.printStackTrace();
//					}
//					product.setDefaultImage(fileName1);
//					
//
//			}
//			}
			productMasterRepository.save(product);
			responseObject.setSuccessMessage("Product added successfully");
			logger.info("Product added successfully {}", product.getId());
		} catch (Exception e) {
			logger.error("Error in add Product {}", e);
		}
		return responseObject;

	}

	@Override
	public ProductMasterBean getProduct(String id) {

		ProductMasterBean Bean = null;
		Optional<ProductMaster> prod = productMasterRepository.findById(Long.parseLong(id));
		if (prod.isPresent()) {
			Bean = productEntityToBean(prod.get());
			// Bean.setListSrlmSHGMember(fetchSrlmSHGMemberByShgGroupCode(id));
			// size= Bean.getListSrlmSHGMember().size();
			// Bean.setSize(size);
		}
		return Bean;// uf
	}

	public ProductMasterBean productEntityToBean(ProductMaster entity) {
		ProductMasterBean bean = new ProductMasterBean();
		bean.setId(entity.getId());
		bean.setSubCategoryId(entity.getCategory().getId());
		Optional<Category> cat = categoryRepository.findById(entity.getCategory().getId());
		bean.setCategoryId(cat.isPresent() ? cat.get().getParentId() : null);
		bean.setProductName(entity.getProductName());
		bean.setIsEnabled(entity.getIsEnabled());
		bean.setMetaDescription(entity.getMetaDescription());
		bean.setMetaKeywords(entity.getMetaKeywords());
		bean.setMetaTitle(entity.getMetaTitle());
		bean.setProductNameHindi(entity.getProductNameHindi());
		// bean.setDefaultImage(entity.getDefaultImage());
		// bean.setParentId(entity.getParentId());
		bean.setDefaultAmount(entity.getDefaultAmount());
		return bean;
	}

	@Override
	public ResponseObject editProduct(HttpServletRequest request, ProductMasterBean bean) throws Exception {
		ResponseObject responseObject = new ResponseObject();
		try {
			if (bean.getId() == null) {
				responseObject.setErrorMessage("Product not found");
				return responseObject;
			}
			Optional<ProductMaster> existingOpt = productMasterRepository.findById(bean.getId());
			if (existingOpt.isEmpty()) {
				responseObject.setErrorMessage("Product not found");
				return responseObject;
			}
			ProductMaster existing = existingOpt.get();
			boolean currentlyActive = "Active".equalsIgnoreCase(existing.getIsEnabled());
			boolean requestInactive = bean.getIsEnabled() != null
					&& "Inactive".equalsIgnoreCase(bean.getIsEnabled());

			// Block Active → Inactive when any SHG mapping exists (any status)
			if (currentlyActive && requestInactive
					&& supplierProductMappingRepository.countByProductMaster_Id(existing.getId()) > 0) {
				responseObject.setErrorMessage(
						"Cannot inactive product: one or more SHG mappings exist for this product");
				return responseObject;
			}

			ProductMaster product = modelMapper.map(bean, ProductMaster.class);
			product.setIsSHG("Yes");
			if (bean.getSubCategoryId() != null) {
				Optional<Category> cat = categoryRepository.findById(bean.getSubCategoryId());
				product.setCategory(cat.isPresent() ? cat.get() : null);
			}
//			if (bean.getImg1() != null ) {
//				File dir = new File(categoryImagesPath + File.separator + bean.getCategoryName());
//
//				if (bean.getImg1() != null) {
//
//					if (dir.exists()) {
//						File img1 = new File(dir.getAbsolutePath() + File.separator + bean.getImg1());
//						if (img1.exists()) {
//							img1.delete();
//						}
//					}
//
//					String fileName1 = "";
//					try {
//						fileName1 = SUPUtil.saveFileUnq(categoryImagesPath + File.separator, String.valueOf(bean.getCategoryName()),
//								bean.getImg1());
//					} catch (SUPBusinessException e) {
//						// TODO Auto-generated catch block
//						e.printStackTrace();
//					}
//					category.setDefaultImage(fileName1);
//					
//
//				}
//			}
			productMasterRepository.save(product);
			responseObject.setSuccessMessage("Product updated successfully");
			logger.info("Product edited successfully {} | isEnabled={}", product.getId(), product.getIsEnabled());
		} catch (Exception e) {
			logger.error("Error in edit product {}", e);
			responseObject.setErrorMessage("Failed to update product");
		}
		return responseObject;

	}

	@Transactional
	@Override
	public String submitEditSHGProductMapping(ProductMappingBean productMappingBean) {

		String linkError = EcommerceLinkValidator.validate(productMappingBean.getFlipkartProductLink(),
				productMappingBean.getAmazonProductLink(), productMappingBean.getOtherEcommerceLink());
		if (linkError != null) {
			return linkError;
		}

		Optional<ProductSupplierMapping> o = supplierProductMappingRepository.findById(productMappingBean.getId());

		if (o.isPresent()) {
			ProductSupplierMapping psmEntity = o.get();
			psmEntity.setDescription(productMappingBean.getProductDescription());

			psmEntity.setKeywords(productMappingBean.getProductKeyWords());
			psmEntity.setProductMetaTag(productMappingBean.getProductMetaTag());
			// Leave existing links unchanged when the edit form does not send them
			if (productMappingBean.getFlipkartProductLink() != null) {
				psmEntity.setFlipkartProductLink(StringUtils.trimToNull(productMappingBean.getFlipkartProductLink()));
			}
			if (productMappingBean.getAmazonProductLink() != null) {
				psmEntity.setAmazonProductLink(StringUtils.trimToNull(productMappingBean.getAmazonProductLink()));
			}
			if (productMappingBean.getOtherEcommerceLink() != null) {
				psmEntity.setOtherEcommerceLink(StringUtils.trimToNull(productMappingBean.getOtherEcommerceLink()));
			}

			if (productMappingBean.getAvailableQuantity() != null)
				psmEntity.setQunatity(Double.parseDouble(productMappingBean.getAvailableQuantity()));
			if (productMappingBean.getProductMRP() != null)
				psmEntity.setPriceMRP(Double.parseDouble(productMappingBean.getProductMRP()));
			if (productMappingBean.getProductMSP() != null)
				psmEntity.setPriceMSP(Double.parseDouble(productMappingBean.getProductMSP()));
			if (productMappingBean.getUnitId() != null) {
				Unit unit = new Unit();
				unit.setId(productMappingBean.getUnitId());
				psmEntity.setUnit(unit);
			}
			if (productMappingBean.getNotificationMobileNo() != null) {
				psmEntity.setNotificationMobileNo(productMappingBean.getNotificationMobileNo());
			}

			Long groupCode = productMappingBean.getId();
			if (productMappingBean.getEntityType() != null) {
				psmEntity.setSupplierEntityType(productMappingBean.getEntityType());
			}

			psmEntity.setIsNewArrival(productMappingBean.getNewArrival());

			if (productMappingBean.getNewArrivalFrom() != null) {
				// psmEntity.setFromDate(SUPUtil.convertStringToDate(productMappingBean.getNewArrivalFromStr(),
				// Constants.DATE_FORMAT_SQL));
				psmEntity.setFromDate(productMappingBean.getNewArrivalFrom());
			}
			if (productMappingBean.getNewArrivalTill() != null) {
				// psmEntity.setToDate(SUPUtil.convertStringToDate(productMappingBean.getNewArrivalTillStr(),
				// Constants.DATE_FORMAT_SQL));
				psmEntity.setToDate(productMappingBean.getNewArrivalTill());
			}

			// Image Upload
			if (productMappingBean.getImg1() != null || productMappingBean.getImg2() != null
					|| productMappingBean.getImg3() != null || productMappingBean.getImg4() != null
					|| productMappingBean.getImg5() != null || productMappingBean.getNewArrivalImg() != null) {
				File dir = new File(productImagesPath + File.separator);

				if (productMappingBean.getImg1() != null) {

					if (dir.exists()) {
						File img1 = new File(dir.getAbsolutePath() + File.separator + productMappingBean.getImg1());
						if (img1.exists()) {
							img1.delete();
						}
					}

					String fileName1 = "";
					try {
						fileName1 = SUPUtil.saveFileUnq(productImagesPath + File.separator, String.valueOf(groupCode),
								productMappingBean.getImg1());
					} catch (SUPBusinessException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					psmEntity.setImage1(fileName1);

				}
				if (productMappingBean.getImg2() != null) {

					if (dir.exists()) {
						File img2 = new File(dir.getAbsolutePath() + File.separator + productMappingBean.getImg2());
						if (img2.exists()) {
							img2.delete();
						}
					}

					String fileName2 = "";
					try {
						fileName2 = SUPUtil.saveFileUnq(productImagesPath + File.separator, String.valueOf(groupCode),
								productMappingBean.getImg2());
					} catch (SUPBusinessException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					psmEntity.setImage2(fileName2);

				}
				if (productMappingBean.getImg3() != null) {

					if (dir.exists()) {
						File img3 = new File(dir.getAbsolutePath() + File.separator + productMappingBean.getImg3());
						if (img3.exists()) {
							img3.delete();
						}
					}

					String fileName3 = "";
					try {
						fileName3 = SUPUtil.saveFileUnq(productImagesPath + File.separator, String.valueOf(groupCode),
								productMappingBean.getImg3());
					} catch (SUPBusinessException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					psmEntity.setImage3(fileName3);

				}
				if (productMappingBean.getImg4() != null) {

					if (dir.exists()) {
						File img4 = new File(dir.getAbsolutePath() + File.separator + productMappingBean.getImg4());
						if (img4.exists()) {
							img4.delete();
						}
					}

					String fileName4 = "";
					try {
						fileName4 = SUPUtil.saveFileUnq(productImagesPath + File.separator, String.valueOf(groupCode),
								productMappingBean.getImg4());
					} catch (SUPBusinessException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					psmEntity.setImage4(fileName4);

				}
				if (productMappingBean.getImg5() != null) {

					if (dir.exists()) {
						File img5 = new File(dir.getAbsolutePath() + File.separator + productMappingBean.getImg5());
						if (img5.exists()) {
							img5.delete();
						}
					}

					String fileName5 = "";
					try {
						fileName5 = SUPUtil.saveFileUnq(productImagesPath + File.separator, String.valueOf(groupCode),
								productMappingBean.getImg5());
					} catch (SUPBusinessException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					psmEntity.setImage5(fileName5);

				}

				if (productMappingBean.getNewArrivalImg() != null) {
					dir = new File(productImagesPathNA + File.separator);
					if (dir.exists()) {
						File newArrival = new File(
								dir.getAbsolutePath() + File.separator + productMappingBean.getNewArrivalImg());
						if (newArrival.exists()) {
							newArrival.delete();
						}
					}

					String fileNameNA = "";
					try {
						fileNameNA = SUPUtil.saveFileUnq(productImagesPathNA + File.separator,
								String.valueOf(groupCode), productMappingBean.getNewArrivalImg());
					} catch (SUPBusinessException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					psmEntity.setNewArrivalImage(fileNameNA);

				}

			}
			// if(productMappingBean.getImg1() == null && productMappingBean.getImg2() ==
			// null && productMappingBean.getImg3() == null && productMappingBean.getImg4()
			// == null && productMappingBean.getImg5() == null) {
			// return "Please Upload Atleast One Image ";
			// }
			if (productMappingBean.getImg1() != null) {
				String imageName1 = productMappingBean.getImg1().getOriginalFilename();
				String replace1 = imageName1.replace('.', '~');
				String[] split1 = replace1.split("~");
				String ext = split1[1];
//            if(ext=="gif" || ext=="GIF" || ext=="PDF" || ext=="pdf" || ext=="XLSX" || ext=="xlsx")
//            {
//            	return "Please Upload  Photograph 1 with type 'jpg','bmp','png','jpeg' only" ;
//            }
				if ("gif".equalsIgnoreCase(ext) || "GIF".equalsIgnoreCase(ext) || "PDF".equalsIgnoreCase(ext)
						|| "pdf".equalsIgnoreCase(ext) || "XLSX".equalsIgnoreCase(ext)
						|| "xlsx".equalsIgnoreCase(ext)) {
					return "Please Upload Photograph 1 with type 'jpg','bmp','png','jpeg' only";
				}

			}
			if (productMappingBean.getImg2() != null) {
				String imageName2 = productMappingBean.getImg2().getOriginalFilename();
				String replace2 = imageName2.replace('.', '~');
				String[] split2 = replace2.split("~");
				String ext2 = split2[1];
//            if(ext2=="gif" || ext2=="GIF" || ext2=="PDF" || ext2=="pdf" || ext2=="XLSX" || ext2=="xlsx")
//            {
//            	return "Please Upload  Photograph 2 with type 'jpg','bmp','png','jpeg' only" ;
//            }
				if ("gif".equalsIgnoreCase(ext2) || "GIF".equalsIgnoreCase(ext2) || "PDF".equalsIgnoreCase(ext2)
						|| "pdf".equalsIgnoreCase(ext2) || "XLSX".equalsIgnoreCase(ext2)
						|| "xlsx".equalsIgnoreCase(ext2)) {
					return "Please Upload Photograph 2 with type 'jpg','bmp','png','jpeg' only";
				}

			}
			if (productMappingBean.getImg3() != null) {
				String imageName3 = productMappingBean.getImg3().getOriginalFilename();
				String replace3 = imageName3.replace('.', '~');
				String[] split3 = replace3.split("~");
				String ext3 = split3[1];
//            if(ext3=="gif" || ext3=="GIF" || ext3=="PDF" || ext3=="pdf" || ext3=="XLSX" || ext3=="xlsx")
//            {
//            	return "Please Upload  Photograph 3 with type 'jpg','bmp','png','jpeg' only" ;
//            }
				if ("gif".equalsIgnoreCase(ext3) || "GIF".equalsIgnoreCase(ext3) || "PDF".equalsIgnoreCase(ext3)
						|| "pdf".equalsIgnoreCase(ext3) || "XLSX".equalsIgnoreCase(ext3)
						|| "xlsx".equalsIgnoreCase(ext3)) {
					return "Please Upload Photograph 3 with type 'jpg','bmp','png','jpeg' only";
				}

			}
			if (productMappingBean.getImg4() != null) {
				String imageName4 = productMappingBean.getImg4().getOriginalFilename();
				String replace4 = imageName4.replace('.', '~');
				String[] split4 = replace4.split("~");
				String ext4 = split4[1];
//            if(ext4=="gif" || ext4=="GIF" || ext4=="PDF" || ext4=="pdf" || ext4=="XLSX" || ext4=="xlsx")
//            {
//            	return "Please Upload  Photograph 4 with type 'jpg','bmp','png','jpeg' only" ;
//            }
				if ("gif".equalsIgnoreCase(ext4) || "GIF".equalsIgnoreCase(ext4) || "PDF".equalsIgnoreCase(ext4)
						|| "pdf".equalsIgnoreCase(ext4) || "XLSX".equalsIgnoreCase(ext4)
						|| "xlsx".equalsIgnoreCase(ext4)) {
					return "Please Upload Photograph 4 with type 'jpg','bmp','png','jpeg' only";
				}
			}
			if (productMappingBean.getImg5() != null) {
				String imageName5 = productMappingBean.getImg5().getOriginalFilename();
				String replace5 = imageName5.replace('.', '~');
				String[] split5 = replace5.split("~");
				String ext5 = split5[1];
//            if(ext5=="gif" || ext5=="GIF" || ext5=="PDF" || ext5=="pdf" || ext5=="XLSX" || ext5=="xlsx")
//            {
//            	return "Please Upload  Photograph 5 with type 'jpg','bmp','png','jpeg' only" ;
//            }
				if ("gif".equalsIgnoreCase(ext5) || "GIF".equalsIgnoreCase(ext5) || "PDF".equalsIgnoreCase(ext5)
						|| "pdf".equalsIgnoreCase(ext5) || "XLSX".equalsIgnoreCase(ext5)
						|| "xlsx".equalsIgnoreCase(ext5)) {
					return "Please Upload Photograph 5 with type 'jpg','bmp','png','jpeg' only";
				}
			}
			if (productMappingBean.getNewArrivalImg() != null) {
				String imageNameNA = productMappingBean.getNewArrivalImg().getOriginalFilename();

				String replaceNA = imageNameNA.replace('.', '~');
				String[] splitNA = replaceNA.split("~");
				String extNA = splitNA[1];
//				if (extNA == "gif" || extNA == "GIF" || extNA == "PDF" || extNA == "pdf" || extNA == "XLSX" || extNA == "xlsx") {
//					return "Please Upload Banner New Arrival Photograph with type 'jpg','bmp','png','jpeg' only";
//				}
				if ("gif".equalsIgnoreCase(extNA) || "GIF".equalsIgnoreCase(extNA) || "PDF".equalsIgnoreCase(extNA)
						|| "pdf".equalsIgnoreCase(extNA) || "XLSX".equalsIgnoreCase(extNA)
						|| "xlsx".equalsIgnoreCase(extNA)) {
					return "Please Upload Banner New Arrival Photograph with type 'jpg','bmp','png','jpeg' only";
				}
			}

			ProductSupplierMapping psmEntityDB = supplierProductMappingRepository.save(psmEntity);
			productSupplierAttributeRepository.deleteByProductSupplierMapping(psmEntity);
			List<ProductSupplierAttribute> pmaList = new ArrayList<>();
			if (productMappingBean.getAttribute1() != null && productMappingBean.getAttributeValue1() != null) {
				ProductSupplierAttribute pma = new ProductSupplierAttribute();
				pma.setAttributeName(productMappingBean.getAttribute1());
				pma.setAttributeValue(productMappingBean.getAttributeValue1());
				pma.setProductSupplierMapping(psmEntityDB);
				pmaList.add(pma);
			}
			if (productMappingBean.getAttribute2() != null && productMappingBean.getAttributeValue2() != null) {
				ProductSupplierAttribute pma = new ProductSupplierAttribute();
				pma.setAttributeName(productMappingBean.getAttribute2());
				pma.setAttributeValue(productMappingBean.getAttributeValue2());
				pma.setProductSupplierMapping(psmEntityDB);
				pmaList.add(pma);
			}
			if (productMappingBean.getAttribute3() != null && productMappingBean.getAttributeValue3() != null) {
				ProductSupplierAttribute pma = new ProductSupplierAttribute();
				pma.setAttributeName(productMappingBean.getAttribute3());
				pma.setAttributeValue(productMappingBean.getAttributeValue3());
				pma.setProductSupplierMapping(psmEntityDB);
				pmaList.add(pma);
			}
			if (productMappingBean.getAttribute4() != null && productMappingBean.getAttributeValue4() != null) {
				ProductSupplierAttribute pma = new ProductSupplierAttribute();
				pma.setAttributeName(productMappingBean.getAttribute4());
				pma.setAttributeValue(productMappingBean.getAttributeValue4());
				pma.setProductSupplierMapping(psmEntityDB);
				pmaList.add(pma);
			}
			if (productMappingBean.getAttribute5() != null && productMappingBean.getAttributeValue5() != null) {
				ProductSupplierAttribute pma = new ProductSupplierAttribute();
				pma.setAttributeName(productMappingBean.getAttribute5());
				pma.setAttributeValue(productMappingBean.getAttributeValue5());
				pma.setProductSupplierMapping(psmEntityDB);
				pmaList.add(pma);
			}
			if (productMappingBean.getAttribute6() != null && productMappingBean.getAttributeValue6() != null) {
				ProductSupplierAttribute pma = new ProductSupplierAttribute();
				pma.setAttributeName(productMappingBean.getAttribute6());
				pma.setAttributeValue(productMappingBean.getAttributeValue6());
				pma.setProductSupplierMapping(psmEntityDB);
				pmaList.add(pma);
			}
			if (productMappingBean.getAttribute7() != null && productMappingBean.getAttributeValue7() != null) {
				ProductSupplierAttribute pma = new ProductSupplierAttribute();
				pma.setAttributeName(productMappingBean.getAttribute7());
				pma.setAttributeValue(productMappingBean.getAttributeValue7());
				pma.setProductSupplierMapping(psmEntityDB);
				pmaList.add(pma);
			}
			if (productMappingBean.getAttribute8() != null && productMappingBean.getAttributeValue8() != null) {
				ProductSupplierAttribute pma = new ProductSupplierAttribute();
				pma.setAttributeName(productMappingBean.getAttribute8());
				pma.setAttributeValue(productMappingBean.getAttributeValue8());
				pma.setProductSupplierMapping(psmEntityDB);
				pmaList.add(pma);
			}
			if (productMappingBean.getAttribute9() != null && productMappingBean.getAttributeValue9() != null) {
				ProductSupplierAttribute pma = new ProductSupplierAttribute();
				pma.setAttributeName(productMappingBean.getAttribute9());
				pma.setAttributeValue(productMappingBean.getAttributeValue9());
				pma.setProductSupplierMapping(psmEntityDB);
				pmaList.add(pma);
			}
			if (productMappingBean.getAttribute10() != null && productMappingBean.getAttributeValue10() != null) {
				ProductSupplierAttribute pma = new ProductSupplierAttribute();
				pma.setAttributeName(productMappingBean.getAttribute10());
				pma.setAttributeValue(productMappingBean.getAttributeValue10());
				pma.setProductSupplierMapping(psmEntityDB);
				pmaList.add(pma);
			}

			try {

				if (pmaList.size() >= 1)
					productSupplierAttributeRepository.saveAll(pmaList);

			} catch (Exception e) {
				return "Error to Save";
			}

		}

		return null;
	}

	// palak
	@Override
	public ProductMasterDTO get(Long id) {

		Optional<ProductMaster> pm = productMasterRepository.findById(id);
		if (pm.isEmpty()) {
			throw new RuntimeException("Product Master not found: " + id);
		}

		return ProductMasterMapper.toDTO(pm.get());
	}

	@Override
	public CategoryWiseProductsDto getAllProductsOfCategory(String categoryId) {

		Long catId = Long.parseLong(categoryId);

		// STEP 1: Fetch selected category
		Optional<Category> mainCategory = categoryRepository.findById(catId);

		// STEP 2: Get all sub category ids
		List<Long> allCategoryIds = new ArrayList<>();
		allCategoryIds.add(catId);
		fetchSubCategoryIds(catId, allCategoryIds);

		// STEP 3: Fetch products
		List<ProductMaster> productList = productMasterRepository.findByCategoryIds(allCategoryIds);

		// STEP 4: Convert ProductMaster → ProductMasterDTO
		List<ProductMasterDTO> dtoList = productList.stream().map(pm -> {
			ProductMasterDTO dto = new ProductMasterDTO();

			dto.setId(pm.getId());
			dto.setProductName(pm.getProductName());
			dto.setHindiName(pm.getProductNameHindi());
			dto.setCategoryId(pm.getCategory().getId());
			dto.setCategoryName(pm.getCategory().getCategoryName());
			dto.setCategoryNameHindi(pm.getCategory().getCategoryNameHindi());
			dto.setDefaultAmount(pm.getDefaultAmount());
			dto.setMetaTitle(pm.getMetaTitle());
			dto.setMetaDescription(pm.getMetaDescription());
			dto.setMetaKeywords(pm.getMetaKeywords());
			dto.setIsEnabled(pm.getIsEnabled());
			dto.setIsShg(pm.getIsSHG());

			return dto;
		}).collect(Collectors.toList());

		// STEP 5: Final Response
		CategoryWiseProductsDto response = new CategoryWiseProductsDto();
		if(mainCategory.isPresent()) {
			response.setCategoryId(mainCategory.get().getId());
			response.setCategoryName(mainCategory.get().getCategoryName());
			response.setCategoryNameHindi(mainCategory.get().getCategoryNameHindi());
		}
		
		response.setProducts(dtoList);

		return response;
	}

	// Recursive fetch children
	private void fetchSubCategoryIds(Long parentId, List<Long> categoryList) {
		List<Category> children = categoryRepository.findByParentId(parentId);

		for (Category child : children) {
			categoryList.add(child.getId());
			fetchSubCategoryIds(child.getId(), categoryList);
		}
	}

	@Override
	public CategoryWiseInventoryProductsDto getInventoryProductsOfCategory(Long categoryId, List<Long> subCategoryIds,
			List<Long> productMasterIds, int page, int size) {
		if (page < 0)
			page = 0;
		if (size < 1)
			size = 1;
		if (size > 500)
			size = 500;

		Optional<Category> o = categoryRepository.findById(categoryId);

		List<Object[]> rows = inventoryDao.fetchInventoryProducts(categoryId, subCategoryIds, productMasterIds, page,
				size);

		List<Long> inventoryIds = rows.stream().map(r -> r[0] == null ? null : ((Number) r[0]).longValue())
				.filter(Objects::nonNull).collect(Collectors.toList());

		Map<Long, Object[]> ratingMap = new HashMap<>();

		if (!inventoryIds.isEmpty()) {
			List<Object[]> ratingData = productFeedbackRepository.findRatingsByInventoryIds(inventoryIds);

			for (Object[] row : ratingData) {
				Long inventoryId = (Long) row[0];
				Double avg = (Double) row[1];
				Long count = (Long) row[2];

				ratingMap.put(inventoryId, new Object[] { avg, count });
			}
		}

		long total = inventoryDao.countInventoryProducts(categoryId, subCategoryIds, productMasterIds);

		int totalPages = (int) Math.ceil(total / (double) size);

		List<InventoryProductDTO> out = new ArrayList<>();

		for (Object[] r : rows) {
			InventoryProductDTO d = new InventoryProductDTO();
			int i = 0;

			d.inventoryId = r[i] == null ? null : ((Number) r[i]).longValue();
			i++;
			d.productMasterId = r[i] == null ? null : ((Number) r[i]).longValue();
			i++;
			d.productName = (String) r[i];
			i++;
			d.hindiName = (String) r[i];
			i++;

			d.categoryId = r[i] == null ? null : ((Number) r[i]).longValue();
			i++;
			d.categoryName = (String) r[i];
			i++;
			d.categoryNameHindi = (String) r[i];
			i++;

			d.subCategoryId = r[i] == null ? null : ((Number) r[i]).longValue();
			i++;
			d.subCategoryName = (String) r[i];
			i++;
			d.subCategoryNameHindi = (String) r[i];
			i++;

			d.salePrice = r[i] == null ? null : ((Number) r[i]).doubleValue();
			i++;
			d.quantityAvailable = r[i] == null ? 0d : ((Number) r[i]).doubleValue();
			i++;

			d.msp = r[i] == null ? null : ((Number) r[i]).doubleValue();
			i++;
			d.mrp = r[i] == null ? null : ((Number) r[i]).doubleValue();
			i++;
			d.discountAmount = r[i] == null ? null : ((Number) r[i]).doubleValue();
			i++;
			d.gstCgstAmount = r[i] == null ? null : ((Number) r[i]).doubleValue();
			i++;
			d.gstSgstAmount = r[i] == null ? null : ((Number) r[i]).doubleValue();
			i++;
			d.gstIgstAmount = r[i] == null ? null : ((Number) r[i]).doubleValue();
			i++;
			d.gstTotalAmount = r[i] == null ? null : ((Number) r[i]).doubleValue();
			i++;
			// d.discountPercent = r[i] == null ? null : ((Number) r[i]).doubleValue(); i++;
			d.discountPercent = r[i] == null ? null : ((Number) r[i]).doubleValue();
			i++;
			// -------- Derived pricing for customer UI (same as /api/inventory) --------
			Double mrp = d.mrp == null ? 0d : d.mrp;
			Double gstTotal = d.gstTotalAmount == null ? 0d : d.gstTotalAmount;
			Double discountAmount = d.discountAmount == null ? 0d : d.discountAmount;

			Double mrpWithGst = mrp + gstTotal;
			boolean hasDiscount = discountAmount > 0;

			d.mrpWithGst = BigDecimal.valueOf(mrpWithGst).setScale(2, RoundingMode.HALF_UP).doubleValue();
			d.hasDiscount = hasDiscount;

			d.supplierId = (String) r[i];
			i++;

			d.imageUrl1 = (String) r[i];
			i++;
			d.imageUrl2 = (String) r[i];
			i++;
			d.imageUrl3 = (String) r[i];
			i++;
			d.imageUrl4 = (String) r[i];
			i++;
			d.imageUrl5 = (String) r[i];
			i++;
			d.shgGroupName = (String) r[i];
			i++;
			d.districtName = (String) r[i];
			i++;
			d.flipkartProductLink = (String) r[i];
			i++;
			d.amazonProductLink = (String) r[i];
			i++;
			d.otherEcommerceLink = (String) r[i];
			i++;

			if (hasText(d.imageUrl1))
				d.images.add(d.imageUrl1);
			if (hasText(d.imageUrl2))
				d.images.add(d.imageUrl2);
			if (hasText(d.imageUrl3))
				d.images.add(d.imageUrl3);
			if (hasText(d.imageUrl4))
				d.images.add(d.imageUrl4);
			if (hasText(d.imageUrl5))
				d.images.add(d.imageUrl5);

			Object[] rating = ratingMap.get(d.inventoryId);

			if (rating != null) {
				d.avgRating = (Double) rating[0];
				d.totalReviews = (Long) rating[1];
			} else {
				d.avgRating = 0.0;
				d.totalReviews = 0L;
			}

			out.add(d);
		}

		CategoryWiseInventoryProductsDto resp = new CategoryWiseInventoryProductsDto();
		Category mainCategory = null;
		if(o.isPresent()) {
			mainCategory = o.get();
		}
		resp.categoryId = (mainCategory != null ? mainCategory.getId() : categoryId);
		resp.categoryName = (mainCategory != null ? mainCategory.getCategoryName() : null);
		resp.categoryNameHindi = (mainCategory != null ? mainCategory.getCategoryNameHindi() : null);
		resp.products = out;
		resp.page = page;
		resp.size = size;
		resp.totalElements = total;
		resp.totalPages = totalPages;

		return resp;
	}

	// ********************rakesh**********************************
	@Override
	public List<ProductMasterBean> getProductMasterListByCategoryId(Long categoryId) {
		List<ProductMaster> productList = new ArrayList<>();
		List<ProductMasterBean> productMasterBeanList = new ArrayList<>();

		productList = productMasterRepository.findByCategory_Id(categoryId);
		// System.out.println("product list category ........ "+productList);
		productMasterBeanList = convertProductMasterEntityToBean(productList);
		// System.out.println("product list category ........ "+productMasterBeanList);
		return productMasterBeanList;

	}

	@Override
	public List<DistrictProductCountDto> getDistrictWiseProductCounts(String userType, Long demoId) {
		Long districtId = null;
		Long blockId = null;

		if (userType.equals("District")) {
			districtId = demoId;
			blockId = null;
			logger.info("blockId is: {}", blockId);
			logger.info("districtId is: {}", districtId);
		} else if (userType.equals("Block")) {
			blockId = demoId;
			districtId = null;
			logger.info("blockId is: {}", blockId);
			logger.info("districtId is: {}", districtId);
		} else {
			blockId = null;
			districtId = null;
			logger.info("blockId is: {}", blockId);
			logger.info("districtId is: {}", districtId);
		}

		return productMasterRepository.getProductCountByDistrict(districtId, blockId);

	}

	@Override
	public List<DistrictProductCountDto> getSHGDistrictWiseProductCounts(Long sHGCODE) {

		return productMasterRepository.getShgProductCountByDistrict(sHGCODE);
	}
}
