package com.pratham.cart;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.reactive.function.client.WebClient;

import com.pratham.cart.DTO.CategoryDTO;
import com.pratham.cart.DTO.ShapeDTO;
import com.pratham.cart.DTO.UserDTO;

import reactor.core.publisher.Mono;

public class ConstrainUtills {

    private String BASE_URL = "http://103.185.75.110";
   // private String BASE_URL = "http://localhost";

    @Value("${USER_BY_ID}")
    private String USER_BY_ID;

    @Value("${CATEGORY_LIST}")
    private String CategoryList;

    @Value("${SHAPE_LIST}")
    private String SHAPE;

 
    @Autowired
    private WebClient webClient;

    // ✅ Load shapes async at startup
  

    // ✅ Async fetch user
    public Mono<UserDTO> getUserById(Long id) {
      return webClient.get()
                .uri(BASE_URL + USER_BY_ID + id)
                .retrieve()
                .bodyToMono(UserDTO.class)
                .onErrorResume(e -> Mono.empty());
    }

    // ✅ Async fetch category by name
    public Mono<CategoryDTO> getCategoryByName(String name) {
        return webClient.get()
                .uri(BASE_URL + USER_BY_ID + "/name/" + name)
                .retrieve()
                .bodyToMono(CategoryDTO.class)
                .onErrorResume(e -> Mono.empty());
    }

    // ✅ Async preload all shapes into cache
    public Mono<ShapeDTO> ShapeList(Long id) {
    	System.out.println("BASE_URL + SHAPE+id"+BASE_URL + SHAPE+id);
        return webClient.get()
                .uri(BASE_URL + SHAPE+id)
                .retrieve()
                .bodyToMono(ShapeDTO.class)
                .onErrorResume(e -> Mono.empty());
    }



    // ✅ Async fetch category by type
    public Mono<CategoryDTO> getCategoryByType(String type) {
        return webClient.get()
                .uri(BASE_URL + USER_BY_ID + "/type/" + type)
                .retrieve()
                .bodyToMono(CategoryDTO.class)
                .onErrorResume(e -> Mono.empty());
    }
}
