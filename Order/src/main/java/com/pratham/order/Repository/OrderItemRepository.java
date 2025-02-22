package com.pratham.order.Repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.pratham.order.Entity.Order;
import com.pratham.order.Entity.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
	@Query(value = "delete  FROM order_items where id=:id ",nativeQuery = true)
    public void deletefromorderItem(Long id);
	
	
	
}
