package com.pratham.product.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.pratham.product.Entity.ApiAccess;
import com.pratham.product.Entity.Shape;

@Repository
public interface ApiAccessRepository  extends JpaRepository<ApiAccess,Long>{

	@Query(value = "SELECT * FROM api_access WHERE user_id=?",nativeQuery = true)
	 public Optional<ApiAccess> getByUserId(Long userId);
}
