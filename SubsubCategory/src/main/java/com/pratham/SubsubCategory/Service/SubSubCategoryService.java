package com.pratham.SubsubCategory.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pratham.SubsubCategory.Model.SubSubCategory;
import com.pratham.SubsubCategory.Repositpry.SubSubCategoryRepository;

@Service
public class SubSubCategoryService {
	
	@Autowired
	private SubSubCategoryRepository subSubCategoryRepository;

	
	public SubSubCategory create(SubSubCategory subSubCategory) {
		System.out.println(subSubCategory.getId());
		//Optional<SubSubCategory> subsub=subSubCategoryRepository.findById(subSubCategory.getId());
		if(subSubCategory.getId()!=0) {
			Optional<SubSubCategory> subsub=subSubCategoryRepository.findById(subSubCategory.getId());
			
			SubSubCategory sub=subsub.get();
			sub.setCatId(subSubCategory.getCatId());
			sub.setSubcatId(subSubCategory.getSubcatId());
			sub.setCatName(subSubCategory.getCatName());
			sub.setSubcatName(subSubCategory.getSubcatName());
			sub.setName(subSubCategory.getName());
			sub.setHardness(subSubCategory.getHardness());
			sub.setRefractiveIndex(subSubCategory.getRefractiveIndex());
			sub.setSpecificGravity(subSubCategory.getSpecificGravity());
			sub.setSpecies(subSubCategory.getSpecies());
			return subSubCategoryRepository.save(sub);
			
		}else {
			return subSubCategoryRepository.save(subSubCategory);
			
		}
	}
	
	public List<SubSubCategory> getAll(){
		return subSubCategoryRepository.findAll();
	}
	public List<SubSubCategory> getSubCategoryAll(String subsubcatId){
		return subSubCategoryRepository.findBySubCatId(subsubcatId);
	}
}
