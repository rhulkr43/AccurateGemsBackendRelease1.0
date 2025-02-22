package com.pratham.order.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pratham.order.Entity.Cart;
import com.pratham.order.Entity.Order;
import com.pratham.order.Entity.OrderItem;
import com.pratham.order.Entity.OrderReturn;
import com.pratham.order.Entity.Product;
import com.pratham.order.Entity.User;
import com.pratham.order.Repository.CartRepository;
import com.pratham.order.Repository.OrderItemRepository;
import com.pratham.order.Repository.OrderRepository;
import com.pratham.order.Repository.OrderReturnRepository;
import com.pratham.order.Repository.ProductRepository;
import com.pratham.order.Repository.UserRepository;
import com.pratham.order.Response.ApiResponse;
import com.pratham.order.bean.CartDTO;
import com.pratham.order.bean.CartDTO.OrderItemDTO;

import jakarta.transaction.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private OrderItemRepository orderItemRepository;
    @Autowired 
    private CartRepository cartRepository;

    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private OrderReturnRepository orderReturnRepository;
   
    
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Transactional
    public Order createOrder(Order order) {
    	deletefromcart(order);
    	 return orderRepository.save(order);
    }
    @Transactional
public ApiResponse createUpdateOrder(Long id,Order order) {
	ApiResponse apiResponse=new ApiResponse();
	Map<String,Object> data=new HashMap<String,Object>();

	List<OrderItem> newItemList=new ArrayList<>();
	
		Optional<Order> order1=orderRepository.findById(id);
		if(order1.isPresent()) {
			Order ordernew=order1.get();
			ordernew.setStatus(order.getOrderType());
			ordernew.setApprovedDate(LocalDateTime.now());
			ordernew.setApproverComment(order.getApproverComment());
			ordernew.setOrderType(order.getOrderType());
			if(ordernew.getStatus().equals("Approved")) {
				List<OrderItem> orderItemremove=new ArrayList<>();
				List<OrderItem> productlist=ordernew.getOrderItems();
				productlist.forEach((p)->{
					p.setOrderstatus(order.getOrderType());
					
					Optional<Product> p1=productRepository.findById(p.getProductId());
					if(p1.isPresent()) {
						Product p2=p1.get();
						int pq=Integer.parseInt(p2.getQuntity());
						if(pq<p.getQuantity()) {
							if(p2.getQuntity().equals("0") ) {
								orderItemremove.add(p);
							}else {
								p.setQuantity(Integer.parseInt(p2.getQuntity()));
								orderItemRepository.save(p);
								p2.setQuntity("0");
								productRepository.save(p2);
							System.out.print("ok having Not 0 value"+p.getQuantity());
								
								
							}
						
						}else {
							if(ordernew.getStatus().equals("Rejected")) {
								
							}else {
								int qupdate=Integer.parseInt(p2.getQuntity())-p.getQuantity();
								p2.setQuntity(""+qupdate);
								productRepository.save(p2);
							}
						
						}
					}
							
				});
				productlist.removeAll(orderItemremove);
				ordernew.setOrderItems(productlist);
			orderRepository.save(ordernew);
				if(ordernew.getOrderItems().size()>0) {
					data.put("order", ordernew);
					apiResponse.setData(data);
					apiResponse.setMessage("Approved");
					apiResponse.setStatus(true);
				}
				else {
				//	orderRepository.delete(ordernew);
					
					apiResponse.setData(data);
					apiResponse.setMessage("orderdelete");
					apiResponse.setStatus(true);
				}
			}
		if(ordernew.getStatus().equals("Rejected")) {
			orderRepository.delete(ordernew);
			apiResponse.setMessage("Rejected");
			apiResponse.setStatus(true);
		}
	
			
			
		}else {
			apiResponse.setMessage("wrong");
			apiResponse.setStatus(false);
		}

	return apiResponse;
}
    public void removeCommonData(List<OrderItem> list1, List<OrderItem> list2) {
        // Remove common elements from list1
        list1.removeIf(item1 -> list2.stream()
                .anyMatch(item2 -> item1.getId().equals(item2.getId())));
    }
    public ApiResponse getOrderById(Long id) {
    	ApiResponse apiResponse=new ApiResponse();
    	Map<String,Object> object=new HashMap<String,Object>();
    	Optional<Order> order1=orderRepository.findById(id);
    	 if(order1.isPresent()) {
    		Order order=order1.get();
    			Optional<User> user=userRepository.findById(order.getUserId());
    			if(user.isPresent()) {
    				order.setRequestor(user.get());
    			}
    			Optional<User> admin=userRepository.findById(order.getProductuserId());
    			if(admin.isPresent()) {
    				order.setAdmin(admin.get());
    			}
    		
    		List<OrderItem> orderItem=order.getOrderItems();
    		orderItem.forEach((p)->{
    			Optional<Product> p1=productRepository.findById(p.getProductId());
    			if(p1.isPresent()) {
    				p.setProduct(p1.get());
    				
    			}
    			    	
    		});
    		object.put("orderbyid", order);
    		
    		apiResponse.setStatus(true);
    		apiResponse.setMessage("Found");
    		apiResponse.setData(object);
    
    	}else {
    		apiResponse.setStatus(false);
    		apiResponse.setMessage("No Product Found");
    	}
        return apiResponse;
    }

    public void deleteOrder(Long id) {
        orderItemRepository.deletefromorderItem(id);
    }
    public ApiResponse getOrderByUserId(Long id,String type) {
    	ApiResponse apiResponse=new ApiResponse();
    	Map<String,Object> object=new HashMap<String,Object>();
    	List<Order> orders = orderRepository.findByUserId(id, type);
    	List<Order> filteredOrders = new ArrayList<>();

    	if (!orders.isEmpty()) {
    	    for (Order order : orders) {
    	        List<OrderItem> orderItems = order.getOrderItems();
    	        
    	        if (orderItems != null && !orderItems.isEmpty()) {
    	            Optional<User> requestor = userRepository.findById(order.getUserId());
    	            requestor.ifPresent(order::setRequestor);
    	            Optional<User> admin = userRepository.findById(order.getProductuserId());
    	            admin.ifPresent(order::setAdmin);
    	            filteredOrders.add(order);
    	        }
    	    }
    	

    	object.put("order", filteredOrders);
    
    			apiResponse.setStatus(true);
    		apiResponse.setMessage("Found");
    		apiResponse.setData(object);
    
    	}else {
    		apiResponse.setStatus(false);
    		apiResponse.setMessage("No Product Found");
    	}
        return apiResponse;
    }
    public ApiResponse getOrderByRequestor(Long id,String type) {
    	ApiResponse apiResponse=new ApiResponse();
    	Map<String,Object> object=new HashMap<String,Object>();
    	List<Order> orders=orderRepository.findByRequestor(id,type);
        List<Order> filteredOrders = new ArrayList<>();
	    
    	if (!orders.isEmpty()) {
    	    for (Order order : orders) {
    	        List<OrderItem> orderItems = order.getOrderItems();
    	        orderItems.stream().filter((p)->p.getOrderstatus().equals(type)).toList();
    	        if (orderItems != null && !orderItems.isEmpty()) {
    	        	orderItems.forEach((p)->{
    	        		 Optional<User> requestor = userRepository.findById(p.getUserId());
    	    	            requestor.ifPresent(order::setRequestor);
    	    	            Optional<User> admin = userRepository.findById(order.getProductuserId());
    	    	            admin.ifPresent(order::setAdmin);
    	    	            Optional<Product> p1=productRepository.findById(p.getProductId());
    	    	            if(p1.isPresent()) {
    	    	            	p.setProduct(p1.get());
    	    	            }
    	    	           
    	        	});
    	        	order.setOrderItems(orderItems);
    	           
    	        }
    	        
    	    }
    	

    	object.put("order", orders);
    			apiResponse.setStatus(true);
    		apiResponse.setMessage("Found");
    		apiResponse.setData(object);
    
    	}else {
    		apiResponse.setStatus(false);
    		apiResponse.setMessage("No Product Found");
    	}
        return apiResponse;
    }
    
    public ApiResponse getReturnListByUser(Long id,String type) {
    	ApiResponse apiResponse=new ApiResponse();
    	Map<String,Object> object=new HashMap<String,Object>();
    	List<OrderReturn> orderReturnList=new ArrayList<>();
    	if(type.equals("user")) {
    		orderReturnList=orderReturnRepository.findByUserId(id);
    	}
    	if(type.equals("admin")) {
     		orderReturnList=orderReturnRepository.findByAdmin(id);
     	   
    	}
    	if(orderReturnList.size()>0) {
    		orderReturnList.forEach((order)->{
    			System.out.println("==="+order.getTotal());
    			Optional<Product> pro=productRepository.findById(order.getProductId());
    			if(pro.isPresent()) {
    				Product pro1=pro.get();
    				order.setProduct(pro1);
    			}
    			Optional<User> user=userRepository.findById(order.getUserId());
    			if(user.isPresent()) {
    				order.setRequestor(user.get());
    			}
    			Optional<User> admin=userRepository.findById(order.getProductUserId());
    			if(admin.isPresent()) {
    				order.setAdmin(admin.get());
    			}
    			});
    		object.put("preturn", orderReturnList);
    		apiResponse.setData(object);
    		apiResponse.setStatus(true);
    	}else {
    		apiResponse.setStatus(false);
    	}
    	return apiResponse;
    }
    public ApiResponse ordernumber(String ordernumber) {
    	ApiResponse apiResponse=new ApiResponse();
    	Map<String,Object> object=new HashMap<String,Object>();
    	List<OrderReturn> orderReturnList=new ArrayList<>();
    		orderReturnList=orderReturnRepository.OrderNumber(ordernumber);
    	
    	if(orderReturnList.size()>0) {
    		orderReturnList.forEach((order)->{
    			Optional<Product> pro=productRepository.findById(order.getProductId());
    			if(pro.isPresent()) {
    				Product pro1=pro.get();
    				order.setProduct(pro1);
    			}
    			Optional<User> user=userRepository.findById(order.getUserId());
    			if(user.isPresent()) {
    				order.setRequestor(user.get());
    			}
    			Optional<User> admin=userRepository.findById(order.getProductUserId());
    			if(admin.isPresent()) {
    				order.setAdmin(admin.get());
    			}
    			});
    		object.put("preturn", orderReturnList);
    		apiResponse.setData(object);
    		apiResponse.setStatus(true);
    	}else {
    		apiResponse.setStatus(false);
    	}
    	return apiResponse;
    }
    public ApiResponse getReturnUpdate(Long id,String status) {
    	ApiResponse apiResponse=new ApiResponse();
    	Map<String,Object> object=new HashMap<String,Object>();
    	Optional<OrderReturn> returnorder=orderReturnRepository.findById(id);
    	if(returnorder.isPresent()) {
    		OrderReturn order=returnorder.get();
    		order.setStatus(status);
    		if(status.equals("Approved")) {
    		Optional<Product> p=productRepository.findById(order.getProductId());
    		if(p.isPresent()) {
    			Product p1=p.get();
    			int p1q=Integer.parseInt(p1.getQuntity())+order.getQuantity();
    			p1.setQuntity(""+p1q);
    			productRepository.save(p1);
    			orderReturnRepository.delete(order);
    		}
    		}else {
    		orderReturnRepository.save(order);
    		}
    
    		apiResponse.setStatus(true);
    	}else {
    		apiResponse.setStatus(false);
    	}
    	return apiResponse;
    }
    @Transactional
    public ApiResponse deletefromapprovalList(long id,String orderNumber) {
    	ApiResponse apiResponse=new ApiResponse();
    	Map<String,Object> object=new HashMap<String,Object>();
    	Optional<OrderItem> orderItem=orderItemRepository.findById(id);
    	Optional<Order> orderdataOptional=orderRepository.findById(Long.parseLong(orderNumber));
    	Long orderId; 
    	if(orderItem.isPresent()) {
    		Order orderi=orderdataOptional.get();
    		
    	apiResponse.setStatus(true);
          OrderItem or=	orderItem.get();
    		apiResponse.setMessage("deleted");
    		
    		orderItemRepository.delete(orderItem.get());
    	}else {
    		apiResponse.setStatus(false);
    		apiResponse.setMessage("deleted");
    	}
    	return apiResponse;
    } @Transactional
    public ApiResponse deletefromapprovalList1(long id,String orderNumber) {
    	ApiResponse apiResponse=new ApiResponse();
    	Map<String,Object> object=new HashMap<String,Object>();
    	Optional<OrderItem> orderItem=orderItemRepository.findById(id);
    	Optional<Order> orderdataOptional=orderRepository.findById(Long.parseLong(orderNumber));
    	Long orderId; 
    	if(orderItem.isPresent()) {
    		Order orderi=orderdataOptional.get();
    		OrderItem or=	orderItem.get();
    		OrderReturn OrderReturn1=new OrderReturn();
    		OrderReturn1.setDatereturn(LocalDateTime.now());
    		OrderReturn1.setOrderNumber(orderi.getOrderNumber());
    		OrderReturn1.setProductUserId(orderi.getProductuserId());
    		OrderReturn1.setUserId(orderi.getUserId());
    		OrderReturn1.setProductId(or.getProductId());
    		OrderReturn1.setStatus("Pending");
    		OrderReturn1.setQuantity(or.getQuantity());
    		orderReturnRepository.save(OrderReturn1);
    	apiResponse.setStatus(true);
          
    		apiResponse.setMessage("deleted");
    		
    		orderItemRepository.delete(orderItem.get());
    	}else {
    		apiResponse.setStatus(false);
    		apiResponse.setMessage("deleted");
    	}
    	return apiResponse;
    }
    
    @Transactional
    public ApiResponse FinalUpdate(Long orderId,Long orderItemId,OrderItem orderItem) {
    	ApiResponse apiResponse=new ApiResponse();
    	Map<String,Object> object=new HashMap<String,Object>();
    	Optional<Order> order=orderRepository.findById(orderId);
        if(order.isPresent()) {
        	Order orderExisting=order.get();
       orderExisting.setPaymenttype("Delivered");
       	List<OrderItem> existingItem=orderExisting.getOrderItems();
       	List<OrderItem> newItems = new ArrayList<>();
       	Optional<OrderItem> optionalItem = existingItem.stream()
         .filter(p -> p.getId().equals(orderItem.getId())) 
         .findFirst(); 

     if (optionalItem.isPresent()) {
         OrderItem validate = optionalItem.get();
         OrderItem orderItemupdate=validate;
         if(orderItem.getCquantity()==0) {
        	 orderItemupdate.setOrderstatus("final");
        	 orderItemupdate.setQuantity(validate.getQuantity());
        	 orderItemupdate.setAppoved_date(LocalDateTime.now());
        	 newItems.add(orderItemupdate);
         }
         
         else
         {
        	 OrderItem orderItemupdateexiting=validate;
        	  orderItemupdateexiting.setOrderstatus("final");
        	 orderItemupdateexiting.setProductName(orderItem.getProductName());
        	 orderItemupdateexiting.setProductId(orderItem.getProductId());
        	 orderItemupdateexiting.setQuantity(orderItem.getQuantity());
        	 orderItemupdateexiting.setAppoved_date(LocalDateTime.now());
        	 newItems.add(orderItemupdateexiting);
        	 
        	 if(orderItem.getQuantity()!=0) {
        	 OrderItem orderItemupdate1=new OrderItem();
        	 orderItemupdate1.setOrderstatus("Approved");
        	 orderItemupdate1.setProductName(orderItem.getProductName());
        	 orderItemupdate1.setProductId(orderItem.getProductId());
        	 orderItemupdate1.setQuantity(orderItem.getCquantity());
        	 orderItemupdate1.setUserId(orderItem.getUserId());
        	 orderItemupdate1.setAppoved_date(LocalDateTime.now());
        	 newItems.add(orderItemupdate1);
        	 }
        	 if(orderItem.getCquantity()==0) {
        		 orderItemRepository.delete(validate);
        	 }
         }
       orderExisting.setOrderItems(newItems);
 
   orderRepository.save(orderExisting);
 	object.put("final", orderExisting); 
     } else {
         System.out.println("No matching order item found.");
     }

        
         	

     	   apiResponse.setStatus(true);
   		apiResponse.setMessage("final");
   		apiResponse.setData(object);
   	
        }else {
        	apiResponse.setStatus(false);
    		apiResponse.setMessage("deleted");
    	
        }
    		return apiResponse;
    	
    }
    
    @Transactional
    public ApiResponse orderItemUpdate(Long orderId,Long orderItemId,OrderItem orderItem) {
    	ApiResponse apiResponse=new ApiResponse();
    	Map<String,Object> object=new HashMap<String,Object>();
    	Optional<Order> order=orderRepository.findById(orderId);
    
    	OrderItem orderi = null;
    	if(order.isPresent()) {
    		Order order3=order.get();
    	Optional<OrderItem> orderItem1=orderItemRepository.findById(orderItemId);
    	if(orderItem1.isPresent()) {
    	 orderi=orderItem1.get();
    	 if(orderItem.getCquantity()==0) {
    		    OrderReturn orderReturn=new OrderReturn();
        		orderReturn.setProductId(orderi.getProductId());
        		orderReturn.setUserId(orderi.getUserId());
        		orderReturn.setProductUserId(order3.getProductuserId());
        		orderReturn.setOrderNumber(order3.getOrderNumber());
        		orderReturn.setQuantity(orderi.getQuantity());
        		orderReturn.setStatus("Pending");
        		orderReturn.setOrderId(order3.getId());
        		orderReturnRepository.save(orderReturn);
        		 System.out.println("Previous Count"+order3.getOrderItems().size());
        		order3.getOrderItems().remove(orderi);
        		orderItemRepository.delete(orderi);
        	
    	 }else {
    		
    			 
    		
    		 OrderReturn orderReturn=new OrderReturn();
       		orderReturn.setProductId(orderi.getProductId());
       		orderReturn.setUserId(orderi.getUserId());
       		orderReturn.setProductUserId(order3.getProductuserId());
       		orderReturn.setOrderNumber(order3.getOrderNumber());
       		orderReturn.setQuantity(orderItem.getCquantity());
       		orderReturn.setStatus("Pending");
       		orderReturn.setOrderId(order3.getId());
       		orderReturnRepository.save(orderReturn);
    		orderi.setDate_return(LocalDateTime.now());
    		orderi.setQuantity(orderItem.getQuantity());
    		orderi.setOrderstatus("Approved");
    		//order3.getOrderItems().add(orderi);
    		orderItemRepository.save(orderi);

       	 apiResponse.setStatus(true);
    		apiResponse.setMessage("Return");
    		apiResponse.setData(object);
    		
    		 
    	 }
    	 System.out.println("After Count"+order3.getOrderItems().size());
     	
    	 Order newUpdate=orderRepository.save(order3);
    	 object.put("Return", newUpdate);
    	 //validate the OrderItem Existing or not 
    	 List<OrderItem> validateOrderItem=order3.getOrderItems().stream().filter((p)->p.getQuantity()>0).toList();
    	 if(validateOrderItem.size()==0) {
    		 orderRepository.delete(order3);
    	 }
    	 //end of the code
    	 
//    	if(orderItem.getQuantity()==0) {
//    	 orderi.setQuantity(orderi.getQuantity()-orderItem.getQuantity());
//    	    OrderReturn orderReturn=new OrderReturn();
//    		orderReturn.setProductId(orderi.getProductId());
//    		orderReturn.setUserId(orderi.getUserId());
//    		orderReturn.setProductUserId(order3.getProductuserId());
//    		orderReturn.setOrderNumber(order3.getOrderNumber());
//    		orderReturn.setQuantity(orderi.getQuantity());
//    		orderReturn.setStatus("Pending");
//    		orderReturn.setOrderId(order3.getId());
//    		orderReturnRepository.save(orderReturn);
//    		orderItemRepository.delete(orderi);
//    	}else {
//    		List<OrderItem> irem=new ArrayList<>();
//    		 OrderReturn orderReturn=new OrderReturn();
//    		 if(orderItem.getQuantity()>0 && orderi.getQuantity()> orderItem.getQuantity()) {
//    		orderReturn.setProductId(orderi.getProductId());
//    		orderReturn.setUserId(orderi.getUserId());
//    		orderReturn.setProductUserId(order3.getProductuserId());
//    		orderReturn.setOrderNumber(order3.getOrderNumber());
//    		orderReturn.setQuantity(orderItem.getQuantity());
//    		orderReturn.setStatus("Pending");
//    		orderReturn.setOrderId(order3.getId());
//    		orderReturnRepository.save(orderReturn);
//    		 }
//    		 if(orderItem.getQuantity()==orderi.getQuantity()) {
//    			 orderReturn.setProductId(orderi.getProductId());
//    	    		orderReturn.setUserId(orderi.getUserId());
//    	    		orderReturn.setProductUserId(order3.getProductuserId());
//    	    		orderReturn.setOrderNumber(order3.getOrderNumber());
//    	    		orderReturn.setQuantity(orderItem.getQuantity());
//    	    		orderReturn.setStatus("Pending");
//    	    		orderReturn.setOrderId(order3.getId());
//    	    		
//    	    		orderReturnRepository.save(orderReturn);
//    		 }
//    		if(orderi.getQuantity()!=0) {
//    		orderi.setDate_return(LocalDateTime.now());
//    		orderi.setQuantity(orderi.getQuantity()-orderItem.getQuantity());
//    		orderi.setOrderstatus("Approved");
//    		irem.add(orderi);
//    		
//    		order3.setOrderItems(irem);
//    		}
    	
    	
    	}
    	else {
    		 apiResponse.setStatus(false);
    	 		apiResponse.setMessage("Product Not Found");
    	 		apiResponse.setData(object);
    	}
    	
    	}
    	return apiResponse;
    }
    
    public void deletefromcart(Order order) {
    	List<OrderItem> orderItem=order.getOrderItems();
    	orderItem.forEach((item)->{
    		List<Cart> cart=	cartRepository.getCartByUserId(Long.parseLong(""+item.getUserId()),Long.parseLong(""+item.getProductId()));
    		cart.forEach((d)->{
    			cartRepository.delete(d);
    		});
    	});
    	
		}
    
    @Transactional
    public ApiResponse orderconfirm(Long id,Order order) {
    	ApiResponse apiResponse=new ApiResponse();
    	Map<String,Object> object=new HashMap<String,Object>();
 Optional<Order> order1=orderRepository.findById(id);
 if(order1.isPresent()) {
	 Order orderfind=order1.get();
	 orderfind.setOrderType("Order");
	 if(order.getPaymenttype().equals("Delivered")) {
		 orderfind.setPaymenttype("Delivered");
		 List<OrderItem> orderItem=orderfind.getOrderItems();
	    orderItem.forEach((p)->{
	    	
	    			 if(p.getOrderstatus().equals("Order")) {
	    					p.setAppoved_date(LocalDateTime.now());
	    					p.setOrderstatus("final");
	    					  Optional<Product> p15=productRepository.findById(p.getProductId());
	    						 if(p15.isPresent()) {
	    							 
	    							 Product prod=p15.get();
	    							 if(Integer.parseInt(prod.getQuntity())>=p.getQuantity()) {
	    							 int qt=Integer.parseInt(prod.getQuntity())-p.getQuantity();
	    							 prod.setQuntity(""+qt);
	    							 System.out.println("=="+p.getQuantity());
	    							 }else {
	    								 
		    						  p.setQuantity(Integer.parseInt(prod.getQuntity()));
		    						  prod.setQuntity("0");
	    							 }
	    							 
	    							 productRepository.save(prod);
	    						 }
	    					
	    						
	    					 }
	    		
	    	
		
		 });
	    orderfind.setOrderItems(orderItem);
		 orderRepository.save(orderfind);
		 apiResponse.setStatus(true);
		 apiResponse.setMessage("Delivered");
	 }
	 if(order.getPaymenttype().equals("Rejected")) {
		 orderRepository.delete(orderfind);
		 apiResponse.setStatus(true);
		 apiResponse.setMessage("Rejected");
	 }
 }
    	return apiResponse;
    }
    
    
    public void productQuantity(List<OrderItem> orderItem) {
    	orderItem.forEach((p)->{
    		Optional<Product> p1=productRepository.findById(p.getProductId());
    		if(p1.isPresent()) {
    			Product p3=p1.get();
    	    
    		}
    	});
    	
    }
    
@Transactional
    public ApiResponse deleteorderItem(Long id) {
     	ApiResponse apiResponse=new ApiResponse();
    	Map<String,Object> object=new HashMap<String,Object>();
    	Optional<OrderItem> item=orderItemRepository.findById(id);
    	if(item.isPresent()) {
    		OrderItem itemdata=item.get();
    		orderItemRepository.delete(itemdata);
    		apiResponse.setStatus(true);
    		apiResponse.setMessage("Delete Order ");
    		
    	}else {
    		apiResponse.setStatus(false);
    		apiResponse.setMessage("Sorry Order ");
    	}
    	return apiResponse;
    }

@Transactional
    public ApiResponse deleteorder(Long id) {
     	ApiResponse apiResponse=new ApiResponse();
    	Map<String,Object> object=new HashMap<String,Object>();
    	Optional<Order> item=orderRepository.findById(id);
    	if(item.isPresent()) {
    		Order itemdata=item.get();
    		orderRepository.delete(itemdata);
    		apiResponse.setStatus(true);
    		apiResponse.setMessage("Delete Order ");
    		
    	}else {
    		apiResponse.setStatus(false);
    		apiResponse.setMessage("Sorry Order ");
    	}
    	return apiResponse;
    }
}
