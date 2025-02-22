package com.pratham.Category.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.pratham.Category.Model.Category;
import com.pratham.Category.Service.CategoryService;

@RestController
@CrossOrigin(origins = "http://localhost:9001")
@RequestMapping("/api/category")
public class CategoryController {
	
	@Autowired 
	private CategoryService categoryService;
	
		@GetMapping
		public ResponseEntity<List<Category>> getAllCategory(){
		try {
			List<Category> category=categoryService.getCategory();
			if(category.size()>0) {
				return new ResponseEntity<>(category,HttpStatus.OK);
			}else {
				return new ResponseEntity<>(category,HttpStatus.NOT_FOUND);
			}
			
		}catch(Exception e) {
			return new ResponseEntity<>(null,HttpStatus.INTERNAL_SERVER_ERROR);
		}
		}
		
		@GetMapping("name/{name}")
		public ResponseEntity<Category> getByName(@PathVariable("name") String name){
		try {
		Category category=categoryService.getCategoryByName(name);
			if(category!=null) {
				return new ResponseEntity<>(category,HttpStatus.OK);
			}else {
				return new ResponseEntity<>(category,HttpStatus.NOT_FOUND);
			}
			
		}catch(Exception e) {
			return new ResponseEntity<>(null,HttpStatus.INTERNAL_SERVER_ERROR);
		}
		}
		
		@GetMapping("type/{type}")
		public ResponseEntity<List<Category>> getByType(@PathVariable("type") String type){
		try {
		List<Category> category=categoryService.getCategoryBytype(type);
			if(category!=null) {
				return new ResponseEntity<>(category,HttpStatus.OK);
			}else {
				return new ResponseEntity<>(category,HttpStatus.NOT_FOUND);
			}
			
		}catch(Exception e) {
			return new ResponseEntity<>(null,HttpStatus.INTERNAL_SERVER_ERROR);
		}
		}
		@PostMapping
		public ResponseEntity<Category> createCategory(@RequestBody Category category){
			
			try {
				Category cat=categoryService.CreateCategory(category);
				return new ResponseEntity<>(cat,HttpStatus.CREATED);
				
			}catch(Exception e) {
				return new ResponseEntity<>(null,HttpStatus.INTERNAL_SERVER_ERROR);
			}
			
		}
		
		
		@PutMapping
		public ResponseEntity<Category> updateCategory(@RequestBody Category category){
				Category cat=null;
			try {
				Optional<Category> cat2=categoryService.CategoryById(category.getId());
				if(cat2.isPresent()) {
					Category cat1=cat2.get();
					cat1.setCatName(category.getCatName());
					cat1.setUserId(category.getUserId());
					cat=categoryService.CreateCategory(cat1);
				}
				return new ResponseEntity<>(cat,HttpStatus.CREATED);
				
			}catch(Exception e) {
				return new ResponseEntity<>(null,HttpStatus.INTERNAL_SERVER_ERROR);
			}
			
		}
		
	@GetMapping("delete/{id}")
	public ResponseEntity<String> deleteCategory(@PathVariable("id") Long id){
		Category cat=null;
		try {
			categoryService.deleteCategory(id);
			
			return new ResponseEntity<String>("Category Deleted",HttpStatus.CREATED);
			
		}catch(Exception e) {
			return new ResponseEntity<>("Category Not Found",HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
