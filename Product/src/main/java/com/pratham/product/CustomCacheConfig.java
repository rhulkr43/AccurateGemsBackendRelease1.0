package com.pratham.product;


import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.cache.CacheManager;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.TimeUnit;

@Configuration
public class CustomCacheConfig {

	
    @Bean
    public Caffeine<Object, Object> caffeineConfig() {
        return Caffeine.newBuilder()
                .expireAfterWrite(2, TimeUnit.MINUTES)
                
                .maximumSize(2000);
        
    }

    @Bean
    public CacheManager cacheManager(Caffeine<Object, Object> caffeine) {
        CaffeineCacheManager cacheManager = new CaffeineCacheManager(
                "userProductCache",
                "productByCategoryCache",
                "UserIdnewOld",
                "createdByCache",
                "productByIdCache",
                "getDefaultProduct",
                "getDataByUserIdnew",
                "getProductByAdmin",
                "defaultproductCache",
                "ProductByUserCaching"
                
        );
        cacheManager.setCaffeine(caffeine);
        cacheManager.setAsyncCacheMode(true); // ✅ enable async mode
	    
        return cacheManager;
    }
}