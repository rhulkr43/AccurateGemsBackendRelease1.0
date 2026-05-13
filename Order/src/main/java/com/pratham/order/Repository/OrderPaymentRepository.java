package com.pratham.order.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.pratham.order.Entity.OrderPayment;

import jakarta.transaction.Transactional;


@Repository
public interface OrderPaymentRepository extends JpaRepository<OrderPayment, Long> {

	@Query(value = "select *  FROM order_payment where user_id=:UserId AND order_id=:OrderId  ORDER BY 	pay_date DESC",nativeQuery = true)
    public List<OrderPayment> getPaymentListByUserIdAndOrderId(Long UserId,Long OrderId);

@Query(value = "SELECT * FROM order_payment    WHERE user_id = :userId  AND order_id = :orderId  AND tempadmin_id = :loginId ORDER BY 	pay_date DESC",
   nativeQuery = true)
List<OrderPayment> getPaymentListByUserIdAndOrderIdPaymrny(
    @Param("userId") Long userId,
    @Param("orderId") Long orderId,
    @Param("loginId") Long loginId
);
@Query(value = "SELECT * FROM order_payment    WHERE user_id = :userId  AND order_id = :orderId  AND tempadmin_id = :loginId order by pay_date ASC",
nativeQuery = true)
List<OrderPayment> getPaymentListByUserIdAndOrderIdPaymrnyLast(
 @Param("userId") Long userId,
 @Param("orderId") Long orderId,
 @Param("loginId") Long loginId
);
	@Query(value = "select * FROM order_payment where user_id=:UserId AND tempadmin_id=:adminId group by order_id",nativeQuery = true)
    public List<OrderPayment> getPaymentListByUserIdAndAdminId(Long UserId,Long adminId);
	@Query(value = "SELECT * " +
	        "FROM order_payment " +
	        "WHERE user_id = :UserId AND tempadmin_id = :adminId " +
	        "GROUP BY order_id, user_id, tempadmin_id " +
	        "ORDER BY pay_date DESC",
	        nativeQuery = true)
	List<OrderPayment> getPaymentSummaryByUser(@Param("UserId") Long userId,
	                                             @Param("adminId") Long adminId);
	@Query(value = "select *  FROM order_payment where order_id=:orderId and tempadmin_id=:userId ",nativeQuery = true)
    public List<OrderPayment> getPaymentListByUserIdAndAdminIdOrder(Long orderId,Long userId);
	
	@Query(value = "select *  FROM order_payment where order_id=:orderId and admin_id=:adminid and user_id=:userId ORDER BY pay_date DESC",nativeQuery = true)
    public List<OrderPayment> getPaymentListdelete(Long orderId,Long adminid ,Long userId);
	@Query(value = "select *  FROM order_payment where order_id=:orderId AND admin_id=:adminid and user_id=:userId ORDER BY pay_date DESC ",nativeQuery = true)
    public List<OrderPayment> getPaymentListByUserIdAndAdminIdOrder1(Long orderId,Long adminid,Long userId);
	@Modifying
	@Transactional
	@Query(value = "DELETE FROM order_payment WHERE order_id = :orderId", nativeQuery = true)
	void deleteByOrderId(@Param("orderId") Long orderId);
	
}
