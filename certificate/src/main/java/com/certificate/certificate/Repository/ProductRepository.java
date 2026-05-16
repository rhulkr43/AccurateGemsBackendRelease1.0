package com.certificate.certificate.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.certificate.certificate.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

}
