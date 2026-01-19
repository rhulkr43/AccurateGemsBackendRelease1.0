package com.pratham.order.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pratham.order.Entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {

	
}
