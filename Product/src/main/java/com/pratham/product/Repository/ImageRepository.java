package com.pratham.product.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.pratham.product.Entity.Product;

@Repository
public interface ImageRepository  extends JpaRepository<Product,Long>{
	@Query(value = "SELECT p.* from products as p where p.created_by in(SELECT supiler_id from supiler where user_id=:userId and is_active=true ) and p.cat in(SELECT product_name from supiler where user_id=:userId and is_active=true)  order by RAND()",nativeQuery = true)
	List<Product> getProductByuserId(@Param("userId") long userId);
	@Query(value = "SELECT  p. * from products as p LEFT JOIN supiler as s On p.created_by=s.supiler_id and p.ptype=s.product_name where s.supiler_id=:userId order by RAND()",nativeQuery = true)
	List<Product> getProductByVendorId(@Param("userId") long userId);
	@Query(value = "SELECT * FROM products as p LEFT JOIN users as u on p.created_by=u.user_id where u.roles='Super Admin'  ORDER BY RAND()",nativeQuery = true)
	List<Product> getDefaultProductd();
	@Query(value="SELECT * from products where created_by=:userId ORDER BY RAND()",nativeQuery = true)
	List<Product> getProductByUser(String userId);
	
	
}
