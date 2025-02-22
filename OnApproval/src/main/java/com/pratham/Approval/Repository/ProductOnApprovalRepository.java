package com.pratham.Approval.Repository;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.pratham.Approval.Entity.ProductOnApproval;


public interface ProductOnApprovalRepository extends JpaRepository<ProductOnApproval, Long> {
	@Query(value = "SELECT * from product_on_approval as p where p.user_id=:userId and status=:status group by approval_memo_id ",nativeQuery = true)
	List<ProductOnApproval> getProductByuserId(@Param("userId") long userId,@Param("status") String status);
	@Query(value = "SELECT * from product_on_approval as p where p.product_user_id=:vendorId  and status=:status  group by user_id ",nativeQuery = true)
	List<ProductOnApproval> getProductByProductOwner(@Param("vendorId") long vendorId,@Param("status") String status);
	@Query(value = "SELECT * from product_on_approval as p where p.approval_id=:id",nativeQuery = true)
	Optional<ProductOnApproval> getProductByID(@Param("id") long id);
	@Query(value = "SELECT * from product_on_approval as p where p.user_id=:userId and product_user_id=:productUserId ",nativeQuery = true)
	List<ProductOnApproval> getProductByUserList(@Param("userId") long userId,@Param("productUserId") long productUserId);
	@Query(value = "SELECT * from product_on_approval as p  group by approval_memo_id ",nativeQuery = true)
	List<ProductOnApproval> getProductByUserApprovalMemoId();
	@Query(value = "SELECT * from product_on_approval as p where  approval_memo_id=:approval_memo_id",nativeQuery = true)
	List<ProductOnApproval> getProductByApprovalMemoId(@Param("approval_memo_id") Long approval_memo_id);
	
	
}
