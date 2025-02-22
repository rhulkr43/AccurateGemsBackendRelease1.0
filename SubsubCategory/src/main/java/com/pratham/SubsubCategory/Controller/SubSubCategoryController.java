package com.pratham.SubsubCategory.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pratham.SubsubCategory.Model.SubSubCategory;
import com.pratham.SubsubCategory.Service.SubSubCategoryService;

@RestController
@CrossOrigin(origins = "http://localhost:9004")
@RequestMapping("/api/subsubcategory")

public class SubSubCategoryController {
	
	
	@Autowired 
	private SubSubCategoryService subSubCategoryService;
	
		@GetMapping("/list")
		public ResponseEntity<List<SubSubCategory>> getAllCategory(){
		try {
			List<SubSubCategory> category=subSubCategoryService.getAll();
			if(category.size()>0) {
				return new ResponseEntity<>(category,HttpStatus.OK);
			}else {
				return new ResponseEntity<>(category,HttpStatus.NOT_FOUND);
			}
			
		}catch(Exception e) {
			return new ResponseEntity<>(null,HttpStatus.INTERNAL_SERVER_ERROR);
		}
		}

		@GetMapping("/sublist/{subcatId}")
		public ResponseEntity<List<SubSubCategory>> getAllSubSubCategoryBySubCategoryId(@PathVariable("subcatId") String subcatId){
		try {
			List<SubSubCategory> category=subSubCategoryService.getSubCategoryAll(subcatId);
			if(category.size()>0) {
				return new ResponseEntity<>(category,HttpStatus.OK);
			}else {
				return new ResponseEntity<>(category,HttpStatus.NOT_FOUND);
			}
			
		}catch(Exception e) {
			return new ResponseEntity<>(null,HttpStatus.INTERNAL_SERVER_ERROR);
		}
		}
	
		@PostMapping("/create")
		public ResponseEntity<SubSubCategory> CreateCategory(@RequestBody SubSubCategory subSubCategory){
		try {
			SubSubCategory category=subSubCategoryService.create(subSubCategory);
			
				return new ResponseEntity<>(category,HttpStatus.OK);
			
			
		}catch(Exception e) {
			return new ResponseEntity<>(null,HttpStatus.INTERNAL_SERVER_ERROR);
		}
		}

}
