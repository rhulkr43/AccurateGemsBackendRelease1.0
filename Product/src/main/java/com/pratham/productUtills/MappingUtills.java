package com.pratham.productUtills;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.pratham.product.Repository.ProductRepository;
import com.pratham.product.Repository.UserRepository;

@Component
public class MappingUtills {

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private ProductRepository productRepository;
	
	
	
}
