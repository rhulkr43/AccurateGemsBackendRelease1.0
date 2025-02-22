package com.pratham.Approval.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pratham.Approval.Entity.ProductReturn;

@Repository
public interface ProductReturnRepository extends JpaRepository<ProductReturn,Long> {

}
