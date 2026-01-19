package com.pratham.Repositpry;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.pratham.Model.Category;


public interface CategoryRepository extends JpaRepository<Category,Long>{
	
	 @Query(value = "SELECT * FROM category WHERE cat_name=?",nativeQuery = true)
	 public Category getCategoryByName(String name);
	 @Query(value = "SELECT * FROM category WHERE cat_type=? and status=1",nativeQuery = true)
	 public  List<Category> getCategoryByType(String cat_type);
	 @Query(value = "SELECT * FROM category WHERE cat_name=?",nativeQuery = true)
	 public Optional<Category> getCategoryByCatName(String name);
}
