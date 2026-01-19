package com.pratham.product.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.pratham.product.Entity.OrderReturn;


public interface OrderReturnRepository extends JpaRepository<OrderReturn, Long>  {
	@Query(value = "SELECT * FROM return_items i WHERE i.product_id = :productId AND i.product_user_id = :userId and status='Pending'", 
		       nativeQuery = true)
		Optional<OrderReturn> QrCodeProductHistory(@Param("productId") Long productId,
		                                         @Param("userId") Long userId);
}
