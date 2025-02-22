package com.pratham.order.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.pratham.order.Entity.OrderReturn;

@Repository
public interface OrderReturnRepository  extends JpaRepository<OrderReturn,Long>{
	@Query(value = "SELECT p.*  FROM return_items as p WHERE p.user_id=? ",nativeQuery = true)
    public List<OrderReturn> findByUserId(Long UserId);
	
	@Query(value = "SELECT  p.*,count(p.id) as 'total' FROM return_items  as p WHERE p.product_user_id=? group by order_number",nativeQuery = true)
    public List<OrderReturn> findByAdmin(Long UserId);
	
	@Query(value = "SELECT * FROM return_items WHERE order_number=?",nativeQuery = true)
    public List<OrderReturn> OrderNumber(String orderno);
}
