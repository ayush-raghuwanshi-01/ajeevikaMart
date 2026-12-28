package com.mapit.sup.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mapit.sup.entity.DepartmentFeature;

public interface DepartmentFeatureRepository extends JpaRepository<DepartmentFeature, Integer> {

	DepartmentFeature findById(int id);

	DepartmentFeature findByIdAndType(int id, String type);
	DepartmentFeature findByIdAndTypeIn(int id,List<String> type);

	DepartmentFeature findByActionUrl(String string);

}
