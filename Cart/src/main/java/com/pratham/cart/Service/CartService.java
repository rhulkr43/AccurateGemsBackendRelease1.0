package com.pratham.cart.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.pratham.cart.ConstrainUtills;
import com.pratham.cart.ApiResponse.ApiResponse;
import com.pratham.cart.DTO.QrCode;
import com.pratham.cart.Entity.Cart;
import com.pratham.cart.Entity.Product;
import com.pratham.cart.Entity.User;
import com.pratham.cart.Repository.CartRepository;
import com.pratham.cart.Repository.LoginRepository;
import com.pratham.cart.Repository.ProductRepository;

import java.util.*;
import java.util.concurrent.CompletableFuture;

@Service
public class CartService {

    private final CartRepository cartItemRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private LoginRepository loginRepository;


    public CartService(CartRepository cartItemRepository) {
        this.cartItemRepository = cartItemRepository;
    }
    @Async
    public CompletableFuture<ApiResponse> createQrCode(QrCode qrCode) {
        return CompletableFuture.supplyAsync(() -> {
            ApiResponse apiResponse = new ApiResponse();
            Map<String, Object> data = new HashMap<>();
            
            try {
                // Step 1: Find user
                Optional<User> userOpt = loginRepository.findById(qrCode.getUserId());
                if (userOpt.isEmpty()) {
                    apiResponse.setStatus(false);
                    apiResponse.setMessage("Invalid UserId");
                    return apiResponse;
                }
                
                User userdata = userOpt.get();
                
                // Step 2: Check user status
                if (!"Active".equals(userdata.getStatus())) {
                    apiResponse.setStatus(false);
                    apiResponse.setMessage("User has been In Active");
                    return apiResponse;
                }
                
                // Step 3: Check user role
                if (!"User".equals(userdata.getRole())) {
                    apiResponse.setStatus(false);
                    apiResponse.setMessage("User Not Authorized");
                    return apiResponse;
                }
                
                // Step 4: Find product
                Optional<Product> productOpt = productRepository.findById(qrCode.getProductId());
                if (productOpt.isEmpty()) {
                    apiResponse.setStatus(false);
                    apiResponse.setMessage("Invalid Product Id");
                    return apiResponse;
                }
                
                Product product = productOpt.get();
                
                // Step 5: Check product quantity
                if (Integer.parseInt(product.getQuntity()) <= 0) {
                    apiResponse.setStatus(false);
                    apiResponse.setMessage("Product quantity is zero");
                    return apiResponse;
                }
                
                // Step 6: Handle cart operations
                Optional<Cart> validateOpt = cartItemRepository.getValidateCart(qrCode.getUserId(), qrCode.getProductId());
                Cart cart;
                
                if (validateOpt.isPresent()) {
                    cart = validateOpt.get();
                   int productQuantity=Integer.parseInt(product.getQuntity());
                   System.out.println("productQuantity"+productQuantity+"Cart"+cart.getQuantity());
                   if(productQuantity>cart.getQuantity()) {
                	   cart.setQuantity(cart.getQuantity() + 1);
                   }
                    
                } else {
                    cart = new Cart();
                    cart.setProductId(qrCode.getProductId());
                    cart.setProductName(product.getProductname());
                    cart.setProductuserId(product.getCreatedBy());
                    cart.setQuantity(1);
                    cart.setUserId(userdata.getId());
                    cart.setProductImage(product.getImagename());
                    cart.setProductIsApproval(product.getIsapproval());
                    cart.setTempProductId(userdata.getVendorid());
                }
                
                // Step 7: Save cart
                Cart savedCart = cartItemRepository.save(cart);
                
                data.put("list", savedCart);
                apiResponse.setData(data);
                apiResponse.setMessage("Product Added into the Cart");
                apiResponse.setStatus(true);
                
            } catch (Exception e) {
                apiResponse.setStatus(false);
                apiResponse.setMessage("Error processing QR code: " + e.getMessage());
            }
            
            return apiResponse;
        });
    }
    @Async
    public CompletableFuture<Cart> addItem(Cart cartItem) {
        return CompletableFuture.supplyAsync(() -> {
            if (cartItem.getUserId() <= 0) return cartItem;

            Optional<Cart> existingCart = cartItemRepository.getValidateCart(cartItem.getUserId(), cartItem.getProductId());
            Cart cartToSave;

            if (existingCart.isPresent()) {
                cartToSave = existingCart.get();
                productRepository.findById(cartToSave.getProductId()).ifPresent(p -> {
                    int stock = Integer.parseInt(p.getQuntity());
                    int updatedQty = cartItem.getQuantity() + cartToSave.getQuantity();
                    cartToSave.setQuantity(Math.min(updatedQty, stock));
                });
            } else {
                cartToSave = cartItem;
            }

            return cartItemRepository.save(cartToSave);
        });
    }

    @Async
    public CompletableFuture<ApiResponse> updateQuantity(Long id, int quantity) {
        return CompletableFuture.supplyAsync(() -> {
            ApiResponse apiResponse = new ApiResponse();
            Optional<Cart> cart = cartItemRepository.findById(id);

            if (cart.isPresent()) {
                Cart c = cart.get();
                productRepository.findById(c.getProductId()).ifPresentOrElse(p -> {
                    int stock = Integer.parseInt(p.getQuntity());
                    if (stock >= c.getQuantity() + quantity) {
                        c.setQuantity(c.getQuantity() + quantity);
                        cartItemRepository.save(c);
                        apiResponse.setStatus(true);
                        apiResponse.setMessage("Completed");
                    } else {
                        apiResponse.setStatus(false);
                        apiResponse.setMessage("Quantity Not Matched");
                    }
                }, () -> {
                    apiResponse.setStatus(false);
                    apiResponse.setMessage("Product Not Found");
                });
            } else {
                apiResponse.setStatus(false);
                apiResponse.setMessage("Cart Not Found");
            }

            return apiResponse;
        });
    }

    @Async
    public CompletableFuture<ApiResponse> getAllItems(long userId) {
        return CompletableFuture.supplyAsync(() -> {
            ApiResponse apiResponse = new ApiResponse();
            Map<String, Object> resp = new HashMap<>();
            List<Cart> cartList = cartItemRepository.getCartByUserId(userId);

            if (!cartList.isEmpty()) {
                cartList.forEach(cart -> {
                	
                    String ownerId = !Objects.equals(cart.getTempProductId(), cart.getProductuserId())
                            ? cart.getTempProductId()
                            : cart.getProductuserId();

                    loginRepository.findById(Long.parseLong(ownerId)).ifPresent(cart::setProductowner);
                    productRepository.findById(cart.getProductId()).ifPresent(cart::setProduct);
                });

                resp.put("cartList", cartList);
                apiResponse.setData(resp);
                apiResponse.setStatus(true);
                apiResponse.setMessage("Found");
            } else {
                apiResponse.setStatus(false);
                apiResponse.setMessage("Not Found");
            }

            return apiResponse;
        });
    }

    @Async
    public CompletableFuture<Cart> updateItem(Long id, Cart updatedCartItem) {
        return CompletableFuture.supplyAsync(() ->
                cartItemRepository.findById(id).map(item -> {
                    item.setProductName(updatedCartItem.getProductName());
                    item.setPrice(updatedCartItem.getPrice());

                    productRepository.findById(updatedCartItem.getProductId()).ifPresent(p -> {
                        int stock = Integer.parseInt(p.getQuntity());
                        updatedCartItem.setQuantity(Math.min(updatedCartItem.getQuantity(), stock));
                    });

                    item.setQuantity(updatedCartItem.getQuantity());
                    item.setProductId(updatedCartItem.getProductId());
                    item.setUserId(updatedCartItem.getUserId());
                    item.setProductIsApproval(updatedCartItem.getProductIsApproval());

                    return cartItemRepository.save(item);
                }).orElseThrow(() -> new RuntimeException("Item not found"))
        );
    }

    @Async
    public CompletableFuture<Void> deleteItem(Long id) {
        return CompletableFuture.runAsync(() -> cartItemRepository.deleteById(id));
    }
    
   
    
}
