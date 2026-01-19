package com.pratham;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import com.pratham.DTO.CategoryDTO;
import com.pratham.DTO.ProductDTO;
import com.pratham.DTO.SupilerDTO;
import com.pratham.DTO.UserDTO;

import reactor.core.publisher.Mono;

@Component
public class UtillsConstraints {
	 @Value("${BASE_URL}")
	private String BASE_URL;
    //private String BASE_URL = "http://localhost";

    @Value("${USER_BY_ID}")
    private String USER_BY_ID;
    @Value("${SUPILLER_BY_USER_Id}")
    private String SUPILLER_BY_USER_Id;
    @Value("${PRODUCT_BY_ID}")
    private String PRODUCT_BY_ID;
    @Value("${LIST_CATEGORY}")
    private String LIST_CATEGORY;
    
    
    private RestTemplate restTemplate;
    @Autowired
    private WebClient webClient;
    // ✅ Async fetch user
    public CompletableFuture<UserDTO> getUserById(Long id) {
        System.out.println("BASE_URL + USER_BY_ID + id " + BASE_URL + USER_BY_ID + id);

        return webClient.get()
                .uri(BASE_URL + USER_BY_ID + id)
                .retrieve()
                .bodyToMono(UserDTO.class)   // still uses WebClient under the hood
                .toFuture()                  // convert Mono → CompletableFuture
                .exceptionally(e -> {
                    // log error if needed
                    return null;  // or return a default UserDTO
                });
    }
    public UserDTO getUserDTOById(Long id) {
        String url = BASE_URL + USER_BY_ID + id;

        return webClient.get()
                        .uri(url)
                        .retrieve()
                        .bodyToMono(UserDTO.class)  // use Mono for single object
                        .block();                   // block to get the result synchronously
    }
    public List<ProductDTO> getProductById(Long productId) {
        String url = BASE_URL+PRODUCT_BY_ID + productId; // relative URL if baseUrl is set in WebClient
        return webClient.get()
                .uri(url)
                .retrieve()
                .bodyToFlux(ProductDTO.class)   // use Flux for multiple items
                .collectList()                 // collect into a List
                .block();                             // block to get the result synchronously
    }
    public List<CategoryDTO> getCategory() {
        String url = BASE_URL+LIST_CATEGORY; // relative URL if baseUrl is set in WebClient
        return webClient.get()
                .uri(url)
                .retrieve()
                .bodyToFlux(CategoryDTO.class)   // use Flux for multiple items
                .collectList()                 // collect into a List
                .block();                             // block to get the result synchronously
    }
    
    
public CompletableFuture<List<SupilerDTO>> getSupillerByUserId(Long userId) {
	System.out.println("BASE_URL + SUPILLER_BY_USER_Id + userId"+BASE_URL + SUPILLER_BY_USER_Id + userId);
    return webClient.get()
            .uri(BASE_URL + SUPILLER_BY_USER_Id + userId)
            .retrieve()
            .bodyToMono(new ParameterizedTypeReference<List<SupilerDTO>>() {})
            .toFuture() // convert Mono → CompletableFuture
            .exceptionally(e -> {
                // log error if needed
                return List.of(); // return empty list on error
            });
}
}
