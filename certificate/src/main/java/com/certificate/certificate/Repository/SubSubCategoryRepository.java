package com.certificate.certificate.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.certificate.certificate.dto.SubSubCategory;

@Repository
public interface  SubSubCategoryRepository  extends JpaRepository<SubSubCategory,Long>{

	
	@Query(value = "SELECT * FROM sub_sub_cat WHERE cat_name = :cat AND name= :name AND sub_cat_name = :subcat", 
		       nativeQuery = true)
		Optional<SubSubCategory> getCat(@Param("cat") String cat,
		                                @Param("subcat") String subcat,
		                                @Param("name") String name);
}
