package com.pratham.SubsubCategory.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pratham.SubsubCategory.Model.SubSubCategory;
import com.pratham.SubsubCategory.Repositpry.SubSubCategoryRepository;

@Service
public class SubSubCategoryService {
	
	@Autowired
	private SubSubCategoryRepository subSubCategoryRepository;

	
	public SubSubCategory create(SubSubCategory subSubCategory) {
		return subSubCategoryRepository.save(subSubCategory);
	}
	
	public List<SubSubCategory> getAll(){
		return subSubCategoryRepository.findAll();
	}
	public List<SubSubCategory> getSubCategoryAll(String subsubcatId){
		return subSubCategoryRepository.findBySubCatId(subsubcatId);
	}
}
