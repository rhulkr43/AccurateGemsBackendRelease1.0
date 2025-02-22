package com.pratham.order.Repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.pratham.order.Entity.Cart;

public interface CartRepository extends JpaRepository<Cart, Long> {
	@Query(value = "SELECT * FROM cart where user_id=:userId and product_id=:p",nativeQuery = true)
	List<Cart> getCartByUserId(long userId,Long p);
	
	
}
