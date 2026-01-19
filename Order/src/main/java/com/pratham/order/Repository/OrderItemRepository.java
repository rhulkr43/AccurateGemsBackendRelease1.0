package com.pratham.order.Repository;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.pratham.order.Entity.Order;
import com.pratham.order.Entity.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
	@Query(value = "delete  FROM order_items where id=:id ",nativeQuery = true)
    public void deletefromorderItem(Long id);
	@Query(value="SELECT * from order_items as i where i.user_id=:UserId GROUP by i.tempproduct_id",nativeQuery = true)
	public List<OrderItem> findByUserIdUserPanel(@Param("UserId") Long UserId);
	@Query(value="SELECT * from order_items as i where i.tempproduct_id=:tempAdmin and i.user_id=:UserId ",nativeQuery = true)
	public List<OrderItem> findByUserIdUserPanelDetails(@Param("UserId") Long UserId,@Param("tempAdmin") Long tempAdmin);
	@Query(value="SELECT * from order_items as i where i.user_id=:UserId AND orderstatus='final'",nativeQuery = true)
	public List<OrderItem> findByUserIdUserPanelSetting(@Param("UserId") Long UserId);
	@Query(value="SELECT * from order_items as i where i.tempproduct_id=:tempAdmin ",nativeQuery = true)
	public List<OrderItem> findByAllProductDetails(@Param("tempAdmin") Long tempAdmin);
	
	@Query(value="SELECT * from order_items as i where i.product_id=:id ",nativeQuery = true)
	public List<OrderItem> ActivityProduct(@Param("id") Long id);
	
	@Query(value = "SELECT * FROM order_items i WHERE i.product_id = :productId AND i.user_id = :userId", 
		       nativeQuery = true)
		Optional<OrderItem> QrCodeProductHistory(@Param("productId") Long productId,
		                                         @Param("userId") Long userId);
	
	
}
