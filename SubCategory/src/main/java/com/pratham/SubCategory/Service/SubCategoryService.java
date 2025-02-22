package com.pratham.SubCategory.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pratham.SubCategory.Model.SubCategory;
import com.pratham.SubCategory.Repository.SubsubCategoryRepository;

@Service
public class SubCategoryService {
	
	@Autowired
	private SubsubCategoryRepository subCategoryRepository;
	
	
	public SubCategory createSubCategory(SubCategory subcategory) {
		
		return subCategoryRepository.save(subcategory);
		
	}
	
	public List<SubCategory> getAllCategory(){
		return subCategoryRepository.findAll();
	}
	
	public SubCategory getCategory(Long id){
		
		Optional<SubCategory> subCategory=subCategoryRepository.findById(id);
		if(subCategory.isPresent()) {
			return subCategory.get();
		}
		return null;
	}
	
	public List<SubCategory> getByCategoryId(Long id){
		return  subCategoryRepository.findByCatId(id);
	}

	
}
