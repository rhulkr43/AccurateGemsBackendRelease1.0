package com.pratham.product.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.pratham.product.Entity.Product;
import com.pratham.product.cache.InMemoryCache;

@Configuration
public class CacheConfig {

	  @Bean
	    public InMemoryCache<Long, Product> productCache() {
	        return new InMemoryCache<>();
	    }
}
