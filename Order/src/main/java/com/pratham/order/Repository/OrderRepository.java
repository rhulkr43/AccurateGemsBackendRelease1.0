package com.pratham.order.Repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.pratham.order.Entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
	
	@Query(value = "SELECT p.* FROM `order_items` as oi LEFT JOIN product_order as p on oi.order_id=p.order_id where p.product_user_id=? and oi.orderstatus=? and oi.quantity>0  group by p.order_number  order by oi.id desc",nativeQuery = true)
    public List<Order> findByUserId(Long UserId,String order_type);
	@Query(value = "SELECT p.* FROM `order_items` as oi LEFT JOIN product_order as p on oi.order_id=p.order_id where oi.user_id=? and oi.orderstatus=? and oi.quantity>0 group by p.order_number  order by oi.id desc",nativeQuery = true)
    public List<Order> findByRequestor(Long UserId,String order_type);
	@Modifying
	@Query(value = "delete from product_order where order_id NOT IN(select order_id from order_items)",nativeQuery = true)
	 public void deleteproduct();
}

