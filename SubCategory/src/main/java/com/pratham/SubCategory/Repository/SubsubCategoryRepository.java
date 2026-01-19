package com.pratham.SubCategory.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.pratham.SubCategory.Model.SubCategory;

@Repository
public interface SubsubCategoryRepository extends JpaRepository<SubCategory,Long>{

	 @Query(value = "SELECT * FROM  sub_cat WHERE cat_id=?",nativeQuery = true)
     public List<SubCategory> findByCatId(Long cat_id);
	 @Query(value = "SELECT * FROM  sub_cat WHERE cat_id=?",nativeQuery = true)
     public List<SubCategory> findBySubSubCat(String cat_id);	
	 @Query(value = "SELECT * FROM  sub_cat WHERE name=?",nativeQuery = true)
     public List<SubCategory> getByCategoryIdName(String cat_id);	
}
