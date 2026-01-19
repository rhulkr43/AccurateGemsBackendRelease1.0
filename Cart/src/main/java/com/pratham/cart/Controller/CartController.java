package com.pratham.cart.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.pratham.cart.ApiResponse.ApiResponse;
import com.pratham.cart.DTO.QrCode;
import com.pratham.cart.Entity.Cart;
import com.pratham.cart.Service.CartService;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/cart")
public class CartController {
    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    // Async update quantity
    @GetMapping("updateQuantity/{id}/{quantity}")
    public CompletableFuture<ApiResponse> updateQuantity(@PathVariable("id") Long id, @PathVariable("quantity") int quantity) {
        return cartService.updateQuantity(id, quantity);
    }

    // Async get cart items by user
    @GetMapping("userId/{userId}")
    public CompletableFuture<ApiResponse> getItemById(@PathVariable("userId") long userId) {
        return cartService.getAllItems(userId);
    }

    // Async checkout order (same as getAllItems for now)
    @GetMapping("checkoutorder/{userId}")
    public CompletableFuture<ApiResponse> checkoutorder(@PathVariable("userId") long userId) {
        return cartService.getAllItems(userId);
    }
    

    // Async add item
    @PostMapping
    public CompletableFuture<Cart> addItem(@RequestBody Cart cartItem) {
        return cartService.addItem(cartItem);
    }
   
   @PostMapping("/qrCode")
   public CompletableFuture<ApiResponse> addToCartFromQrCode(@RequestBody QrCode qrcode) {
	   return cartService.createQrCode(qrcode);
   }


    // Async update item
    @PutMapping("/{id}")
    public CompletableFuture<ResponseEntity<Cart>> updateItem(@PathVariable Long id, @RequestBody Cart updatedCartItem) {
        return cartService.updateItem(id, updatedCartItem)
                .thenApply(ResponseEntity::ok)
                .exceptionally(ex -> ResponseEntity.notFound().build());
    }

    // Async delete item
    @DeleteMapping("/{id}")
    public CompletableFuture<ResponseEntity<Void>> deleteItem(@PathVariable Long id) {
        return cartService.deleteItem(id)
                .thenApply(v -> ResponseEntity.noContent().build());
    }
   
   
}
