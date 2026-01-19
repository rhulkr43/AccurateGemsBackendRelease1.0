package com.pratham.order.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.pratham.order.Entity.OrderReturn;

@Repository
public interface OrderReturnRepository  extends JpaRepository<OrderReturn,Long>{
	@Query(value = "SELECT p.*  FROM return_items as p WHERE p.user_id=:UserId or p.temp_admin_user=:UserId ",nativeQuery = true)
    public List<OrderReturn> findByUserId(@Param("UserId")  Long UserId);
	@Query(value = "SELECT p.*  FROM return_items as p WHERE (p.product_user_id=:id and  p.temp_admin_user=:loginUser) or  (p.temp_admin_user=:id and  p.user_id=:loginUser) ",nativeQuery = true)
    public List<OrderReturn> findByUserIdAdmin(@Param("id")  Long id,@Param("loginUser")  Long loginUser);
	@Query(value = "SELECT p.*  FROM return_items as p WHERE p.user_id=:UserId or (p.product_user_id= :AdminUserId or temp_admin_user=:AdminUserId) ",nativeQuery = true)
    public List<OrderReturn> findByUserIdForAdmin(Long UserId,Long AdminUserId);
	@Query(value = "SELECT  p.* FROM return_items  as p WHERE p.product_user_id=? group by order_number",nativeQuery = true)
    public List<OrderReturn> findByAdmin(Long UserId);
	@Query(value = "SELECT  p.* FROM return_items  as p WHERE p.product_user_id=:UserId or p.temp_admin_user=:UserId",nativeQuery = true)
    public List<OrderReturn> findByAdminDashboard(Long UserId);
	@Query(value = "SELECT  p.* FROM return_items  as p WHERE p.temp_admin_user=? group by order_number",nativeQuery = true)
    public List<OrderReturn> findByAdminTemp(Long UserId);
	@Query(value = "SELECT * FROM return_items WHERE   order_number=?",nativeQuery = true)
    public List<OrderReturn> OrderNumber(Long userId);
	@Query(value = "SELECT p.*  FROM return_items as p WHERE p.product_id=? ",nativeQuery = true)
    public List<OrderReturn> findByActivity(Long UserId);
}
