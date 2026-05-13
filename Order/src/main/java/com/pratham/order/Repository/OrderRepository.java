package com.pratham.order.Repository;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.pratham.order.Entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
	@Query(value="SELECT o.order_id FROM product_order o ORDER BY o.order_id ASC",nativeQuery = true)
	List<Long> findAllIdsOrdered();
	@Query(value = "SELECT p.* FROM `order_items` as oi LEFT JOIN product_order as p on oi.order_id=p.order_id where (p.product_user_id=:UserId AND  p.tempadmin_status='Pending') and oi.orderstatus=:order_type or (oi.tempproduct_id=:UserId AND (p.tempadmin_status='Approved'  or p.tempadmin_status='Pending')) and oi.orderstatus=:order_type and oi.quantity>0 group by p.order_number order by oi.id desc",nativeQuery = true)
    public List<Order> findByUserId(@Param("UserId") Long UserId,@Param("order_type")  String order_type);
	@Query(value = "SELECT p.* FROM `order_items` as oi LEFT JOIN product_order as p on oi.order_id=p.order_id where (p.product_user_id=:UserId or oi.tempproduct_id=:UserId or p.user_id=:UserId) and oi.orderstatus=:order_type and oi.quantity>0 group by p.order_number  order by oi.id desc",nativeQuery = true)
    public List<Order> findByRequestor(@Param("UserId") Long UserId,@Param("order_type")  String order_type);
	@Modifying
	@Query(value = "delete from product_order where order_id NOT IN(select order_id from order_items)",nativeQuery = true)
	 public void deleteproduct();
	@Query(value = "SELECT p.* FROM `product_order` as p where (p.product_user_id=:UserId or p.tempproduct_id=:UserId or p.user_id=:UserId)     order by p.order_id desc",nativeQuery = true)
    public List<Order> findByListProduct(@Param("UserId") Long UserId);
	@Query(value = "SELECT p.* FROM `product_order` as p where (p.product_user_id=:UserId or p.tempproduct_id=:UserId or p.user_id=:UserId)    order by p.order_id desc",nativeQuery = true)
    public List<Order> findByListProduct1(@Param("UserId") Long UserId);
	@Query(value = "SELECT p.* " +
            "FROM product_order AS p " +
            "WHERE " +
             "   (p.tempproduct_id = :UserId or p.product_user_id = :UserId ) AND p.order_type = :orderType " +
            "ORDER BY p.order_id DESC",
    nativeQuery = true)
public List<Order> findByListProduct1new(@Param("UserId") Long UserId,
                                      @Param("orderType") String orderType,
                                      @Param("loginUserId") Long loginUserId);

	@Query(value = "SELECT p.* FROM `product_order` as p where p.user_id=:UserId    order by p.order_id desc",nativeQuery = true)
    public List<Order> findByListProductDetails(@Param("UserId") Long UserId);
	

	@Query(value = "SELECT p.* FROM `product_order` as p where p.order_number=:orderNo",nativeQuery = true)
    public Optional<Order> findByOrderNo(@Param("orderNo") Long orderNo);
	
}

