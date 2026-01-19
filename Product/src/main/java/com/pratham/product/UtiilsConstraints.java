package com.pratham.product;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import com.pratham.product.DTO.CategoryDTO;
import com.pratham.product.DTO.ShapeDTO;
import com.pratham.product.DTO.UserDTO;

import jakarta.annotation.PostConstruct;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@Component
public class UtiilsConstraints {

    private String BASE_URL = "http://103.185.75.110";
    //private String BASE_URL = "http://localhost";

    @Value("${USER_BY_ID}")
    private String USER_BY_ID;

    @Value("${VENDOR_BY_USER}")
    private String VENDOR_BY_USER;

    @Value("${CATEGORY_LIST}")
    private String CategoryList;

    @Value("${SHAPE_LIST}")
    private String SHAPE;

    @Value("${SHAPE_ALL_LIST}")
    private String SHAPE_ALL_LIST;

    @Autowired
    private WebClient webClient;

    // Cache for shapes and categories
    private final Map<Long, ShapeDTO> shapeCache = new ConcurrentHashMap<>();
    private final Map<String, CategoryDTO> categoryCache = new ConcurrentHashMap<>();

    // ---------------- Preload caches at startup ----------------
    @PostConstruct
    public void preloadData() {
        preloadAllShapes();
        preloadAllCategories();
    }

    private void preloadAllShapes() {
        getShapeAllAsync()
            .flatMapMany(Flux::fromIterable)
            .doOnNext(shape -> shapeCache.put(shape.getId(), shape))
            .subscribe(); // async preload
    }

    private void preloadAllCategories() {
        getCategoryListAsync()
            .flatMapMany(Flux::fromIterable)
            .doOnNext(category -> categoryCache.put(category.getCatName(), category))
            .subscribe(); // async preload
    }

    // ---------------- Async fetch user/vendor ----------------
    public Mono<UserDTO> getUserByIdAsync(Long id) {
    	System.out.println("BASE_URL + USER_BY_ID + id"+BASE_URL + USER_BY_ID + id);
        return webClient.get()
                .uri(BASE_URL + USER_BY_ID + id)
                .retrieve()
                .bodyToMono(UserDTO.class)
                .subscribeOn(Schedulers.boundedElastic())
                .onErrorResume(e -> Mono.empty());
    }

    public Mono<UserDTO> getVendorByIdAsync(Long id) {
        return webClient.get()
                .uri(BASE_URL + VENDOR_BY_USER + id)
                .retrieve()
                .bodyToMono(UserDTO.class)
                .subscribeOn(Schedulers.boundedElastic())
                .onErrorResume(e -> Mono.empty());
    }

    // Fetch user and attach vendor info
    public Mono<UserDTO> getUserWithVendor(Long userId) {
        return getUserByIdAsync(userId)
                .flatMap(user -> getVendorByIdAsync(Long.parseLong(user.getVendorid()))
                        .map(vendor -> {
                            user.setVendorid(vendor.getVendorid());
                            return user;
                        })
                );
    }

    // ---------------- Async fetch category ----------------
    public Mono<CategoryDTO> getCategoryByNameAsync(String name) {
        if(categoryCache.containsKey(name)) {
            return Mono.just(categoryCache.get(name));
        }
        return webClient.get()
                .uri(BASE_URL + USER_BY_ID + "/name/" + name)
                .retrieve()
                .bodyToMono(CategoryDTO.class)
                .subscribeOn(Schedulers.boundedElastic())
                .onErrorResume(e -> Mono.empty());
    }

    public Mono<CategoryDTO> getCategoryByTypeAsync(String type) {
        return webClient.get()
                .uri(BASE_URL + USER_BY_ID + "/type/" + type)
                .retrieve()
                .bodyToMono(CategoryDTO.class)
                .subscribeOn(Schedulers.boundedElastic())
                .onErrorResume(e -> Mono.empty());
    }

    public Mono<List<CategoryDTO>> getCategoryListAsync() {
        return webClient.get()
                .uri(BASE_URL + CategoryList)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<CategoryDTO>>() {})
                .subscribeOn(Schedulers.boundedElastic())
                .onErrorResume(e -> Mono.just(List.of()));
    }

    // ---------------- Async fetch shapes ----------------
    public Mono<ShapeDTO> getShapeByIdAsync(Long id) {
        if(shapeCache.containsKey(id)) {
            return Mono.just(shapeCache.get(id));
        }
        return webClient.get()
                .uri(BASE_URL + SHAPE + id)
                .retrieve()
                .bodyToMono(ShapeDTO.class)
                .subscribeOn(Schedulers.boundedElastic())
                .onErrorResume(e -> Mono.empty());
    }

    public Mono<List<ShapeDTO>> getShapeAllAsync() {
        return webClient.get()
                .uri(BASE_URL + SHAPE_ALL_LIST)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<ShapeDTO>>() {})
                .subscribeOn(Schedulers.boundedElastic())
                .onErrorResume(e -> Mono.just(List.of()));
    }

    // Parallel fetch multiple shapes by IDs
    public Mono<List<ShapeDTO>> getShapesByIds(List<Long> ids) {
        return Flux.fromIterable(ids)
                .flatMap(this::getShapeByIdAsync)
                .collectList();
    }

    // ---------------- Synchronous fallback if needed ----------------
    public UserDTO getUserDTOById(Long id) {
        return getUserByIdAsync(id).block();
    }

    public ShapeDTO getShapeDTOById(Long id) {
        return getShapeByIdAsync(id).block();
    }

    public List<ShapeDTO> getShapeAll() {
        return getShapeAllAsync().block();
    }
}
