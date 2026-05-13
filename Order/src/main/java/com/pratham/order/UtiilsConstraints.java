package com.pratham.order;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import com.pratham.order.Entity.Product;
import com.pratham.order.Entity.User;
import com.pratham.order.Repository.ProductRepository;
import com.pratham.order.Repository.UserRepository;
import com.pratham.order.bean.ProductDTO;
import com.pratham.order.bean.UserDTO;

import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Component
public class UtiilsConstraints {

    private String BASE_URL = "http://103.185.75.110";
   // private String BASE_URL = "http://localhost";

    @Value("${USER_BY_ID}")
    private String USER_BY_ID;
    @Value("${VENDOR_BY_USER}")
    private String VENDOR_BY_USER;
    

    @Value("${CATEGORY_LIST}")
    private String CategoryList;

    @Value("${SHAPE_LIST}")
    private String SHAPE;
    @Value("${PRODUCT_BY_ID_CREATED_BY}")
    private  String PRODUCT_BY_ID_CREATED_BY;
 
    @Autowired
    private WebClient webClient;
    @Autowired 
    private UserRepository userRepository;
    @Autowired
    private ProductRepository productRepository;

    // ✅ Async fetch user
    public User getUserById(Long id) {
    	Optional<User> user=userRepository.findById(id);
    	if(user.isPresent()) {
    		return user.get();
    	}else {
    		return null;
    	}
    }
    public Product getProductById(Long id) {
    	Optional<Product> product=productRepository.findById(id);
    	if(product.isPresent()) {
    		return product.get();
    	}else {
    		return null;
    	}
    }
    
    public Mono<ProductDTO> getProductUserById(Long id,String createdBy ) {
  	  return webClient.get()
              .uri(BASE_URL + PRODUCT_BY_ID_CREATED_BY + id+"/"+createdBy)
              .retrieve()
              .bodyToMono(ProductDTO.class)
              .onErrorResume(e -> Mono.empty());
  }
    
    public Mono<UserDTO> getVendorById(Long id) {
    	
      return webClient.get()
                .uri(BASE_URL + VENDOR_BY_USER + id)
                .retrieve()
                .bodyToMono(UserDTO.class)
                .onErrorResume(e -> Mono.empty());
    }

    




}
