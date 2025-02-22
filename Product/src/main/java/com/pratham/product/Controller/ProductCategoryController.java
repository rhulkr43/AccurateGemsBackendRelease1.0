package com.pratham.product.Controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pratham.product.Entity.ProductCategory;
import com.pratham.product.Repository.ProductCategoryRepository;

@RestController
@CrossOrigin(origins = "http://localhost:9005")
@RequestMapping("/api/ProductCategory")
public class ProductCategoryController {
	
	@Autowired
	private ProductCategoryRepository productCategoryRepository;
	
	
	 @GetMapping(path = {"/list"})
    public ResponseEntity<List<ProductCategory>> getImage() throws IOException {
    	List<ProductCategory> categoryList=productCategoryRepository.findAll();
		 return  new ResponseEntity<>(categoryList,HttpStatus.OK);
        
    }

	 @PostMapping
		public ResponseEntity<ProductCategory> createProductCategory(@RequestBody ProductCategory category){
			
			try {
				ProductCategory cat=productCategoryRepository.save(category);
				return new ResponseEntity<>(cat,HttpStatus.CREATED);
				
			}catch(Exception e) {
				return new ResponseEntity<>(null,HttpStatus.INTERNAL_SERVER_ERROR);
			}
			
		}
}
