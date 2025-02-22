package com.pratham.cart.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pratham.cart.ApiResponse.ApiResponse;
import com.pratham.cart.Entity.Cart;
import com.pratham.cart.Entity.Product;
import com.pratham.cart.Entity.User;
import com.pratham.cart.Repository.CartRepository;
import com.pratham.cart.Repository.LoginRepository;
import com.pratham.cart.Repository.ProductRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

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
    
    public Cart  addItem(Cart cartItem) {
    Optional<Cart> cart=cartItemRepository.getValidateCart(cartItem.getUserId(),cartItem.getProductId());
    Cart cartItem1=null;
    if(cart.isPresent()) {
    	 cartItem1=cart.get();
    	
    	Optional<Product> p=productRepository.findById(cartItem1.getProductId());
    	if(p.isPresent()) {
    		Product p1=p.get();
    		int qunaty=Integer.parseInt(p1.getQuntity());
    		int updateQu=cartItem.getQuantity()+cartItem1.getQuantity();
    
    		if(updateQu>qunaty) {
    			cartItem1.setQuantity(Integer.parseInt(p1.getQuntity()));
    		}else {
    			cartItem1.setQuantity(updateQu);
    		    
    		}
    		
    	}
    }else {
    	cartItem1=cartItem;
    }
    	return cartItemRepository.save(cartItem1); 
	//return cartItem; 
    	
    }
    public ApiResponse getAllItems(long userId) {
    	ApiResponse apiResponse=new ApiResponse();
    	Map<String,Object> resp=new HashMap<String,Object>();
    	List<Cart> cart1=cartItemRepository.getCartByUserId(userId);
    	if(cart1.size()>0) {
    		cart1.forEach((cart2)->{
    		
    		Optional<Product> prod=productRepository.findById(cart2.getProductId());
    		if(prod.isPresent()) {
    			Product p=prod.get();
    			cart2.setProduct(p);
    		}
    		Optional<User> productowner=loginRepository.findById(Long.parseLong(cart2.getProductuserId()));
    		if(productowner.isPresent()) {
    			User u1=productowner.get();
    			cart2.setProductowner(u1);
    		}
    		});
    		resp.put("cartList", cart1);
    		apiResponse.setData(resp);
    		apiResponse.setStatus(true);
    		apiResponse.setMessage("Found");
    	}else {
    		apiResponse.setStatus(false);
    		apiResponse.setMessage("Not Found");
    	}
        return apiResponse;
    }

    public Cart updateItem(Long id, Cart updatedCartItem) {
        return cartItemRepository.findById(id).map(item -> {
            item.setProductName(updatedCartItem.getProductName());
           item.setPrice(updatedCartItem.getPrice());
            Optional<Product> p=productRepository.findById(updatedCartItem.getProductId());
        	if(p.isPresent()) {
        		Product p1=p.get();
        		int qunaty=Integer.parseInt(p1.getQuntity());
        		if(updatedCartItem.getQuantity()>qunaty) {
        			updatedCartItem.setQuantity(qunaty);
        		}else {
        			updatedCartItem.setQuantity(updatedCartItem.getQuantity());
            		
        		}
        		
        	}
        	item.setQuantity(updatedCartItem.getQuantity());
            item.setProductId(updatedCartItem.getProductId());
            item.setUserId(updatedCartItem.getUserId());
            item.setProductIsApproval(updatedCartItem.getProductIsApproval());
            return cartItemRepository.save(item);
            
        }).orElseThrow(() -> new RuntimeException("Item not found"));
    }

    public void deleteItem(Long id) {
        cartItemRepository.deleteById(id);
    }
}
