package com.pratham.Approval.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pratham.Approval.Entity.Product;

@Repository
public interface productRepository extends JpaRepository<Product,Long> {

}
