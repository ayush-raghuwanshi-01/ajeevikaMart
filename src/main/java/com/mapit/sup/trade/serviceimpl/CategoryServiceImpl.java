package com.mapit.sup.trade.serviceimpl;

import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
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

import com.mapit.sup.bean.ResponseObject;
import com.mapit.sup.constants.Constants;
import com.mapit.sup.exception.SUPBusinessException;
import com.mapit.sup.trade.bean.ActivityCategoryBean;
import com.mapit.sup.trade.bean.CategoryBean;
import com.mapit.sup.trade.bean.ListBean;
import com.mapit.sup.trade.bean.RequirementStatusBean;
import com.mapit.sup.trade.entity.ActivityCategory;
import com.mapit.sup.trade.entity.ActivitySubCategory;
import com.mapit.sup.trade.entity.Category;
import com.mapit.sup.trade.entity.RequirementStatus;
import com.mapit.sup.trade.repository.ActivityCategoryRepository;
import com.mapit.sup.trade.repository.ActivitySubCategoryRepository;
import com.mapit.sup.trade.repository.CategoryRepository;
import com.mapit.sup.trade.repository.ProductMasterRepository;
import com.mapit.sup.trade.repository.RequirementStatusRepository;
import com.mapit.sup.trade.service.CategoryService;
import com.mapit.sup.util.SUPUtil;

import jakarta.servlet.http.HttpServletRequest;

@Service
public class CategoryServiceImpl implements CategoryService {

	public static final Logger logger = LoggerFactory.getLogger(CategoryServiceImpl.class);
	@Value("${document.upload.productImages}")
	private String productImagesPath;
	@Value("${document.upload.categoryImages}")
	private String categoryImagesPath;
	@Autowired
	RequirementStatusRepository requirementStatusRepository;
	@Autowired
	private CategoryRepository categoryRepository;
	@Autowired
	private ProductMasterRepository productMasterRepository;
	@Autowired
	private ModelMapper modelMapper;	
	@Autowired
	private ActivityCategoryRepository activityCategoryRepository;
	@Autowired
	private ActivitySubCategoryRepository activitySubCategoryRepository;

	private static final int FEATURED_YES = 1;
	private static final int FEATURED_NO = 0;

	private boolean isValidFeatured(Integer value) {
		return value == null || value == FEATURED_YES || value == FEATURED_NO;
	}
//	@Override
//	public ResponseObject addCategory(HttpServletRequest request, CategoryBean bean) throws Exception {
//		ResponseObject responseObject = new ResponseObject();
//		try {
//			Category category = modelMapper.map(bean, Category.class);
//			category.setParentId(bean.getType() == 0 ? 0L : bean.getParentId());
//			category.setIsSHG("Yes");
//			if(bean.getIsFeatured().equals(2)) {
//				category.setIsFeatured(1);
//			}
//			else if(bean.getIsFeatured().equals(3)) {
//				category.setIsFeatured(0);
//			}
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
//			categoryRepository.save(category);
//			responseObject.setSuccessMessage("Category added successfully");
//			logger.info("Category added successfully {}", category.getId());
//		} catch (Exception e) {
//			logger.error("Error in add category {}", e);
//		}
//		return responseObject;
//
//	}

	@Override
	public ResponseObject addCategory(HttpServletRequest request, CategoryBean bean) throws Exception {

		ResponseObject responseObject = new ResponseObject();

		try {
			if (!isValidFeatured(bean.getIsFeatured())) {
				responseObject.setErrorMessage("Invalid value for Feature Category");
				return responseObject;
			}
			Category category = modelMapper.map(bean, Category.class);

			Long parentId = Optional.ofNullable(bean.getType()).filter(t -> t == 0).map(t -> 0L)
					.orElse(Optional.ofNullable(bean.getParentId()).orElse(0L));

			category.setParentId(parentId);

			category.setIsSHG(Optional.ofNullable(bean.getIsSHG()).orElse("Yes"));

			Optional.ofNullable(bean.getIsFeatured()).ifPresent(category::setIsFeatured);

			int requestedOrder = Optional.ofNullable(bean.getOrderBy()).orElse(0);

			List<Category> siblings = categoryRepository.findByParentIdAndIsEnabled(parentId, "Active");

			int maxOrder = siblings.stream().mapToInt(Category::getOrderBy).max().orElse(1);

			int finalOrder = (requestedOrder <= 0 || requestedOrder > maxOrder) ? maxOrder + 1 : requestedOrder;

			if (finalOrder != maxOrder + 1) {
				siblings.stream().filter(s -> s.getOrderBy() >= finalOrder).forEach(s -> {
					s.setOrderBy(s.getOrderBy() + 1);
					categoryRepository.save(s);
				});
			}

			category.setOrderBy(finalOrder);
			category.setHsnCode(bean.getHsnCode());
			category.setIgst(bean.getIgst());
			category.setCgst(bean.getCgst());
			category.setSgst(bean.getSgst());
			
			Optional.ofNullable(bean.getImg1()).filter(img -> !img.isEmpty()).ifPresent(img -> {
//				File dir = new File(categoryImagesPath + File.separator + bean.getCategoryName());
				File dir = new File(categoryImagesPath + File.separator);
				if (!dir.exists())
					dir.mkdirs();

				try {
					String fileName = SUPUtil.saveFileUnq(categoryImagesPath + File.separator, bean.getCategoryName(),
							img);
					category.setDefaultImage(fileName);
				} catch (SUPBusinessException e) {
					logger.error("Image upload failed", e);
				}
			});

			categoryRepository.save(category);

			responseObject.setSuccessMessage("Category added successfully");
			logger.info("Category added | id={} | parentId={} | orderBy={}", category.getId(), parentId, finalOrder);

		} catch (Exception e) {
			logger.error("Error in addCategory", e);
			responseObject.setErrorMessage("Failed to add category");
		}

		return responseObject;
	}
	@Override
	public List<CategoryBean> fetchParentCategories() {
		try {
			return categoryRepository.findByParentIdAndIsEnabledOrderByCategoryNameAsc(0L,Constants.STATUS_ACTIVE).stream().map(category -> modelMapper.map(category, CategoryBean.class))
					.collect(Collectors.toList());
		} catch (Exception e) {
			logger.error("An exception occurred.", e);
			return null;
		}
	}
	@Override
	public List<ActivityCategoryBean> fetchParentActivityCategories() {
		try {
			
			return activityCategoryRepository.findByStatusOrderByCategoryNameAsc(Constants.STATUS_ACTIVE).stream().map(category -> modelMapper.map(category, ActivityCategoryBean.class))
					.collect(Collectors.toList());
		} catch (Exception e) {
			logger.error("An exception occurred.", e);
			return null;
		}
	}
	@Override
	public List<RequirementStatusBean> fetchRequirementStatus() {
		try {
			List<RequirementStatus> entityList = requirementStatusRepository.findAll();
			//List<RequirementStatus> entityList = List<RequirementStatus>;
			List<RequirementStatusBean> d  = entityList.stream().map(category -> modelMapper.map(category, RequirementStatusBean.class))
					.collect(Collectors.toList());
			return d;
		} catch (Exception e) {
			logger.error("An exception occurred.", e);
			return null;
		}
	}
	@Override
	public ListBean getAllCategories(Pageable pageable, String name, String status) {
		ListBean bean = null;
		/*
		 * if ("".equals(parentId)) { parentId = null; }
		 */
		if ("".equals(status)) {
			status = null;
		}
		try {
			Page<Category> categories = null;
			
			
			 if(!StringUtils.isEmpty(status) && status.equals("parent") && !StringUtils.isEmpty(name) ) {
				categories = categoryRepository.findByCategoryNameAndParentId(pageable,name, 0l);
			}
			else if(!StringUtils.isEmpty(status) && status.equals("child") && !StringUtils.isEmpty(name) ) {
				categories = categoryRepository.findByCategoryNameAndParentIdNot(pageable,name, 0l);
			}
			else if(!StringUtils.isEmpty(status) && status.equals("parent")) {
					categories = categoryRepository.findByParentId(pageable, 0l);
				}
				else if(!StringUtils.isEmpty(status) && status.equals("child")) {
					categories = categoryRepository.findByParentIdNot(pageable, 0l);
				}
			else if (!StringUtils.isEmpty(name)) {
					categories = categoryRepository.findByCategoryName(pageable, name);
				}
			 else {
				categories = categoryRepository.findAll(pageable);
			}
			if (categories != null) {
				List<Category> entityList = categories.getContent();
				bean = new ListBean();
				bean.setiTotalDisplayRecords(categories.getTotalElements());
				bean.setiTotalRecords(categoryRepository.count());
				List<CategoryBean> d  = entityList.stream().map(category -> modelMapper.map(category, CategoryBean.class))
						.collect(Collectors.toList());
				List<CategoryBean> list = new ArrayList<CategoryBean>();
				Long index = (long) (pageable.getPageNumber() * pageable.getPageSize());
				for(CategoryBean bean1 : d) {
					index = index+1;
				    if(bean1.getDefaultImage() != null) {
				    	String imageUrl = "/category-images/"
				    	      
				    	        + bean1.getDefaultImage();
				    	
//				        String imageUrl = "/category-images/"
//				                + bean1.getCategoryName()
//				                + "/"
//				                + bean1.getDefaultImage();

				        bean1.setDefaultImage(imageUrl);
				    }
					bean1.setIndex(index);
					if(bean1.getParentId()==0) {
						bean1.setCategorySubCategory("Parent");
					}
					else if(bean1.getParentId()!=0) {
						bean1.setCategorySubCategory("Child");	
					}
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
	public List<CategoryBean> getAllChildCategories(Long parentId) {
		List<Category> categoryList = categoryRepository.findByParentIdAndIsSHG(parentId,"Yes");
		System.out.println(categoryList.size()+"Size");
		List<CategoryBean> parentList = categoryList.stream()
													.map(category -> modelMapper.map(category, CategoryBean.class))
													.filter(c -> c.getIsEnabled().equals(Constants.STATUS_ACTIVE))
													.sorted(Comparator.comparing(CategoryBean::getCategoryName))
													.collect(Collectors.toList());
		
		return parentList;
	}
	
	
	@Override
	public List<CategoryBean> getAllParentCategories() {
		List<Category> categoryList = categoryRepository.findByParentIdAndIsSHG(0L,"Yes");
		List<CategoryBean> parentList = categoryList.stream()
													.map(category -> modelMapper.map(category, CategoryBean.class))
													.filter(c -> c.getParentId()==0 && c.getIsEnabled().equals(Constants.STATUS_ACTIVE))
													.sorted(Comparator.comparing(CategoryBean::getCategoryName))
													.collect(Collectors.toList());
		
		return parentList;
	}
	
	

	@Override
	public List<CategoryBean> getAllCategoriesWithChild() {

	    List<Category> categoryList = categoryRepository.findAll();

	    List<CategoryBean> parentList = categoryList.stream()
	            .map(category -> modelMapper.map(category, CategoryBean.class))
	            .filter(c -> c.getParentId() != null
	                    && c.getParentId() == 0
	                    && Constants.STATUS_ACTIVE.equals(c.getIsEnabled()))
	            .sorted(Comparator.comparing(CategoryBean::getOrderBy))
	            .collect(Collectors.toList());

	    parentList.forEach(cat -> {

	        // Set parent category image path
	        if (cat.getDefaultImage() != null
	                && !cat.getDefaultImage().isEmpty()) {

	            cat.setDefaultImage(
	                    "/category-images/" + cat.getDefaultImage());
	        }

	        logger.info("Parent category image path: {}", cat.getDefaultImage());

	        List<CategoryBean> childList = categoryList.stream()
	                .filter(c -> c.getParentId() != null
	                        && c.getParentId().equals(cat.getId()))
	                .filter(c -> Constants.STATUS_ACTIVE.equals(c.getIsEnabled()))
	                .map(category -> {

	                    CategoryBean child =
	                            modelMapper.map(category, CategoryBean.class);

	                    if (child.getDefaultImage() != null
	                            && !child.getDefaultImage().isEmpty()) {

	                        
	                        if (!child.getDefaultImage()
	                                .startsWith("/category-images/")) {

	                            child.setDefaultImage(
	                                    "/category-images/"
	                                            + child.getDefaultImage());
	                        }
	                    }

	                    return child;
	                })
	                .sorted(Comparator.comparing(CategoryBean::getOrderBy))
	                .collect(Collectors.toList());

	        cat.setChildList(childList);
	    });

	    return parentList;
	}


	@Override
	public CategoryBean getCategory(String id) {
		
		CategoryBean Bean = null;
		Optional<Category> cat=categoryRepository.findById(Long.parseLong(id));
		if(cat.isPresent())
		{
			Bean = categoryEntityToBean(cat.get());
			//Bean.setListSrlmSHGMember(fetchSrlmSHGMemberByShgGroupCode(id));
			//size= Bean.getListSrlmSHGMember().size();
			//Bean.setSize(size);
		}
		return Bean;
	}

	public CategoryBean categoryEntityToBean(Category entity) {
		CategoryBean bean = new CategoryBean();
		bean.setId(entity.getId());
		bean.setCategoryName(entity.getCategoryName());
		if(entity.getParentId().equals(0l)) {
			bean.setType(0);
		}
		else if(entity.getParentId()!=0) {
			bean.setType(1);
		}
		if (entity.getIsFeatured() != null) {
			bean.setIsFeatured(entity.getIsFeatured());
		}
		bean.setDescription(entity.getDescription());
	bean.setIsEnabled(entity.getIsEnabled());
	bean.setMetaDescription(entity.getMetaDescription());
	bean.setMetaKeywords(entity.getMetaKeywords());
	bean.setMetaTitle(entity.getMetaTitle());
	bean.setCategoryNameHindi(entity.getCategoryNameHindi());
	bean.setDefaultImage(entity.getDefaultImage());
	bean.setParentId(entity.getParentId());
	String	baseUrl =   "/school/mpmart/downloadCatImg" + "/" + entity.getId();
	
	if (entity.getDefaultImage() != null) {
		bean.setImgStr1(baseUrl);
		//bean.setImgStr6(baseUrl + "/1");
	}
		return bean;
	}
//	@Override
//	public ResponseObject editCategory(HttpServletRequest request, CategoryBean bean) throws Exception {
//		ResponseObject responseObject = new ResponseObject();
//		try {
//			Category category = modelMapper.map(bean, Category.class);
//		if(bean.getParentId()==null) {
//			category.setParentId(0l);
//		}
//		else if(bean.getParentId()!=null) {
//			category.setParentId(bean.getParentId());
//		}
//			
//			category.setIsSHG("Yes");
//			if(bean.getIsFeatured().equals(2)) {
//				category.setIsFeatured(1);
//			}
//			else if(bean.getIsFeatured().equals(3)) {
//				category.setIsFeatured(0);
//			}
//		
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
//			categoryRepository.save(category);
//			responseObject.setSuccessMessage("Category added successfully");
//			logger.info("Category added successfully {}", category.getId());
//		} catch (Exception e) {
//			logger.error("Error in add category {}", e);
//		}
//		return responseObject;
//
//	}
	
	@Override
	public ResponseObject editCategory(HttpServletRequest request, CategoryBean bean) throws Exception {

		ResponseObject responseObject = new ResponseObject();

		try {

			Optional<Category> o = categoryRepository.findById(bean.getId());

			if (o.isEmpty()) {
				responseObject.setErrorMessage("Category not found");
				return responseObject;
			}
			Category existingCategory = o.get();

			if (!isValidFeatured(bean.getIsFeatured())) {
				responseObject.setErrorMessage("Invalid value for Feature Category");
				return responseObject;
			}
			boolean currentlyActive = "Active".equalsIgnoreCase(existingCategory.getIsEnabled());
			boolean requestInactive = bean.getIsEnabled() != null
					&& "Inactive".equalsIgnoreCase(bean.getIsEnabled());

			// Block Active → Inactive when any product is mapped under this cat/subcat (any status)
			if (currentlyActive && requestInactive
					&& hasMappedProducts(existingCategory.getId())) {
				responseObject.setErrorMessage(
						"Cannot inactive category: one or more products are mapped under this category/subcategory");
				return responseObject;
			}

			Long parentId = (bean.getType() != null && bean.getType() == 0) ? 0L
					: (bean.getParentId() != null ? bean.getParentId() : 0L);

			int oldOrder = existingCategory.getOrderBy();
			int newOrder = bean.getOrderBy() != null ? bean.getOrderBy() : oldOrder;

			// Sibling reorder only among Active categories (Inactive reactivation skips reshuffle)
			if (currentlyActive && newOrder != oldOrder) {

				List<Category> siblings = categoryRepository.findByParentIdAndIsEnabled(parentId, "Active");

				siblings.stream().filter(s -> !s.getId().equals(existingCategory.getId())).filter(s -> {
					int order = s.getOrderBy();
					return newOrder < oldOrder ? order >= newOrder && order < oldOrder
							: order <= newOrder && order > oldOrder;
				}).forEach(s -> {
					s.setOrderBy(newOrder < oldOrder ? s.getOrderBy() + 1 : s.getOrderBy() - 1);
					categoryRepository.save(s);
				});

				existingCategory.setOrderBy(newOrder);
			} else if (newOrder != oldOrder) {
				existingCategory.setOrderBy(newOrder);
			}

			existingCategory.setParentId(parentId);
			existingCategory.setCategoryName(bean.getCategoryName());
			existingCategory.setCategoryNameHindi(bean.getCategoryNameHindi());
			existingCategory.setDescription(bean.getDescription());
			existingCategory.setMetaTitle(bean.getMetaTitle());
			existingCategory.setMetaKeywords(bean.getMetaKeywords());
			existingCategory.setMetaDescription(bean.getMetaDescription());
			existingCategory.setIsEnabled(bean.getIsEnabled());
			existingCategory.setIsSHG("Yes");
			existingCategory.setHsnCode(bean.getHsnCode());
			existingCategory.setCgst(bean.getCgst());
			existingCategory.setSgst(bean.getSgst());
			existingCategory.setIgst(bean.getIgst());
			
			if (bean.getIsFeatured() != null) {
				existingCategory.setIsFeatured(bean.getIsFeatured());
			}

			if (bean.getImg1() != null && !bean.getImg1().isEmpty()) {
				File dir = new File(categoryImagesPath + File.separator + bean.getCategoryName());
				
				logger.info("Full directory path: {}", dir.getAbsolutePath());
				 logger.info("Configured categoryImagesPath: {}", categoryImagesPath);
//				if (!dir.exists())
//					dir.mkdirs();

				  if (!dir.exists()) {
			            boolean created = dir.mkdirs();
			            logger.info("Directory existed? false | Created? {}", created);
			        } else {
			            logger.info("Directory already exists");
			        }
				  
				  
				try {
					String fileName = SUPUtil.saveFileUnq(categoryImagesPath + File.separator, bean.getCategoryName(),
							bean.getImg1());
					logger.info("File saved successfully | FileName: {}", fileName);
					
					existingCategory.setDefaultImage(fileName);
				} catch (SUPBusinessException e) {
					  logger.error("SUPBusinessException during image upload", e);
					
				}
				catch (Exception e) {
			        logger.error("Unexpected error during image upload", e);
			    }
			}

			categoryRepository.save(existingCategory);
			logger.info("Saving category to DB | id={} | image={} | isEnabled={}", 
				    existingCategory.getId(), 
				    existingCategory.getDefaultImage(),
				    existingCategory.getIsEnabled());

			responseObject.setSuccessMessage("Category updated successfully");
			logger.info("Category updated | id={} | parentId={} | order {} → {}", existingCategory.getId(), parentId,
					oldOrder, existingCategory.getOrderBy());

		} catch (Exception e) {
			logger.error("Error in editCategory", e);
			responseObject.setErrorMessage("Failed to update category");
		}

		return responseObject;
	}

	/**
	 * True if this category or any of its child subcategories has at least one
	 * SHG product mapping (any status).
	 */
	private boolean hasMappedProducts(Long categoryId) {
		List<Long> categoryIds = new ArrayList<>();
		categoryIds.add(categoryId);
		List<Category> children = categoryRepository.findByParentId(categoryId);
		if (children != null) {
			for (Category child : children) {
				categoryIds.add(child.getId());
			}
		}
		long mappedCount = productMasterRepository.countMappedProductsByCategoryIds(categoryIds);
		logger.info("Mapped product count for categoryId={} (incl children) = {}", categoryId, mappedCount);
		return mappedCount > 0;
	}
	@Override
	public ListBean getAllActivityCategories(Pageable pageable, String name, String status, Long parentId) {
		ListBean bean = null;
		
		if ("".equals(status)) {
			status = null;
		}
		try {
			Page<ActivityCategory> categories = null;
			if (!StringUtils.isEmpty(name)) {
				categories = activityCategoryRepository.findByCategoryName(pageable, name);
			} else {
				categories = activityCategoryRepository.findAll(pageable);
			}
			if (categories != null) {
				List<ActivityCategory> entityList = categories.getContent();
				bean = new ListBean();
				bean.setiTotalDisplayRecords(categories.getTotalElements());
				bean.setiTotalRecords(activityCategoryRepository.count());
				List<ActivityCategoryBean> d  = entityList.stream().map(category -> modelMapper.map(category, ActivityCategoryBean.class))
						.collect(Collectors.toList());
				List<ActivityCategoryBean> list = new ArrayList<ActivityCategoryBean>();
				Long index = (long) (pageable.getPageNumber() * pageable.getPageSize());
				for(ActivityCategoryBean bean1 : d) {
					index = index+1;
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
	public ResponseObject addActivityCategory(HttpServletRequest request, ActivityCategoryBean bean) throws Exception {
		ResponseObject responseObject = new ResponseObject();
		try {
			
			if(bean.getType().equals(0+"")) {
				ActivityCategory category = modelMapper.map(bean, ActivityCategory.class);
				activityCategoryRepository.save(category);
				responseObject.setSuccessMessage("Category added successfully");
				logger.info("Category added successfully {}", category.getId());
			}
			if(bean.getType().equals(1+"")) {
				ActivitySubCategory subCategory = modelMapper.map(bean, ActivitySubCategory.class);
				if(bean.getParentId()!=null) {
					subCategory.setCategoryId(bean.getParentId()+"");
				}
				subCategory.setSubCategoryName(bean.getCategoryName());
				activitySubCategoryRepository.save(subCategory);
				responseObject.setSuccessMessage("Category added successfully");
				logger.info("Category added successfully {}", subCategory.getId());
			}
		
		} catch (Exception e) {
			logger.error("Error in add category {}", e);
		}
		return responseObject;

	}
	@Override
	public ActivityCategoryBean getActivityCategory(String id) {
		
		ActivityCategoryBean Bean = new ActivityCategoryBean();
		Optional<ActivityCategory> o=activityCategoryRepository.findById(Long.parseLong(id));
		if(o.isPresent())
		{
			ActivityCategory cat = o.get();
			Bean.setId(cat.getId());
			Bean.setCategoryName(cat.getCategoryName());
			Bean.setType("0");	
			Bean.setParentId(cat.getId());
			Bean.setDescription(cat.getDescription());
			Bean.setMetaDescription(cat.getMetaDescription());
			Bean.setMetaKeywords(cat.getMetaKeywords());
			Bean.setMetaTitle(cat.getMetaTitle());
			Bean.setStatus(cat.getStatus());
			//Bean = categoryEntityToBean(cat);
			//Bean.setListSrlmSHGMember(fetchSrlmSHGMemberByShgGroupCode(id));
			//size= Bean.getListSrlmSHGMember().size();
			//Bean.setSize(size);
		}
		return Bean;
	}


	
	@Override
	public ResponseObject updateActivityCategory(HttpServletRequest request, ActivityCategoryBean bean) {
	    ResponseObject responseObject = new ResponseObject();

	    try {
	        if ("0".equals(bean.getType())) { 

	           
	            Optional<ActivityCategory> optCat = activityCategoryRepository.findById(bean.getId());

	            if (!optCat.isPresent()) {
	                responseObject.setErrorMessage("Category not found");
	                return responseObject;
	            }

	            ActivityCategory category = optCat.get();

	            category.setCategoryName(bean.getCategoryName());
	            category.setDescription(bean.getDescription());
	            category.setStatus(bean.getStatus());

	            category.setMetaTitle(bean.getMetaTitle());
	            category.setMetaKeywords(bean.getMetaKeywords());
	            category.setMetaDescription(bean.getMetaDescription());


	            activityCategoryRepository.save(category);

	            responseObject.setSuccessMessage("Category updated successfully");
	            logger.info("Category updated successfully {}", category.getId());

	        } else {
	            responseObject.setErrorMessage("Invalid type for update");
	        }

	    } catch (Exception e) {
	        logger.error("Error updating category", e);
	        responseObject.setErrorMessage("Error updating category");
	    }

	    return responseObject;
	}


	
}
