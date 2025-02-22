package com.pratham.cart.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.pratham.cart.Entity.Product;

@Repository
public interface ProductRepository extends CrudRepository<Product,Long>{

}
