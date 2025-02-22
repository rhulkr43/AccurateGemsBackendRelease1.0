package com.pratham.Category.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pratham.Category.Model.Category;
import com.pratham.Category.Repository.CategoryRepository;

@Service
public class CategoryService {
	
	@Autowired
	private CategoryRepository categoryRepository;

	public List<Category> getCategory() {
		return categoryRepository.findAll();
	}
	
	public Category CreateCategory(Category category) {
		return categoryRepository.save(category);
	}
	
	public Optional<Category> CategoryById(Long id) {
	return	categoryRepository.findById(id);
	}
	
	public Category getCategoryByName(String name) {
		return categoryRepository.getCategoryByName(name);
	}
	
	public void deleteCategory(Long id) {
		Optional<Category> cat=categoryRepository.findById(id);
		if(cat.isPresent()) {
			categoryRepository.deleteById(id);
		}
		
	}
	public List<Category> getCategoryBytype(String type) {
		return categoryRepository.getCategoryByType(type);
	}
}
