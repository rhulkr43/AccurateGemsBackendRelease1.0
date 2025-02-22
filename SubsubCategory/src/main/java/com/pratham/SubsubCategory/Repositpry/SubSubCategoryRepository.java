package com.pratham.SubsubCategory.Repositpry;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.pratham.SubsubCategory.Model.SubSubCategory;

public interface SubSubCategoryRepository extends JpaRepository<SubSubCategory,Long>{
	 @Query(value = "SELECT * FROM  sub_sub_cat WHERE sub_cat_id=:cat_id",nativeQuery = true)
     public List<SubSubCategory> findBySubCatId(String cat_id);
	
}
