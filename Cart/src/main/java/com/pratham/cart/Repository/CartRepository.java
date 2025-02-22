package com.pratham.cart.Repository;

import com.pratham.cart.Entity.Cart;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CartRepository extends JpaRepository<Cart, Long> {
	@Query(value = "SELECT * FROM cart where user_id=:userId",nativeQuery = true)
	List<Cart> getCartByUserId(long userId);
	
	@Query(value = "SELECT * FROM cart where user_id=:userId group by productuser_id",nativeQuery = true)
	List<Cart> getCartByUserIdcheckout(long userId);
	
	@Query(value="SELECT * from cart where  user_id=:userId and product_id=:pid",nativeQuery=true)
	Optional<Cart> getValidateCart(long userId,long pid);
	
	
}
