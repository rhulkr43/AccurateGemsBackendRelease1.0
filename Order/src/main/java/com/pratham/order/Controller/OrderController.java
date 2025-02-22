package com.pratham.order.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.pratham.order.Entity.Cart;
import com.pratham.order.Entity.Order;
import com.pratham.order.Entity.OrderItem;
import com.pratham.order.Entity.Product;
import com.pratham.order.Repository.CartRepository;
import com.pratham.order.Repository.OrderRepository;
import com.pratham.order.Repository.ProductRepository;
import com.pratham.order.Response.ApiResponse;
import com.pratham.order.Service.OrderService;
import com.pratham.order.bean.CartDTO;
import com.pratham.order.bean.ProductDetails;
import com.pratham.order.bean.ProductResponse;

import jakarta.transaction.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.StringJoiner;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;
    @Autowired
    private OrderRepository orderRepository;
	@Autowired
	private ProductRepository productRepository;
 @Autowired
 private CartRepository cartRepository;
   
 @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    @PostMapping
  public ApiResponse createOrder(@RequestBody ProductResponse response) {
    	List<ProductDetails> p=	response.getProduct();
    	Map<String,Object> orderdaList1=new HashMap<>();
    	StringJoiner s=new StringJoiner(",");
    	List<Order> orderList=new ArrayList<>();
    	ApiResponse apiResponse=new ApiResponse();
    	Set<String> uniqueAdmin=new HashSet<String>();
    	for(ProductDetails p1:p) {
    		uniqueAdmin.add(p1.getProductuserId());
    	}
    	
    	uniqueAdmin.forEach((ord)->{
    		List<OrderItem>  orderItemList=new ArrayList<>();
        	orderItemList.clear();
    		Order order1=new Order();
    		order1.setAddress(response.getOrder().getAddress());
    		order1.setApprovaldays(response.getOrder().getApprovaldays());
    		order1.setComment(response.getOrder().getComment());
    		order1.setFullname(response.getOrder().getFullname());
    		order1.setOrderType(response.getOrder().getPaymenttype());
    		order1.setPaymenttype("Pending");
    		order1.setOrderType(response.getOrder().getOrderType());
    		order1.setPhoneNumber(response.getOrder().getPhoneNumber());
    		order1.setProductuserId(response.getOrder().getProductuserId());
    		order1.setUserId(response.getOrder().getUserId());
    		p.forEach((orderitem)->{
    			if(orderitem.getProductuserId().equals(ord)) {
    				 OrderItem orderit=new OrderItem();
    				orderit.setPrice(0);
    				orderit.setProductId(orderitem.getProductId());
    				orderit.setQuantity(orderitem.getQuantity());
    				orderit.setUserId(response.getOrder().getUserId());
    				orderit.setProductName(orderitem.getProductName());
    				orderit.setAppoved_date(LocalDateTime.now());
    				orderit.setOrderstatus(response.getOrder().getOrderType());
    				orderit.setDate_return(LocalDateTime.now());
    				orderItemList.add(orderit);
    				order1.setProductuserId(Long.parseLong(ord));
    		
    			}
    			order1.setOrderItems(orderItemList);
    			
//    			if(orderitem.getProductuserId().equals(ord)) {
//    				

//    			}
    		
    				//System.out.println("Order: " + order1.getUserId()+"=="+order1.getOrderItems().size());
    			
    		});
    		Order orderl=orderService.createOrder(order1);
    	
    		s.add(orderl.getOrderNumber());
    		
    	});
    	orderdaList1.put("order", s);
    	
    	apiResponse.setStatus(true);
    	
		return apiResponse;
    	
    }
  @PutMapping("/update/{id}")
  public ApiResponse updateOrder(@PathVariable("id") Long id,@RequestBody Order order ) {
	return  orderService.createUpdateOrder(id,order);
  }
  
@PostMapping("/product/{id}/{newquantity}")
public boolean product(@PathVariable Long id,@PathVariable int newquantity) {
	Product product=new Product();
	boolean isChange=true;
	Optional<Product> p=productRepository.findById(id);
	if(p.isPresent()) {
		product=p.get();
		
		int existingquantity=Integer.parseInt(product.getQuntity());
		
			int newQuantity=existingquantity+newquantity;
			product.setQuntity(""+newQuantity);
			productRepository.save(product);
			isChange=true;
		}else {
			isChange=false;
		}
		
	
	return isChange;
	
}
    @GetMapping("/{id}")
    public ApiResponse getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteOrder(@PathVariable Long id) {
        orderService.deleteOrder(id);
    }
    
  @GetMapping("productuserid/{userId}/{type}")
  public ApiResponse ByAdmin(@PathVariable Long userId,@PathVariable String type) {
        return orderService.getOrderByUserId(userId,type);
    }
  
  @GetMapping("userid/{userId}/{type}")
  public ApiResponse ByUser(@PathVariable Long userId,@PathVariable String type) {
        return orderService.getOrderByRequestor(userId,type);
    }
  @GetMapping("deletefromorderItems/{id}/{orderno}")
  public ApiResponse deletefromorderItems(@PathVariable Long id,@PathVariable String orderno) {
        return orderService.deletefromapprovalList(id,orderno);
    }
  @GetMapping("deletefromorderItems1/{id}/{orderno}")
  public ApiResponse deletefromorderItems1(@PathVariable Long id,@PathVariable String orderno) {
        return orderService.deletefromapprovalList1(id,orderno);
    }
  @GetMapping("getReturnListBy/{type}/{id}")
  public ApiResponse getReturnListByUser(@PathVariable String type,@PathVariable Long id) {
        return orderService.getReturnListByUser(id,type);
    }
  @GetMapping("getReturnUpdate/{id}/{status}")
  public ApiResponse getReturnListByUser(@PathVariable Long id,@PathVariable String status) {
        return orderService.getReturnUpdate(id,status);
    }
 @PostMapping("orderItemUpdate/{orderId}/{orderItemId}")
 public ApiResponse orderItemUpdate(@PathVariable("orderId") Long orderId,@PathVariable("orderItemId") Long orderItemId,@RequestBody OrderItem orderItem) {
	 return orderService.FinalUpdate(orderId,orderItemId,orderItem);
 }
 @PostMapping("orderItemUpdatereturn/{orderId}/{orderItemId}")
 public ApiResponse orderItemReturn(@PathVariable("orderId") Long orderId,@PathVariable("orderItemId") Long orderItemId,@RequestBody OrderItem orderItem) {
	 return orderService.orderItemUpdate(orderId,orderItemId,orderItem);
 }
 @PostMapping("/orderconfirm/{id}")
 public ApiResponse orderconfirm(@PathVariable("id") Long id,@RequestBody Order order) {
		 return orderService.orderconfirm(id,order);
 }
 @PostMapping("/orderbyreturn/{ordernumber}")
 public ApiResponse orderconfirm(@PathVariable("ordernumber") String ordernumber) {
	
	 return orderService.ordernumber(ordernumber);
 }
 
 @PutMapping("/orderItemdelete/{id}")
 public ApiResponse deleteorderItem(@PathVariable("id") Long id) {
	 return orderService.deleteorderItem(id);
 }
 @DeleteMapping("/orderdelete/{id}")
 public ApiResponse deleteorder(@PathVariable("id") Long id) {
	 return orderService.deleteorder(id);
 }
}
