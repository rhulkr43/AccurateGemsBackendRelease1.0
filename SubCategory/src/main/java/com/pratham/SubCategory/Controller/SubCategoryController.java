package com.pratham.SubCategory.Controller;

import java.util.List;

import org.apache.el.stream.Optional;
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
import com.pratham.SubCategory.Service.*;
import com.pratham.SubCategory.Model.SubCategory;

@RestController
@CrossOrigin(origins = "http://localhost:9002")
@RequestMapping("/api/subcategory")
public class SubCategoryController {
	@Autowired
	private  SubCategoryService SubCategoryService;
	
	@GetMapping
	public ResponseEntity<List<SubCategory>> getAllSubCategory(){
		
	try {
		List<SubCategory> shape=SubCategoryService.getAllCategory();
		return new ResponseEntity<>(shape,HttpStatus.OK);
	}catch(Exception e) {
		return new ResponseEntity<>(null,HttpStatus.INTERNAL_SERVER_ERROR);
	}
	}
	
	@PostMapping
	public ResponseEntity<SubCategory> Create(@RequestBody SubCategory SubCategory){
	try {
		SubCategory sub=SubCategoryService.createSubCategory(SubCategory);
		return new ResponseEntity<>(sub,HttpStatus.OK);
	}catch(Exception e) {
		return new ResponseEntity<>(null,HttpStatus.INTERNAL_SERVER_ERROR);
	}
	}
	
	@GetMapping("getByCatId/{id}")
	public ResponseEntity<List<SubCategory>> getAllCategorySubCategory(@PathVariable("id") Long id){
		try {
			List<SubCategory> shape=SubCategoryService.getByCategoryId(id);
			return new ResponseEntity<>(shape,HttpStatus.OK);
		}catch(Exception e) {
			return new ResponseEntity<>(null,HttpStatus.INTERNAL_SERVER_ERROR);
		}
		}
	@GetMapping("getByCatIdName/{id}")
	public ResponseEntity<List<SubCategory>> getAllCategorySubCategoryByCatName(@PathVariable("catName") Long catName){
		try {
			List<SubCategory> shape=SubCategoryService.getByCategoryIdName(catName);
			return new ResponseEntity<>(shape,HttpStatus.OK);
		}catch(Exception e) {
			return new ResponseEntity<>(null,HttpStatus.INTERNAL_SERVER_ERROR);
		}
		}
	@GetMapping("id/{id}")
	public ResponseEntity<SubCategory> getAllSubCategory(@PathVariable("id") Long id){
		try {
			 SubCategory shape=SubCategoryService.getCategory(id);
			
			return new ResponseEntity<>(shape,HttpStatus.OK);
		}catch(Exception e) {
			return new ResponseEntity<>(null,HttpStatus.INTERNAL_SERVER_ERROR);
		}
		}
}
