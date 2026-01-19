package com.pratham.product;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.pratham.product.DTO.ShapeDTO;
import com.pratham.product.DTO.UserDTO;
import com.pratham.product.Entity.Product;
import com.pratham.product.Entity.Supiler;
import com.pratham.product.Entity.User;
import com.pratham.product.Repository.ImageRepository;
import com.pratham.product.Repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Component
public class InMemoryCaching {

    private final Cache<Long, Product> productCache = Caffeine.newBuilder()
            .expireAfterWrite(2, TimeUnit.MINUTES)
            .maximumSize(10000)
            .build();
    private final Cache<Long, Product> defaultproductCache = Caffeine.newBuilder()
            .expireAfterWrite(2, TimeUnit.MINUTES)
            .maximumSize(10000)
            .build();
    
    private final Cache<Long, Product> ProductByUserCaching = Caffeine.newBuilder()
    .expireAfterWrite(2, TimeUnit.MINUTES)
    .maximumSize(10000)
    .build();
    private final Cache<Long, UserDTO> userCache = Caffeine.newBuilder()
            .expireAfterWrite(2, TimeUnit.MINUTES)
            .maximumSize(2000)
            .build();

    private final Cache<Long, ShapeDTO> shapeCache = Caffeine.newBuilder()
            .expireAfterWrite(2, TimeUnit.MINUTES)
            .maximumSize(1000)
            .build();

    private final Cache<Long, List<Supiler>> supplierCache = Caffeine.newBuilder()
            .expireAfterWrite(2, TimeUnit.MINUTES)
            .maximumSize(1000)
            .build();

    private final Cache<String, Product> createdByCache = Caffeine.newBuilder()
            .expireAfterWrite(2, TimeUnit.MINUTES)
            .maximumSize(10000)
            .build();

    @Autowired
    private ImageRepository imageRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UtiilsConstraints utiilsConstraints;

    // Refresh caches periodically (every 10 minutes)
    @Scheduled(fixedRate = 15 * 60 * 1000)
    public void init() {
        getAllUserList();
        getAllShapeListByIdCaching();
        productCaching();
    }
    @Scheduled(fixedRate = 5 * 60 * 1000)
    @CacheEvict(value = {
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
    	}, allEntries = true)
    public void scheduledCacheRefresh() {
        System.out.println("Scheduled cache refresh executed at: " + new Date());
    }
    @Scheduled(fixedRate = 1000)
    public void CategoryAsync() {
    	//UserProduct();
    }
    // ------------------ Product Cache ------------------
    public void productCaching() {
        List<Product> productList = imageRepository.findAll();

        productList.forEach(p -> {
            Product p1 = getProduct(p.getId());
            
            // Load user and shape info from cache
            UserDTO userDTO = userCache.getIfPresent(Long.parseLong(p.getCreatedBy().trim()));
            p.setProductUser(userDTO);

            if (p.getShape() != null && !"null".equalsIgnoreCase(p.getShape())) {
                ShapeDTO shapeDTO = shapeCache.getIfPresent(Long.parseLong(p.getShape().trim()));
                p.setShapeObj(shapeDTO);
            }

            p.setAdminorder(String.valueOf(p.getCreatedBy()));

            // Update or insert into caches
            updateOrInsertCache(productCache, p.getId(), p, "product");
            
            String key = p.getCreatedBy().trim() + "_" + p.getCat().toUpperCase().trim();
            updateOrInsertCache(createdByCache, key, p, "createdBy");
        });

        System.out.println("✅ Product cache refreshed with " + productList.size() + " products");
    }
    
    public void UserProduct() {
        List<Long> userIds = new ArrayList<>(userCache.asMap().keySet());
        List<Product> list = imageRepository.getProductByUserCaching(userIds);
        System.out.println("list"+list.size());
        list.forEach(p -> {
            Product p1 = getProduct(p.getId());
            
            // Load user and shape info from cache
            UserDTO userDTO = userCache.getIfPresent(Long.parseLong(p.getCreatedBy().trim()));
            p.setProductUser(userDTO);

            if (p.getShape() != null && !"null".equalsIgnoreCase(p.getShape())) {
                ShapeDTO shapeDTO = shapeCache.getIfPresent(Long.parseLong(p.getShape().trim()));
                p.setShapeObj(shapeDTO);
            }

            p.setAdminorder(String.valueOf(p.getCreatedBy()));
            
            // Use user ID as cache key
            Long userId = Long.parseLong(p.getCreatedBy().trim());
            System.out.println("userId"+userId);
            updateOrInsertCache(ProductByUserCaching, userId, p, "UserProduct");
        });
     }
    private <K, V> void updateOrInsertCache(Cache<K, V> cache, K key, V value, String cacheName) {
        if (cache.getIfPresent(key) != null) {
            cache.put(key, value);
            System.out.println("🔄 Updated " + cacheName + " cache - Key: " + key);
        } else {
            cache.put(key, value);
            System.out.println("✅ Added new entry to " + cacheName + " cache - Key: " + key);
        }
    }
    // ------------------ User Cache ------------------
    public void getAllUserList() {
        List<User> userList = userRepository.findAll();

        userList.forEach(user -> {
            UserDTO userDTO = utiilsConstraints.getUserDTOById(user.getId());
            // Simply put into cache (will update if exists, insert if new)
            if(userDTO!=null) {
            userCache.put(userDTO.getId(), userDTO);
            }
        });

        System.out.println("✅ User cache refreshed with " + userList.size() + " users");
    }

    private void updateOrInsertUserCache(UserDTO userDTO) {
        if (userCache.getIfPresent(userDTO.getId()) != null) {
            userCache.put(userDTO.getId(), userDTO);
            System.out.println("🔄 Updated user in cache - ID: " + userDTO.getId());
        } else {
            userCache.put(userDTO.getId(), userDTO);
            System.out.println("✅ Added new user to cache - ID: " + userDTO.getId());
        }
    }
    // ------------------ Shape Cache ------------------
    public void getAllShapeListByIdCaching() {
        utiilsConstraints.getShapeAllAsync().subscribe(shapeList -> {
            if (shapeList != null) {
                shapeList.forEach(shape -> shapeCache.put(shape.getId(), shape));
                System.out.println("✅ Shape cache refreshed with " + shapeList.size() + " shapes");
            }
        }, error -> {
            System.err.println("❌ Error fetching shapes: " + error.getMessage());
        });
    }

    // ------------------ Getters ------------------
    public Product getProduct(Long id) {
        return productCache.getIfPresent(id);
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(productCache.asMap().values());
    }

    public List<Product> getAllProductForUserCreatedBy(Long userId) {
        List<Product> allProducts = new ArrayList<>(productCache.asMap().values());
        List<Product> userProducts = allProducts.stream()
                .filter(p -> Objects.equals(p.getCreatedBy().trim(), String.valueOf(userId)))
                .collect(Collectors.toList());

        UserDTO user = userCache.getIfPresent(userId);
        if (user != null) {
            userProducts.forEach(u -> {
                if ("User".equals(user.getRole())) {
                    u.setAdminorder(user.getVendorid());
                } else if ("Admin".equals(user.getRole())) {
                    if (user.getId().toString().equals(String.valueOf(userId))) {
                        u.setAdminorder(String.valueOf(userId));
                    } else {
                        u.setAdminorder(u.getCreatedBy());
                    }
                }
            });
        }

        return userProducts;
    }

    public UserDTO getUser(Long id) {
        return userCache.getIfPresent(id);
    }

    public ShapeDTO getShape(Long id) {
        return shapeCache.getIfPresent(id);
    }

    public List<Product> getProductsByKeys(Set<String> keys) {
        if (keys == null || keys.isEmpty()) return Collections.emptyList();

        List<Product> result = new ArrayList<>();
        for (String key : keys) {
        	    
            Product product = createdByCache.getIfPresent(key);
            System.err.println("❌ Product  in cache for key mkn: " + key+"==");
            
            if (product != null) {
                result.add(product);
            } else {
                System.err.println("❌ Product not found in cache for key: " + key);
            }
        }
        return result;
    }

    public List<Product> getProductsByCreatedByKeys(Set<String> set) {
        if (set == null || set.isEmpty()) return Collections.emptyList();

        return createdByCache.asMap().values().stream()
                .filter(product -> set.contains(product.getCreatedBy()))
                .collect(Collectors.toList());
    }
    

    
}
