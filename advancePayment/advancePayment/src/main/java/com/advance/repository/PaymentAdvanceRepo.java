package com.advance.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.advance.AdvanceUnionView;
import com.advance.entity.PaymentAdvance;

@Repository
public interface PaymentAdvanceRepo extends JpaRepository<PaymentAdvance,Long>{
	List<PaymentAdvance> findByAdminId(Long adminId);
	List<PaymentAdvance> findByUserId(Long userId);
	List<PaymentAdvance> findByAdminIdAndUserId(Long adminId, Long userId);
	@Query(value = """
		    SELECT 
		        id,
		        user_id as userId,
		        admin_id as adminId,
		        fine,
		        cash,
		        NULL as token,
		        'CREDIT' as status,
		        created_date as createdDate,
		         "Pending" as confirmation,
		        null as confirmationdate,comment
		    FROM advance_payment
		    WHERE user_id = :userId AND admin_id = :adminId

		    UNION ALL

		    SELECT 
		        id,
		        user_id as userId,
		        admin_id as adminId,
		        fine,
		        cash,
		        token,
		        'DEBIT' as status,
		        created_date as createdDate,
		        confirmation,
		        confirmationdate,
		        comment
		    FROM token_advance_payment
		    WHERE user_id = :userId AND admin_id = :adminId
		    """,
		    nativeQuery = true)
		List<AdvanceUnionView> getAdvancePaymentsByUser(
		        @Param("userId") Long userId,
		        @Param("adminId") Long adminId);
}
