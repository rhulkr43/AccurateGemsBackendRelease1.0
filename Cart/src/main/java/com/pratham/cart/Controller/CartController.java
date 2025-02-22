package com.pratham.cart.Controller;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.pratham.cart.ApiResponse.ApiResponse;
import com.pratham.cart.Entity.Cart;
import com.pratham.cart.Service.CartService;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartController {
    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }


  

    @GetMapping("userId/{userId}")
    public ApiResponse getItemById(@PathVariable("userId") long userId) {
        return cartService.getAllItems(userId);
                
    }
    @GetMapping("checkoutorder/{userId}")
    public ApiResponse checkoutorder(@PathVariable("userId") long userId) {
        return cartService.getAllItems(userId);
                
    }
    @PostMapping
    public Cart addItem(@RequestBody Cart cartItem) {
        return cartService.addItem(cartItem);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cart> updateItem(@PathVariable Long id, @RequestBody Cart updatedCartItem) {
        try {
            return ResponseEntity.ok(cartService.updateItem(id, updatedCartItem));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) {
        cartService.deleteItem(id);
        return ResponseEntity.noContent().build();
    }
}
