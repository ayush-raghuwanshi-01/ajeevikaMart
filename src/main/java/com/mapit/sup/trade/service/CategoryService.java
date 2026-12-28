package com.mapit.sup.trade.service;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.data.domain.Pageable;

import com.mapit.sup.bean.ResponseObject;
import com.mapit.sup.trade.bean.ActivityCategoryBean;
import com.mapit.sup.trade.bean.CategoryBean;
import com.mapit.sup.trade.bean.ListBean;
import com.mapit.sup.trade.bean.RequirementStatusBean;


public interface CategoryService {
	
	List<CategoryBean> fetchParentCategories();
	List<ActivityCategoryBean> fetchParentActivityCategories();
	List<RequirementStatusBean> fetchRequirementStatus();
	ResponseObject addCategory(HttpServletRequest request, CategoryBean assetBean) throws Exception;
	ResponseObject editCategory(HttpServletRequest request, CategoryBean assetBean) throws Exception;
	
	ListBean getAllCategories(Pageable pageable, String searchBoxVal, String status);
	ListBean getAllActivityCategories(Pageable pageable, String searchBoxVal, String status, Long parentId);

	List<CategoryBean> getAllCategoriesWithChild();

	List<CategoryBean> getAllParentCategories();

	List<CategoryBean> getAllChildCategories(Long parentId);
	CategoryBean getCategory(String id);
	ResponseObject addActivityCategory(HttpServletRequest request, ActivityCategoryBean assetBean) throws Exception;
	ActivityCategoryBean getActivityCategory(String id);
	ResponseObject updateActivityCategory(HttpServletRequest request, ActivityCategoryBean assetBean);
}
