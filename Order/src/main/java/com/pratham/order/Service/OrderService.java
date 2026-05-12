package com.pratham.order.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pratham.order.UtiilsConstraints;
import com.pratham.order.Entity.Cart;
import com.pratham.order.Entity.Order;
import com.pratham.order.Entity.OrderItem;
import com.pratham.order.Entity.OrderPayment;
import com.pratham.order.Entity.OrderReturn;
import com.pratham.order.Entity.Product;
import com.pratham.order.Entity.Supiler;
import com.pratham.order.Entity.User;
import com.pratham.order.Repository.CartRepository;
import com.pratham.order.Repository.OrderItemRepository;
import com.pratham.order.Repository.OrderPaymentRepository;
import com.pratham.order.Repository.OrderRepository;
import com.pratham.order.Repository.OrderReturnRepository;
import com.pratham.order.Repository.ProductRepository;
import com.pratham.order.Repository.SupilerRepository;
import com.pratham.order.Repository.UserRepository;
import com.pratham.order.Response.ApiResponse;
import com.pratham.order.bean.AdminApprovedOrReject;

import jakarta.transaction.Transactional;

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
   
    @Autowired
    private SupilerRepository supilerRepository;
    
    @Autowired
    private OrderPaymentRepository orderPaymentRepository;
    @Autowired
    private UtiilsConstraints utiilsConstraints;
    
    @Autowired
    private PriceCalculatorService priceCalculatorService;
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public ApiResponse listofProduct(Long tempId){
    	System.out.println("TempId"+tempId);
    	  ApiResponse apiResponse = new ApiResponse();
          Map<String, Object> data = new HashMap<>();
          List<OrderItem> item=new ArrayList<OrderItem>();
          List<OrderItem> orderItemList=new ArrayList<>();
          List<Order> order=orderRepository.findByListProduct(tempId);
          order.forEach((items)->{
        	  System.out.println(items.getOrderItems().size());
        	  orderItemList.addAll(items.getOrderItems());
          });
         System.out.println("orderItemList"+orderItemList.size());
    	 orderItemList.forEach((p)->{
        		  Optional<Product> p1=productRepository.findById(p.getProductId());
        		  if(p1.isPresent()) {
        			  Product p2=p1.get();
        			  
        			  p.setId(p2.getId());
              		
        			  p2.setQuntity(""+p.getQuantity());
        			  p.setProduct(p1.get());
        			  assignUsers(p,tempId);
             		 
              		p.setOrder1(p.getOrder().getOrderNumber());
              		item.add(p);
        		  }
        		
        	  });
        
        	  
        	  List<OrderReturn> listReturnOrder=orderReturnRepository.findByAdminDashboard(tempId);
        
        	  listReturnOrder.forEach((r)->{
        		  OrderItem items=new OrderItem();
        		  
        		  Optional<Product> p1=productRepository.findById(r.getProductId());
        		  if(p1.isPresent()) {
        			  Product p=p1.get();
        			  p.setQuntity(""+r.getQuantity());
        			  r.setProduct(p1.get());
        		  }
        		  items.setProduct(r.getProduct());
        		  items.setOrder1(r.getOrderNumber());
        		  items.setDate_return(r.getDatereturn());
        		  items.setRequestor(r.getRequestor());
        		  items.setOrderstatus("Returned");
        		  items.setUserId(r.getUserId());
        		  items.setId(r.getProductId());
        		  items.setProductId(r.getProductId());
        		  items.setProductName(r.getProduct().getProductname());
        		  items.setTempproductId(r.getTempAdminUser().toString());
        		  items.setAppoved_date(r.getDatereturn());
        		  items.setQuantity(r.getQuantity());
        		  assignUsers(items,tempId);
         		 
        		  item.add(items);
        		  
        	  });
        	//  data.put("returnproduct", listReturnOrder);
        	 
        	  data.put("list", item);
        	  apiResponse.setData(data);
        	  apiResponse.setStatus(true);
          
          return apiResponse;
    }
    
    private void assignUsersUpdate(OrderItem item, Long tempId,Product p) {
    	Optional<Supiler> supilerValidator=supilerRepository.findValidateSupiller(Long.parseLong(p.getCreatedBy()), item.getUserId(), p.getCat());
    	System.out.println("Vendor Validate= cc"+supilerValidator.isPresent());
    	userRepository.findById(item.getUserId()).ifPresent(item::setRequestor);
        
    	if(supilerValidator.isPresent()) {
    		System.out.println("Admin is"+p.getCreatedBy()+"==Requestor"+item.getUserId()+"ID"+item.getId());
    		   userRepository.findById(Long.parseLong(item.getProduct().getCreatedBy())).ifPresent(item::setAdminUser);
  
    	}else {
    		
    		System.out.println("Admin is"+item.getTempproductId()+"==Requestor"+item.getTempproductId()+"ID"+item.getId());
    		
    		   userRepository.findById(Long.parseLong(item.getTempproductId())).ifPresent(item::setAdminUser);

    	}
    }
    private void assignUsersUpdate1(Order item,Long id) {
    	Optional<User> u=userRepository.findById(id);
    	if(u.isPresent()) {
    		User u1=u.get();
    		if(item.getTempproductId().equals(String.valueOf(id))) {
    			userRepository.findById(item.getUserId()).ifPresent(item::setRequestor);
    			 userRepository.findById(item.getProductuserId()).ifPresent(item::setAdmin);

    		}else if(item.getProductuserId()==id) {
    			userRepository.findById(Long.parseLong(item.getTempproductId())).ifPresent(item::setRequestor);
 			   userRepository.findById(item.getProductuserId()).ifPresent(item::setAdmin);

    		}
    		else {
    			
    		}
    
    	}
    	
    	
    	
    }
    private void assignUsersReturn(OrderReturn item,Long id) {
    	Optional<User> u=userRepository.findById(id);
    	if(u.isPresent()) {
    		User u1=u.get();
    			if(item.getProductUserId()== item.getTempAdminUser()) {
    			userRepository.findById(item.getUserId()).ifPresent(item::setRequestor);
    			 userRepository.findById(item.getProductUserId()).ifPresent(item::setAdmin);

    		}
    			else if(item.getProductUserId()!= item.getTempAdminUser()) {
    			userRepository.findById(item.getUserId()).ifPresent(item::setRequestor);
    			   userRepository.findById(item.getTempAdminUser()).ifPresent(item::setAdmin);

    		} 
    			else {
    				userRepository.findById(item.getUserId()).ifPresent(item::setRequestor);
     			   userRepository.findById(item.getTempAdminUser()).ifPresent(item::setAdmin);

    			}
    
    	}
    	
    	
    	
    }
    private void assignUsersReturn1(OrderReturn item,Long id,Long loginUserId) {
    	  Optional<User> u=userRepository.findById(loginUserId);
    	  if(u.isPresent()) {
    		  User u2=u.get();
    		  if(id.equals(item.getTempAdminUser())) {
    			  System.out.println("Under Temp Admin");
    				userRepository.findById(u2.getId()).ifPresent(item::setRequestor);
       			 userRepository.findById(id).ifPresent(item::setAdmin);
       			
       		  }else {
    			  System.out.println("  Admin");
      			
    				userRepository.findById(item.getTempAdminUser()).ifPresent(item::setRequestor);
       			 userRepository.findById(id).ifPresent(item::setAdmin);
       			 item.setUserId(u2.getId());
         		
    		  }
    		  
    	  }
     }

    private void assignUsers(OrderItem item, Long tempId) {
        System.out.printf("Product User Id: %s, TempId: %s, UserId: %s%n",
         item.getProduct().getCreatedBy(), item.getTempproductId(), item.getUserId());

        String tempIdStr = String.valueOf(tempId);

        if (item.getTempproductId().equals(tempIdStr)) {
            // Case 1: tempId == tempproductId
            userRepository.findById(item.getUserId()).ifPresent(item::setRequestor);
            userRepository.findById(Long.parseLong(item.getProduct().getCreatedBy())).ifPresent(item::setAdminUser);

        } else if (String.valueOf(item.getProduct().getCreatedBy()).equals(tempIdStr)) {
            // Case 2: tempId == userId
            System.out.println("Id Is User " + tempId);
            userRepository.findById(Long.parseLong(item.getTempproductId())).ifPresent(item::setRequestor);
            userRepository.findById(Long.parseLong(item.getTempproductId())).ifPresent(item::setAdminUser);

        } else {
//            // Case 3: tempId == admin
//            System.out.println("Id Is Admin " + tempId);
//            userRepository.findById(tempId).ifPresent(item::setRequestor);
//            userRepository.findById(Long.parseLong(item.getProduct().getCreatedBy())).ifPresent(item::setAdminUser);
        }
    }
    private void assignOrder(Order item, Long tempId) {
       
        String tempIdStr = String.valueOf(tempId);
        userRepository.findById(tempId).ifPresent(item::setRequestor);
        System.out.println(item.getTempproductId().equals(tempIdStr)+"=="+item.getTempproductId()+"=="+tempIdStr);
        if (item.getTempproductId().equals(tempIdStr)) {
            // Case 1: tempId == tempproductId
             userRepository.findById(item.getProductuserId()).ifPresent(item::setAdmin);

        }  else {
           
            userRepository.findById(Long.parseLong(item.getTempproductId())).ifPresent(item::setAdmin);
        }
    }
    private void assignOrdernew(Order item, Long id,Long loginUserId) {
    	System.out.println("Id="+id+"=="+item.getTempproductId()+"==="+item.getProductuserId());
    	  if(item.getTempproductId().equals(id.toString())) {
    		 userRepository.findById(item.getUserId()).ifPresent(item::setRequestor);
            userRepository.findById(item.getProductuserId()).ifPresent(item::setAdmin);
            
        }else {
    	   userRepository.findById(Long.parseLong(item.getTempproductId())).ifPresent(item::setRequestor);
            userRepository.findById(item.getProductuserId()).ifPresent(item::setAdmin);
            item.setUserId(Long.parseLong(item.getTempproductId()));
        }
    	
    	  
    	  
    	
        
    }

    @Transactional
    public Order createOrder(Order order) {
    	deletefromcart(order);
    	 return orderRepository.save(order);
    }
   
    @Transactional
    public ApiResponse finalorder(Long orderId, Long orderItemId, OrderItem orderItem) {
        ApiResponse apiResponse = new ApiResponse();
        Map<String, Object> data = new HashMap<>();

        Optional<Order> orderValidate = orderRepository.findById(orderId);
        if (orderValidate.isPresent()) {
            Order existing = orderValidate.get();
            List<OrderItem> items = existing.getOrderItems();
            List<OrderItem> itemsTotal = new ArrayList<>();

            // Get all Approved items, not just one
            List<OrderItem> approvedItems = items.stream()
                .filter(p -> "Approved".equalsIgnoreCase(p.getOrderstatus()))
                .collect(Collectors.toList());

            for (OrderItem itemsOrder : approvedItems) {
                if (itemsOrder.getQuantity() == orderItem.getQuantity()) {
                    itemsOrder.setQuantity(orderItem.getQuantity());
                    itemsOrder.setOrderstatus("final");
                    itemsTotal.add(itemsOrder);
                    priceCalculatorService.Calculator(orderId, itemsOrder, itemsOrder.getUserId());
                    
                } else {
                    // Partially fulfill this item
                    itemsOrder.setQuantity(orderItem.getCquantity());
                    itemsOrder.setOrderstatus("final");
                    itemsTotal.add(itemsOrder);
                    priceCalculatorService.Calculator(orderId, itemsOrder, itemsOrder.getUserId());
                    // Add new Approved item for the rest
                    OrderItem itemsOrder1 = new OrderItem();
                    itemsOrder1.setQuantity(orderItem.getQuantity());
                    itemsOrder1.setOrderstatus("Approved");
                    itemsOrder1.setAppoved_date(itemsOrder.getAppoved_date());
                    itemsOrder1.setProductId(itemsOrder.getProductId());
                    itemsOrder1.setProductName(orderItem.getProductName());
                    itemsOrder1.setTempproductId(orderItem.getTempproductId());
                    itemsOrder1.setUserId(orderItem.getUserId());
                    
                    itemsTotal.add(itemsOrder1);
                }
            }

            // Optional: handle "final" items if needed (currently unused)
            Optional<OrderItem> finalList = items.stream()
                .filter(p -> "final".equalsIgnoreCase(p.getOrderstatus()))
                .findFirst();
            if (finalList.isPresent()) {
                // Implement logic here if needed
            }

            // 🧹 Safely replace existing orderItems if orphanRemoval = true
            existing.getOrderItems().clear();
            existing.getOrderItems().addAll(itemsTotal);

            // Save the updated order (assuming CascadeType.ALL is used)
            orderRepository.save(existing);

            apiResponse.setStatus(true);
            apiResponse.setMessage("Order updated successfully");
            data.put("list", existing);
            apiResponse.setData(data);
        } else {
            apiResponse.setStatus(false);
            apiResponse.setMessage("Invalid Order");
            apiResponse.setData(data);
        }

        return apiResponse;
    }

    @Transactional
    public ApiResponse ApprovedOrReject(Long id,String status) {
    	 ApiResponse apiResponse = new ApiResponse();
         Map<String, Object> data = new HashMap<>();
         Optional<Order> orderValidate=orderRepository.findById(id);
         if(orderValidate.isPresent()) {
        	Order existingOrder= orderValidate.get();
        	List<OrderItem> item=existingOrder.getOrderItems();
        	if(item.size()>0) {
        		if(status.equals("Approved")) {
        		item.forEach((e)->{
        			e.setOrderstatus("Approved");
        			Optional<Product> p=productRepository.findById(e.getProductId());
        			if(p.isPresent()) {
        				Product p1=p.get();
        		if(Integer.parseInt(p1.getQuntity())>0) {
        		 e.setAppoved_date(LocalDateTime.now());
        		 e.setAppoved_date(LocalDateTime.now());
        		
        		  int newQ=Integer.parseInt(p1.getQuntity())-e.getQuantity();
                  p1.setQuntity(""+newQ);
                 
        		
        		  e.setOrderstatus(status);
        		 productRepository.save(p1);
        		orderItemRepository.save(e);
        			}
        		
            		}
        		});
        		existingOrder.setOrderItems(item);
        		existingOrder.setStatus(null);
        		existingOrder.setApprovedDate(LocalDateTime.now());
        		existingOrder.setOrderType(status);
        		orderRepository.save(existingOrder);
        		}else {
        			
        			item.forEach((d)->{
        				orderItemRepository.delete(d);
        			});
        			orderRepository.delete(existingOrder);
        		}
        		
        		apiResponse.setStatus(true);
            	
        	}else {
        		apiResponse.setStatus(false);
        		apiResponse.setMessage("Order Item Not Found");
        	}
         }else {
        	 apiResponse.setStatus(false);
        	 apiResponse.setMessage("Invalidate Order");
        	 apiResponse.setData(data);
         }
      return apiResponse;
    }
    @Transactional
    public ApiResponse createUpdateOrder(Long id, Order order) {
        ApiResponse apiResponse = new ApiResponse();
        Map<String, Object> data = new HashMap<>();
       System.out.println("Order Id"+id);
        Optional<Order> optionalOrder = orderRepository.findById(id);

        if (!optionalOrder.isPresent()) {
            apiResponse.setMessage("Order not found");
            apiResponse.setStatus(false);
            return apiResponse;
        }

        Order existingOrder = optionalOrder.get();
        existingOrder.setStatus(order.getOrderType());
        existingOrder.setApprovedDate(LocalDateTime.now());
        existingOrder.setApproverComment(order.getApproverComment());
        existingOrder.setOrderType(order.getOrderType());

        if ("Approved".equalsIgnoreCase(existingOrder.getStatus())) {
            List<OrderItem> validOrderItems = new ArrayList<>();

            for (OrderItem item : existingOrder.getOrderItems()) {
                Optional<Product> productOpt = productRepository.findById(item.getProductId());
                if (!productOpt.isPresent()) continue;

                Product product = productOpt.get();
                int productQty = Integer.parseInt(product.getQuntity());
                int itemQty = item.getQuantity();

                item.setOrderstatus(order.getOrderType());

                if (productQty == 0) {
                    // Not enough stock, item is removed
                    continue;
                } else if (productQty < itemQty) {
                    // Partial quantity available, update to available and save
                    item.setQuantity(productQty);
                    product.setQuntity("0");
                    orderItemRepository.save(item);
                } else {
                    // Sufficient stock, subtract and update
                    product.setQuntity(String.valueOf(productQty - itemQty));
                    orderItemRepository.save(item);
                }

                // Save product update
                productRepository.save(product);

                // Keep valid item
                validOrderItems.add(item);
            }

            if (!validOrderItems.isEmpty()) {
                existingOrder.setOrderItems(validOrderItems);
                orderRepository.save(existingOrder);

                data.put("order", existingOrder);
                apiResponse.setData(data);
                apiResponse.setMessage("Order Approved");
                apiResponse.setStatus(true);
            } else {
                // All items were invalid, delete order
                //orderRepository.delete(existingOrder);
                apiResponse.setMessage("Order deleted: No valid items");
                apiResponse.setStatus(true);
            }

        } else if ("Rejected".equalsIgnoreCase(existingOrder.getStatus())) {
            orderRepository.delete(existingOrder);
            apiResponse.setMessage("Order Rejected and deleted");
            apiResponse.setStatus(true);
        } else {
            apiResponse.setMessage("Invalid status");
            apiResponse.setStatus(false);
        }

        return apiResponse;
    }

    @Transactional
//public ApiResponse createUpdateOrder(Long id,Order order) {
//	ApiResponse apiResponse=new ApiResponse();
//	Map<String,Object> data=new HashMap<String,Object>();
//
//	List<OrderItem> newItemList=new ArrayList<>();
//	
//		Optional<Order> order1=orderRepository.findById(id);
//		if(order1.isPresent()) {
//			Order ordernew=order1.get();
//			ordernew.setStatus(order.getOrderType());
//			ordernew.setApprovedDate(LocalDateTime.now());
//			ordernew.setApproverComment(order.getApproverComment());
//			ordernew.setOrderType(order.getOrderType());
//			if(ordernew.getStatus().equals("Approved")) {
//				List<OrderItem> orderItemremove=new ArrayList<>();
//				List<OrderItem> productlist=ordernew.getOrderItems();
//				productlist.forEach((p)->{
//					p.setOrderstatus(order.getOrderType());
//					
//					Optional<Product> p1=productRepository.findById(p.getProductId());
//					if(p1.isPresent()) {
//						Product p2=p1.get();
//						int pq=Integer.parseInt(p2.getQuntity());
//						if(pq<p.getQuantity()) {
//							if(p2.getQuntity().equals("0") ) {
//								orderItemremove.add(p);
//							}else {
//								p.setQuantity(Integer.parseInt(p2.getQuntity()));
//								orderItemRepository.save(p);
//								p2.setQuntity("0");
//							//	productRepository.save(p2);
//							System.out.print("ok having Not 0 value"+p.getQuantity());
//								
//								
//							}
//						
//						}else {
//							if(ordernew.getStatus().equals("Rejected")) {
//								
//							}else {
//								int qupdate=Integer.parseInt(p2.getQuntity())-p.getQuantity();
//								p2.setQuntity(""+qupdate);
//								//productRepository.save(p2);
//							}
//						
//						}
//					}
//							
//				});
//				productlist.removeAll(orderItemremove);
//				ordernew.setOrderItems(productlist);
//			  orderRepository.save(ordernew);
//				if(ordernew.getOrderItems().size()>0) {
//					data.put("order", ordernew);
//					apiResponse.setData(data);
//					apiResponse.setMessage("Approved");
//					apiResponse.setStatus(true);
//				}
//				else {
//				//	orderRepository.delete(ordernew);
//					
//					apiResponse.setData(data);
//					apiResponse.setMessage("orderdelete");
//					apiResponse.setStatus(true);
//				}
//			}
//		if(ordernew.getStatus().equals("Rejected")) {
//			orderRepository.delete(ordernew);
//			apiResponse.setMessage("Rejected");
//			apiResponse.setStatus(true);
//		}
//	
//			
//			
//		}else {
//			apiResponse.setMessage("wrong");
//			apiResponse.setStatus(false);
//		}
//
//	return apiResponse;
//}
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
    		System.out.println(order.getUserId());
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
    		
    		List<OrderPayment> payment=orderPaymentRepository.getPaymentListByUserIdAndOrderId(order.getUserId(), order.getId());
    		if(payment.size()>0) {
    			OrderPayment p1=payment.get(payment.size()-1);
    			order.setTotalprice(p1.getRemainfineWeight());
    			order.setRemaningamount(p1.getRemaningamount());
    		}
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
    	        	orderItems.forEach((p)->{
    	        		Optional<Product> product=productRepository.findById(p.getProductId());
    	        		if(product.isPresent()) {
    	        			p.setProduct(product.get());
    	        		}
    	        			
    	        	});
    	        
    	        	assignUsersUpdate1(order,id);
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
    public ApiResponse getOrderByRequestoradmin(Long id,String type) {
    	ApiResponse apiResponse = new ApiResponse();
        Map<String, Object> object = new HashMap<>();
        List<Order> filteredOrders = new ArrayList<>();
        System.out.println("Order type check: " + type);

            // 🔹 Normal Orders
             System.out.println("Not Returned Orders");
             List<Order> orders = orderRepository.findByRequestor(id, type);
             
            if (!orders.isEmpty()) {
                for (Order order : orders) {
                    List<OrderItem> orderItems = order.getOrderItems();
                    // filter by type
                    orderItems = orderItems.stream()
                            .filter((p) -> p.getOrderstatus().equals(type))
                            .toList();

                    if (orderItems != null && !orderItems.isEmpty()) {
                        orderItems.forEach((p) -> {
                                Optional<User> requestor = userRepository.findById(Long.parseLong(p.getTempproductId()));
                                requestor.ifPresent(order::setRequestor);
                                Optional<User> admin = userRepository.findById(order.getProductuserId());
                                admin.ifPresent(order::setAdmin);
                           

                            Optional<Product> product = productRepository.findById(p.getProductId());
                            product.ifPresent(p::setProduct);
                        });
                        
                        order.setOrderItems(orderItems);
                        filteredOrders.add(order);
                    }
                }
            }

            System.out.println("Returned Orders");

            List<OrderReturn> returnOrderList = orderReturnRepository.findByUserId(id);
            returnOrderList.forEach((v) -> {
                Order orderre = new Order();
                OrderItem item = new OrderItem();
                List<OrderItem> items = new ArrayList<>();
                orderre.setId(v.getId());
                orderre.setOrderNumber(v.getOrderNumber());
                orderre.setUserId(v.getUserId());
                orderre.setRequestor(v.getRequestor());

                    Optional<User> requestor = userRepository.findById(v.getTempAdminUser());
                    requestor.ifPresent(orderre::setRequestor);
                    Optional<User> admin = userRepository.findById(v.getProductUserId());
                    admin.ifPresent(orderre::setAdmin);
               

                Optional<Product> product = productRepository.findById(v.getProductId());
                product.ifPresent(v::setProduct);

                item.setAdminUser(orderre.getAdmin());
                item.setRequestor(orderre.getRequestor());
                item.setProduct(v.getProduct());
                item.setId(v.getId());
                item.setProductName(v.getProduct().getProductname());
                item.setOrder1(v.getOrderNumber());
                item.setDate_return(v.getDatereturn());
                item.setOrderstatus("Returned");
                item.setUserId(v.getUserId());
                item.setProductId(v.getProductId());
                item.setQuantity(v.getQuantity());

                items.add(item);
                orderre.setOrderType("Returned");
                orderre.setOrderItems(items);
                filteredOrders.add(orderre);
            });
      
            List<Order> filterData=filteredOrders.stream().filter((p)->p.getOrderType().equals(type)).toList();
        if (!filteredOrders.isEmpty()) {
            object.put("order", filterData);
            apiResponse.setStatus(true);
            apiResponse.setMessage("Found");
            apiResponse.setData(object);
        } else {
            apiResponse.setStatus(false);
            apiResponse.setMessage("No Product Found");
        }

        return apiResponse;
    }
    
    public ApiResponse getOrderByRequestorByUserINAdminView(Long id, String type, Long loginUser) {
        ApiResponse apiResponse = new ApiResponse();
        Map<String, Object> object = new HashMap<>();
        List<Order> filteredOrders = new ArrayList<>();
        
        if (!type.equalsIgnoreCase("Returned")) {
        	 List<Order> orders =new ArrayList<>();
        	if(type.equals("final")) {
        		List<Order>     orders1 = orderRepository.findByListProduct1new(id, "Order",loginUser);
        		orders=orders1.stream().filter((s)->s.getPaymenttype().equals("Delivered")).toList();
        	}else {
             orders = orderRepository.findByListProduct1new(id, type,loginUser);
        	}
            if (!orders.isEmpty()) {
                for (Order order : orders) {
                	  List<OrderItem> orderItems = order.getOrderItems();
                   
                    if (orderItems != null && !orderItems.isEmpty()) {
                        orderItems.forEach((p) -> {
                            Optional<Product> product = productRepository.findById(p.getProductId());
                            product.ifPresent(p::setProduct);
                            
                        });
                        order.setUserId(order.getUserId());
                        order.setOrderItems(orderItems);
                        assignOrdernew(order, id, loginUser);
                      }
                   
                    
                }
                String status="";
            	
              
              
                orders.stream().filter((p)->p.getTempadminStatus().equals(status)).toList();
                
                object.put("order", orders);
                apiResponse.setStatus(true);
                apiResponse.setMessage("orders");
                apiResponse.setData(object);
            } else {
                apiResponse.setStatus(false);
                apiResponse.setMessage("No Product Found");
            }
        } else {
        	 List<OrderReturn> returnOrderList = orderReturnRepository.findByUserIdAdmin(id,loginUser);
        for (OrderReturn v : returnOrderList) {
        	     Order orderre = new Order();
                OrderItem item = new OrderItem();
                List<OrderItem> items = new ArrayList<>();
                
            orderre.setUserId(v.getUserId());
                orderre.setId(v.getId());
                orderre.setOrderNumber(v.getOrderNumber());
              
                Optional<Product> product = productRepository.findById(v.getProductId());
                if (product.isPresent()) {
                    v.setProduct(product.get());
                    item.setProduct(v.getProduct());
                    orderre.setTempproductId(String.valueOf(v.getTempAdminUser()));
                    item.setProductName(v.getProduct().getProductname());
                    
                    orderre.setProductuserId(Long.parseLong(v.getProduct().getCreatedBy()));
                }
                
                item.setId(v.getId());
                item.setOrder1(v.getOrderNumber());
                item.setDate_return(v.getDatereturn());
                item.setOrderstatus("Returned");
                if(String.valueOf(v.getProductUserId()).equals(String.valueOf(v.getTempAdminUser()))) {
                	System.out.println("Temadmin");
                	item.setUserId(v.getTempAdminUser());
                }else {
                		item.setUserId(v.getTempAdminUser());
                
                	System.out.println("Admin");
                	
                     
                }
                assignUsersReturn(v, id);
                orderre.setUserId(v.getRequestor().getId());
                item.setProductId(v.getProductId());
                item.setQuantity(v.getQuantity());
                item.setTempproductId(String.valueOf(v.getTempAdminUser()));
                item.setTempApproval(v.getTempApproval());
                items.add(item);
                
                
                filteredOrders.add(orderre);
                orderre.setOrderType("Returned");
                orderre.setRequestor(v.getRequestor());
                orderre.setAdmin(v.getAdmin());
                orderre.setOrderItems(items);
                orderre.setStatus(v.getStatus());
                orderre.setPaymenttype(v.getTempApproval());
            }
            if (!filteredOrders.isEmpty()) {
                object.put("order", filteredOrders);
                apiResponse.setStatus(true);
                apiResponse.setMessage("Returns");
                apiResponse.setData(object);
            } else {
                apiResponse.setStatus(false);
                apiResponse.setMessage("No Product Found");
            }
        }
        
        return apiResponse;
    }
    
    public ApiResponse getOrderByRequestordetails(Long id, String type) {
        ApiResponse apiResponse = new ApiResponse();
        Map<String, Object> object = new HashMap<>();

        List<OrderItem> orders =orderItemRepository.findByUserIdUserPanelSetting(id);
        orders.forEach((p)->{
        	Optional<Product> pro=productRepository.findById(p.getId());
        	if(pro.isPresent()) {
        		Product pro1=pro.get();
        		p.setProduct(pro1);
        	    Optional<User> requestor = userRepository.findById(p.getUserId());
                requestor.ifPresent(p::setRequestor);
                Optional<User> admin = userRepository.findById(Long.parseLong(p.getTempproductId()));
                admin.ifPresent(p::setAdminUser);
        	}
        });
        if (orders != null && !orders.isEmpty()) {
          object.put("data", orders);
            apiResponse.setData(object);
            apiResponse.setStatus(true);
            apiResponse.setMessage("Total Orders: " + orders.size());

        } else {
            apiResponse.setStatus(false);
            apiResponse.setMessage("No Product Found");
        }

        return apiResponse;
    }

    public ApiResponse getOrderByRequestor(Long id, String type) {
        ApiResponse apiResponse = new ApiResponse();
        Map<String, Object> object = new HashMap<>();
        List<Order> filteredOrders = new ArrayList<>();
        filteredOrders.isEmpty();
        System.out.println("ordersordersorders"+type);
    	
         if(!"Returned".equalsIgnoreCase(type))
        {
        	 List<Order> orderData=orderRepository.findByListProduct1(id);
        	 for(Order ord:orderData) {
        		 List<OrderItem> items=ord.getOrderItems();
        		List<OrderItem> filterList= items.stream().filter((p)->p.getOrderstatus().equals(type)).toList();
        		if(filterList.size()>0) {
        			filterList.forEach((p1)->{
        				Optional<Product> pro=productRepository.findById(p1.getProductId());
        				p1.setProduct(pro.get());
        			
        			});
        			userRepository.findById(ord.getUserId()).ifPresent(ord::setRequestor);
          			 userRepository.findById(Long.parseLong(ord.getTempproductId())).ifPresent(ord::setAdmin);

        			ord.setOrderItems(filterList);
        			filteredOrders.add(ord);
        		}
        	 }
        	
        	   if (!filteredOrders.isEmpty()) {
                   object.put("order", filteredOrders);
                   apiResponse.setStatus(true);
                   apiResponse.setMessage("orders");
                   apiResponse.setData(object);
               } else {
                   apiResponse.setStatus(false);
                   apiResponse.setMessage("No Product Found");
               }
        }
      
        
        else {
            // 🔹 Returned Orders
            System.out.println("Returned Orders");

            List<OrderReturn> returnOrderList = orderReturnRepository.findByUserId(id);
            returnOrderList.forEach((v) -> {
            	Order orderre = new Order();
                OrderItem item = new OrderItem();
                List<OrderItem> items = new ArrayList<>();
                orderre.setId(v.getId());
                orderre.setOrderNumber(v.getOrderNumber());
                orderre.setUserId(v.getUserId());
                orderre.setRequestor(v.getRequestor());
                
                

                Optional<Product> product = productRepository.findById(v.getProductId());
                product.ifPresent(v::setProduct);
                 item.setProduct(v.getProduct());
                item.setId(v.getId());
                item.setProductName(v.getProduct().getProductname());
                item.setOrder1(v.getOrderNumber());
                item.setDate_return(v.getDatereturn());
                item.setOrderstatus("Returned");
                item.setUserId(v.getUserId());
                item.setProductId(v.getProductId());
                item.setQuantity(v.getQuantity());
                item.setTempproductId(String.valueOf(v.getTempAdminUser()));
               
                //assignUsers(item,id);
                item.setOrderstatus("Returned");
                item.setTempApproval(v.getTempApproval());
                items.add(item);
                orderre.setProductuserId(Long.parseLong(v.getProduct().getCreatedBy()));
               orderre.setTempproductId(String.valueOf(v.getTempAdminUser()));
                filteredOrders.add(orderre);
                assignOrder(orderre,id);
                orderre.setOrderType("Returned");
                orderre.setProductuserId(Long.parseLong(v.getProduct().getCreatedBy()));
                orderre.setOrderItems(items);
                orderre.setStatus(v.getStatus());
                orderre.setPaymenttype(v.getTempApproval());
            });
            if (!filteredOrders.isEmpty()) {
                object.put("order", filteredOrders);
                apiResponse.setStatus(true);
                apiResponse.setMessage("Returns");
                apiResponse.setData(object);
            } else {
                apiResponse.setStatus(false);
                apiResponse.setMessage("No Product Found");
            }
       
       
        }

         return apiResponse;
    }
public List<Order> getOrderListFilter(List<Order> orders,Long userId){
	 
	if (!orders.isEmpty()) {
         for (Order order : orders) {
         	
             List<OrderItem> orderItems = order.getOrderItems();
            
             if (orderItems != null && !orderItems.isEmpty()) {
                 orderItems.forEach((p) -> {
                    Optional<Product> product = productRepository.findById(p.getProductId());
                     product.ifPresent(p::setProduct);
                     assignUsers(p,userId);
                 });
                 order.setOrderItems(orderItems);
                 assignOrder(order,userId);
                
             }
             return orders;
         }
         return orders;
     }
	return orders;
}
     
    public ApiResponse getReturnListByUser(Long id,String type) {
    	ApiResponse apiResponse=new ApiResponse();
    	Map<String,Object> object=new HashMap<String,Object>();
    	List<OrderReturn> orderReturnList=new ArrayList<>();
    	if(type.equals("user")) {
    		orderReturnList=orderReturnRepository.findByUserId(id);
    		System.out.println("orderReturnList"+orderReturnList.size());
    	}
    	if(type.equals("admin")) {
     		orderReturnList=orderReturnRepository.findByAdminDashboard(id);
    	   
    	}
    	if(orderReturnList.size()>0) {
    		orderReturnList.forEach((order)->{
    			order.setId(order.getId());
    			Optional<Product> pro=productRepository.findById(order.getProductId());
    			if(pro.isPresent()) {
    				Product pro1=pro.get();
    				order.setProduct(pro1);
    				order.setProductUserId(Long.parseLong(pro1.getCreatedBy()));
    			}
    			assignUsersReturn(order,id);
    			});
    		object.put("preturn", orderReturnList);
    		apiResponse.setData(object);
    		apiResponse.setStatus(true);
    	}else {
    		apiResponse.setStatus(false);
    	}
    	return apiResponse;
    }
    public ApiResponse ordernumber(Long userId) {
    	ApiResponse apiResponse=new ApiResponse();
    	Map<String,Object> object=new HashMap<String,Object>();
    	List<OrderReturn> orderReturnList=new ArrayList<>();
    		orderReturnList=orderReturnRepository.OrderNumber(userId);
    	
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
    public ApiResponse getReturnUpdate(Long id, String status, Long userId) {
        ApiResponse apiResponse = new ApiResponse();
        Optional<OrderReturn> returnorder = orderReturnRepository.findById(id);
        
        if (returnorder.isPresent()) {
            OrderReturn order = returnorder.get();
            Optional<Product> p = productRepository.findById(order.getProductId());
              if (p.isPresent()) {
                        Product p1 = p.get();
                        try {
                            if ("Approved".equals(status)) {
                        	if(p1.getCreatedBy().equals(String.valueOf(userId))) {
                        		  int p1q = Integer.parseInt(p1.getQuntity()) + order.getQuantity();
                                  p1.setQuntity(String.valueOf(p1q));
                                  productRepository.save(p1);
                                  orderReturnRepository.delete(order);
                                  apiResponse.setMessage("Product return has been approved by owner and inventory updated");
                                  apiResponse.setStatus(true);
                         }else {
                                order.setTempApproval("Pending"); // Changed from "Pending" to "Approved"
                                order.setStatus("Approved");
                                order.setTempApprovalDate(LocalDateTime.now());
                                orderReturnRepository.save(order);
                                apiResponse.setMessage("Product return has been approved by admin");
                                apiResponse.setStatus(true);
                        	}
                            }
                            if ("Rejected".equals(status)) {
                            	if(p1.getCreatedBy().equals(String.valueOf(userId))) {
                            		order.setStatus("Pending");
                            		order.setTempApproval("Approved");
                            		orderReturnRepository.save(order);
                          		   // orderReturnRepository.delete(order);
                                    apiResponse.setMessage("Product return has been Rejected by owner and inventory updated");
                                    apiResponse.setStatus(true);
                       
                          	}else {
                          		Optional<Order> orderdata=orderRepository.findById(order.getOrderId());
                          		if(orderdata.isPresent()) {
                          			Order o=orderdata.get();
                          			List<OrderItem> item=o.getOrderItems();
                          			
                          		}
                                  order.setTempApproval("Approved"); // Changed from "Pending" to "Approved"
                                  order.setStatus("Rejected");
                                  order.setTempApprovalDate(LocalDateTime.now());
                                  
                                  orderReturnRepository.save(order);
                                  apiResponse.setMessage("Product return has been approved by admin");
                                  apiResponse.setStatus(true);
                          	}
                            }
                            } catch (NumberFormatException e) {
                            apiResponse.setStatus(false);
                            apiResponse.setMessage("Invalid quantity format");
                        }
                    } else {
                        apiResponse.setStatus(false);
                        apiResponse.setMessage("Product not found");
                    }
                }else {
                    apiResponse.setStatus(false);
                    apiResponse.setMessage("Order Item not found");
              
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
    	if(orderdataOptional.isPresent()) {
    		Order orderi=orderdataOptional.get();
    		 OrderItem or=	orderItem.get();
    		orderi.getOrderItems().remove(or); // REMOVE FROM PARENT
    		orderi.setPaymenttype("Delivered");
    		orderi.setOrderType("Order");
    		orderItemRepository.delete(or);
    	   apiResponse.setStatus(true);
    	   Optional<Order> orderdataOptional1=orderRepository.findById(Long.parseLong(orderNumber));
          	if(orderdataOptional1.isPresent()) {
          		List<OrderItem> items1=orderdataOptional1.get().getOrderItems();
          		if(items1.size()==0) {
          			orderRepository.delete(orderdataOptional1.get());
          		}
          	}
    		apiResponse.setMessage("deleted");
    		
    	}else {
    		apiResponse.setStatus(false);
    		apiResponse.setMessage("deleted");
    	}
    	return apiResponse;
    } 
    @Transactional
    public ApiResponse deletefromapprovalList1(long id, String orderNumber) {
        ApiResponse apiResponse = new ApiResponse();
        Map<String, Object> responseData = new HashMap<>();

        System.out.println("id=" + id + " orderNumber=" + orderNumber);

        Optional<OrderItem> orderItemOpt = orderItemRepository.findById(id);
        Optional<Order> orderOpt = orderRepository.findById(Long.parseLong(orderNumber));

        if (orderItemOpt.isEmpty() || orderOpt.isEmpty()) {
            apiResponse.setStatus(false);
            apiResponse.setMessage("Order or OrderItem not found");
            apiResponse.setData(responseData);
            return apiResponse;
        }

        OrderItem orderItem = orderItemOpt.get();
        Order order = orderOpt.get();

        OrderReturn orderReturn = new OrderReturn();
        orderReturn.setDatereturn(LocalDateTime.now());
        orderReturn.setOrderNumber(orderItem.getOrderNumber());
        orderReturn.setProductUserId(order.getProductuserId());
        orderReturn.setUserId(order.getUserId());
        orderReturn.setProductId(orderItem.getProductId());
        orderReturn.setQuantity(orderItem.getQuantity());
        orderReturn.setStatus("Pending");
        orderReturn.setTempApproval("Approved");
        orderReturn.setAdminId(order.getProductuserId());
        orderReturn.setOrderId(order.getId());
        orderReturn.setOrder1(orderItem.getOrderNumber());
        Long tempAdminUserId = Long.parseLong(orderItem.getTempproductId());
        orderReturn.setTempAdminUser(tempAdminUserId);

        // Admin approval logic
        if (tempAdminUserId.toString().equals(orderItem.getTempproductId())) {
            orderReturn.setAdminApproval("Pending");
        } else {
            orderReturn.setAdminApproval("Approved");
        }
        orderReturn.setAdminApprovalDate(LocalDateTime.now());

        orderReturnRepository.save(orderReturn);
       
        Optional<Order> orderexisting = orderRepository.findById(Long.parseLong(orderNumber));
        if (orderexisting.isPresent()) {
            Order existing = orderexisting.get();

            // Remove the matching OrderItem in-place
            existing.getOrderItems().removeIf(p -> p.getId().equals(id));

            // If no items left, delete the whole order
            if (existing.getOrderItems().isEmpty()) {
                orderRepository.delete(existing);
            } else {
                orderRepository.save(existing); // persist updates
            }
        
        	//orderRepository.save(existing);
        
            responseData.put("item", existing);
        }
    
        
        // Save updated order and check if it has remaining items
        //orderRepository.save(order);
        if (order.getOrderItems().isEmpty()) {
            orderRepository.delete(order);
            responseData.put("data", order);
        }

        apiResponse.setStatus(true);
        apiResponse.setMessage("Order item deleted and return recorded");
        apiResponse.setData(responseData);
        return apiResponse;
    }
    @Transactional
    public ApiResponse FinalUpdate(Long orderId, Long orderItemId, OrderItem orderItemInput) {
        ApiResponse apiResponse = new ApiResponse();
        Map<String, Object> responseData = new HashMap<>();

        Optional<Order> orderOpt = orderRepository.findById(orderId);
        if (orderOpt.isEmpty()) {
            apiResponse.setMessage("Wrong OrderId");
            apiResponse.setStatus(false);
            return apiResponse;
        }

        Order order = orderOpt.get();
        Optional<OrderItem> itemOpt = orderItemRepository.findById(orderItemInput.getId());
        if (itemOpt.isEmpty()) {
            apiResponse.setMessage("Wrong OrderItem Id");
            apiResponse.setStatus(false);
            return apiResponse;
        }

        OrderItem existingItem = itemOpt.get();
        if(existingItem.getOrderstatus().equals("final")) {
        	 apiResponse.setMessage("Order ALready Approved");
             apiResponse.setStatus(false);
             return apiResponse;
        }
        if (existingItem.getQuantity() == 0) {
            apiResponse.setMessage("Item quantity is zero");
            apiResponse.setStatus(false);
            return apiResponse;
        }

        // Update existing item
        existingItem.setOrderstatus("final");
        existingItem.setQuantity(orderItemInput.getQuantity());
        existingItem.setFinal_date(LocalDateTime.now());
        existingItem.setOrderNumber(order.getOrderNumber());
        orderItemRepository.save(existingItem);

        // Recalculate price
        priceCalculatorService.Calculator(orderId, existingItem, existingItem.getUserId());
         
        //Insert intp te OrderPayment Tab
       // priceCalculatorService.finalEntryForOrderPaymentDetails(order, existingItem);
        
        // Create approved item
        OrderItem approvedItem = new OrderItem();
        if (orderItemInput.getCquantity() > 0) {
        approvedItem.setAppoved_date(existingItem.getAppoved_date());
        approvedItem.setOrder(order);
        approvedItem.setOrderNumber(order.getOrderNumber());
        
        approvedItem.setOrderstatus("Approved");
        approvedItem.setOrderNumber(existingItem.getOrderNumber());
        approvedItem.setQuantity(orderItemInput.getCquantity());
        approvedItem.setProductId(existingItem.getProductId());
        approvedItem.setProductName(existingItem.getProductName());
        approvedItem.setTempproductId(existingItem.getTempproductId());
        approvedItem.setUserId(existingItem.getUserId());

        orderItemRepository.save(approvedItem);
        order.getOrderItems().add(approvedItem);
        }

        // Update order status if needed
        if (orderItemInput.getCquantity() == 0) {
            order.setOrderType("Order");
            order.setPaymenttype("Delivered");
         
        }

        List<OrderItem> approvedItems = order.getOrderItems().stream()
            .filter(p -> "Approved".equals(p.getOrderstatus()))
            .collect(Collectors.toList());

        if (approvedItems.isEmpty()) {
            order.setOrderType("Order");
            order.setPaymenttype("Delivered");
        }

        orderRepository.save(order);

        apiResponse.setMessage("Order Found");
        responseData.put("item", order);
        apiResponse.setData(responseData);
        apiResponse.setStatus(true);

        return apiResponse;
    }
    @Transactional
    public ApiResponse FinalUpdateUpdate(Long orderId, Long orderItemId,OrderItem orderItemList) {
        ApiResponse apiResponse = new ApiResponse();
        Map<String, Object> object = new HashMap<>();
      
        if(orderItemList.getQuantity()>0) {
        Optional<Order> orderOpt = orderRepository.findById(orderId);
        if (orderOpt.isPresent()) {
            Order order = orderOpt.get();
           
            List<OrderItem> items1=order.getOrderItems();
            Optional<OrderItem> orderProduct=order.getOrderItems().stream().filter((p)->p.getId()==orderItemList.getId()).findAny();
            if(orderProduct.isPresent()) {
            	int existingQuantity=0;
            	OrderItem item=orderProduct.get();
            	existingQuantity=item.getQuantity();
            	 System.out.println("asdgfer"+orderItemList.getCquantity()+"=="+orderItemList.getQuantity());
             	
            	if(orderItemList.getCquantity()==0) {
            		orderItemList.setOrderstatus("final");
            		orderItemList.setQuantity(item.getQuantity());
            		orderItemList.setOrderNumber(order.getOrderNumber());
                	item.setOrderstatus("final");
                	item.setQuantity(existingQuantity);
                	OrderQuantityReduced(orderItemList.getProductId(),item.getQuantity(),"inc");
                	//priceCalculatorService.Calculator(orderId, orderItemList, item.getUserId());
            	}else {
            	  	    if(orderItemList.getCquantity()==0) {
            		OrderItem newadd=new OrderItem();
            		newadd.setOrder(order);
            		newadd.setOrderstatus("final");
            		newadd.setUserId(item.getUserId());
            		newadd.setProductId(item.getProductId());
            		newadd.setProductName(item.getProductName());
            		newadd.setAppoved_date(item.getAppoved_date());
            		newadd.setCquantity(orderItemList.getQuantity());
            		newadd.setTempproductId(item.getTempproductId());
            		newadd.setQuantity(orderItemList.getCquantity());
            		newadd.setOrderNumber(order.getOrderNumber());
                    
            		OrderQuantityReduced(orderItemList.getProductId(),item.getQuantity(),"inc");
                	
            		newadd.setAppoved_date(LocalDateTime.now());
            		priceCalculatorService.Calculator(orderId, item, item.getUserId());
                    
            		items1.add(newadd);
                    }else {
                    	item.setOrderstatus("final");
                		item.setOrderNumber(order.getOrderNumber());
                        
                		item.setQuantity(orderItemList.getQuantity());
                		OrderQuantityReduced(orderItemList.getProductId(),item.getQuantity(),"inc");
                    	
                     	priceCalculatorService.Calculator(orderId, item, item.getUserId());
                    
                    }
            	}
            	
            	 object.put("orderProduct", order);
            	 
             	
            }
            apiResponse.setMessage("Order has been Final Quantity  :-"+orderItemList.getCquantity()+" \n Approved Product Quantity  :-"+orderItemList.getQuantity());
            apiResponse.setStatus(true);
           apiResponse.setData(object);
        }else {
        	 apiResponse.setMessage("adfdf");
             apiResponse.setStatus(false);
        }
        }else {
        	apiResponse.setMessage("Wrong Quantity");
        }
        return apiResponse;
    }
    
    public void OrderQuantityReduced(Long pid,int quantity,String inc) {
    	
    }
    @Transactional
    public ApiResponse FinalUpdatebackup(Long orderId, Long orderItemId, List<OrderItem> orderItemList) {
        ApiResponse apiResponse = new ApiResponse();
        Map<String, Object> object = new HashMap<>();

        Optional<Order> orderOpt = orderRepository.findById(orderId);
        if (orderOpt.isPresent()) {
            Order order = orderOpt.get();
            List<OrderItem> existingItems = order.getOrderItems();
            
            // Map existing items for fast lookup
            Map<Long, OrderItem> existingItemMap = existingItems.stream()
                .filter(oi -> oi.getId() != null)
                .collect(Collectors.toMap(OrderItem::getId, oi -> oi));

            // Use iterator to safely remove while iterating
            Iterator<OrderItem> iterator = existingItems.iterator();
            while (iterator.hasNext()) {
                OrderItem existingItem = iterator.next();
                Long existingId = existingItem.getId();

                // Find matching incoming item
                Optional<OrderItem> match = orderItemList.stream()
                    .filter(incoming -> Objects.equals(incoming.getId(), existingId))
                    .findFirst();

                if (match.isPresent()) {
                    OrderItem incomingItem = match.get();

                    // Update logic
                    existingItem.setOrderstatus("final");
                    existingItem.setQuantity(existingItem.getQuantity() - incomingItem.getQuantity());
                    order.setPaymenttype("Approved");
                    // 💣 Deletion condition
                    if (existingItem.getQuantity() <= 0 && "Approved".equalsIgnoreCase(existingItem.getOrderstatus())) {
                        System.out.println("Deleting item with ID: " + existingId);
                        orderItemRepository.delete(existingItem); // remove from DB
                        iterator.remove(); // remove from list
                        order.setOrderType("final");
                        order.setPaymenttype("Delivered");
                    }
                    priceCalculatorService.Calculator(order.getId(), incomingItem, incomingItem.getUserId());
                    
                }
            }

            // Handle new items
            for (OrderItem incomingItem : orderItemList) {
                if (incomingItem.getId() == null || !existingItemMap.containsKey(incomingItem.getId())) {
                    incomingItem.setOrder(order);
                    incomingItem.setOrderstatus("Approved");
                    incomingItem.setAppoved_date(LocalDateTime.now());
                    incomingItem.setDate_return(LocalDateTime.now());
                    existingItems.add(incomingItem);
                    System.out.println("Added new item");
                }
            }

            // Save updated order
            orderRepository.save(order);
            

            
            
            object.put("items", order);
            apiResponse.setStatus(true);
            apiResponse.setMessage("Order items updated successfully");
            apiResponse.setData(object);

        } else {
            apiResponse.setStatus(false);
            apiResponse.setMessage("Wrong Order Number");
            apiResponse.setData(null);
        }

        return apiResponse;
    }
    @Transactional
    public ApiResponse FinalUpdate(Long orderId, Long orderItemId, List<OrderItem> orderItemList) {
        ApiResponse apiResponse = new ApiResponse();
        Map<String, Object> object = new HashMap<>();

        Optional<Order> orderOpt = orderRepository.findById(orderId);
        if (orderOpt.isPresent()) {
            Order order = orderOpt.get();
            List<OrderItem> items=order.getOrderItems();
            Optional<OrderItem> itemsOrderItems=orderItemRepository.findById(orderItemId);
            if(itemsOrderItems.isPresent()) {
            	OrderItem item1=itemsOrderItems.get();
            	
            }
            
            // Handle new items
           
            }

            // Save updated order
            //orderRepository.save(order);
            

            
    
            apiResponse.setStatus(true);
            apiResponse.setMessage("Order items updated successfully");
            apiResponse.setData(object);

      

        return apiResponse;
    }


    @Transactional
    public ApiResponse orderItemUpdate(Long orderId, Long orderItemId, OrderItem updatedItem) {
        ApiResponse apiResponse = new ApiResponse();
        Map<String, Object> responseData = new HashMap<>();

        Optional<Order> orderOpt = orderRepository.findById(orderId);
        if (orderOpt.isEmpty()) {
            apiResponse.setStatus(false);
            apiResponse.setMessage("Order not found");
            apiResponse.setData(responseData);
            return apiResponse;
        }

        Order order = orderOpt.get();
        Optional<OrderItem> orderItemOpt = orderItemRepository.findById(orderItemId);
        if (orderItemOpt.isEmpty()) {
            apiResponse.setStatus(false);
            apiResponse.setMessage("Order item not found");
            apiResponse.setData(responseData);
            return apiResponse;
        }

        OrderItem existingItem = orderItemOpt.get();

        // Create OrderReturn record
        OrderReturn orderReturn = new OrderReturn();
        List<Long> orderReturnId=orderReturnRepository.findAll()
        		.stream().map(OrderReturn::getId).collect(Collectors.toList());
        orderReturn.setId(MissingIdgenerate(orderReturnId));
        orderReturn.setProductId(existingItem.getProductId());
        orderReturn.setUserId(existingItem.getUserId());
        orderReturn.setProductUserId(order.getProductuserId());
        orderReturn.setOrderNumber(order.getOrderNumber());
        orderReturn.setOrderId(order.getId());
        orderReturn.setTempAdminUser(Long.parseLong(existingItem.getTempproductId()));
        orderReturn.setStatus("Pending");

        if (updatedItem.getQuantity() == 0) {
            // Full return
            orderReturn.setQuantity(updatedItem.getCquantity());
            
            orderReturnRepository.save(orderReturn);

            order.getOrderItems().remove(existingItem);
            orderItemRepository.delete(existingItem);
        } else {
            // Partial return
            int returnQty = existingItem.getQuantity() - updatedItem.getQuantity();
            orderReturn.setQuantity(returnQty);
            orderReturnRepository.save(orderReturn);

            existingItem.setQuantity(returnQty);
            existingItem.setDate_return(LocalDateTime.now());
            existingItem.setOrderstatus("Approved");
            orderItemRepository.save(existingItem);
        }

        // Save updated order
        Order updatedOrder = orderRepository.save(order);
        responseData.put("Return", updatedOrder);

        // If no items left in order, delete the order
        boolean hasRemainingItems = updatedOrder.getOrderItems().stream()
            .anyMatch(item -> item.getQuantity() > 0);
        if (!hasRemainingItems) {
            orderRepository.delete(updatedOrder);
        }

        apiResponse.setStatus(true);
        apiResponse.setMessage("Order item updated and return processed");
        apiResponse.setData(responseData);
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
    public ApiResponse DeliveredReject(Long id,String status,Long loginUser) {
    	ApiResponse apiResponse=new ApiResponse();
    	Map<String,Object> object=new HashMap<String,Object>();
    	List<OrderItem> orderItem=new ArrayList<>();
    	Optional<Order> order=orderRepository.findById(id);
    	if(order.isPresent()) {
    		Order orderData=order.get();
    		System.out.println("safgd"+orderData.getOrderItems().size());
    		if ("Delivered".equalsIgnoreCase(status)) {
    		    List<OrderItem> items = orderData.getOrderItems();
    		    items.forEach((p)->{
    		    	p.setOrderstatus("final");
    		    	Optional<Product> p1=productRepository.findById(p.getProductId());
    		    	if(p1.isPresent()) {
    		    		Product p2=p1.get();
    		    		int newq=Integer.parseInt(p2.getQuntity())-p.getQuantity();
    		    		p2.setQuntity(""+newq);
    		    		productRepository.save(p2);
    		    	 	priceCalculatorService.Calculator(id, p, loginUser);
    	    			
    		    	}
    			   	
    		     });
    		     
    		    orderData.setPaymenttype(status);
    		    orderData.setOrderType("Order");
    		    orderRepository.save(orderData);
    		 
    		    object.put("order", orderData);
    		    apiResponse.setData(object);
    		    apiResponse.setStatus(true);
    		}
    		else if(status.equals("Rejected")) {
    			
        		orderRepository.delete(orderData);
        		apiResponse.setMessage("Order Has been Deleted");
        		apiResponse.setStatus(true);
    		}else if(status.equals("Approved")) {
    			
    			   List<OrderItem> items = orderData.getOrderItems();
       		    items.forEach((p)->{
       		    	System.out.println("String.valueOf(orderData.getProductuserId()).equals(orderData.getTempproductId())"+String.valueOf(orderData.getProductuserId()).equals(orderData.getTempproductId()));
       		 	if(String.valueOf(loginUser).equals(String.valueOf(orderData.getProductuserId()))) {
       		if(p.getOrderstatus().equals("Approval")) {
       			p.setOrderstatus("Approved");
       		 orderData.setApprovedDate(LocalDateTime.now());
       	
       		}else {
       		 		p.setOrderstatus("final");
       		 orderData.setApprovedDate(LocalDateTime.now());
   		     orderData.setPaymenttype("final");
   		     orderData.setOrderType("final");
   		 	p.setOrderstatus("final");
		     //Price Calculator new
   		 	priceCalculatorService.Calculator(id, p, loginUser);
   		 	}
   		     productQuantity(p.getProductId(),p.getQuantity(),"Desc");
   		  long count= orderData.getOrderItems().stream().filter((p1)->p1.getOrderstatus().equals("Approval")).count();
		    if(count==0) {
		    	orderData.setOrderType("Approved");
		    	orderRepository.save(orderData);
		    }
       		 	}else {
       		 	orderData.setTempadminStatus("Pending");
       		 	orderData.setTempadminDate(LocalDateTime.now());
       		 	}
       	    		
       		    	
       		 
       		    });
       		  orderRepository.save(orderData);
       		    object.put("list", order);
       		    apiResponse.setData(object);
    			apiResponse.setMessage("Order Has been Approved");
        		apiResponse.setStatus(true);
    		}else {
    			apiResponse.setMessage("InValide Parameter");
        		apiResponse.setStatus(true);
    		}
    	
    	}else {
    		apiResponse.setStatus(false);
    		apiResponse.setMessage("Invalidate Order Number");
    	}
    	
    	return apiResponse;
    }
    
    public void productQuantity(long p,int q,String status) {
    	Optional<Product> p1=productRepository.findById(p);
    	if(p1.isPresent()) {
    		Product p2=p1.get();
    		if(Integer.parseInt(p2.getQuntity())>0) {
    			int quantity=Integer.parseInt(p2.getQuntity());
    			if(status.equals("Desc")) {
    				
    			 p2.setQuntity(String.valueOf(quantity-q));
        		}
    			if(status.equals("inc")) {
    				 p2.setQuntity(String.valueOf(quantity+q));
    		        	
    			}
    			productRepository.save(p2);
    		}
    		
    		
    	}
    	
    }
    public ApiResponse tempAdminApprovedOrReject(AdminApprovedOrReject data) {
     	ApiResponse apiResponse=new ApiResponse();
    	Map<String,Object> object=new HashMap<String,Object>();
    	Optional<Order> order=orderRepository.findById(data.getOrderId());
    	if(order.isPresent()) {
    			Order order1=order.get();
    			object.put("order", order1);
    			apiResponse.setData(object);
    			apiResponse.setMessage("ORder Found");
    			apiResponse.setStatus(true);
    	}else {
    		apiResponse.setStatus(false);
    		apiResponse.setMessage("Invalidate Order Number");
    	}
    	 return apiResponse;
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
	    					p.setOrderstatus("Order");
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
 }else {
	 apiResponse.setStatus(false);
	 apiResponse.setMessage("Invalide Order Number");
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

public ApiResponse filterAdminProductdetails(Long UserId,Long tempAdmin) {
	ApiResponse apiResponse=new ApiResponse();
	Map<String,Object> object=new HashMap<String,Object>();
	
List<OrderItem> list=orderItemRepository.findByUserIdUserPanelDetails(UserId,tempAdmin);
if(list.size()>0) {
	list.forEach((p)->{
		Optional<Product> p1=productRepository.findById(p.getProductId());
		if(p1.isPresent()) {
			p.setProduct(p1.get());
		}
		assignUsers(p,tempAdmin);
	});
	List<OrderReturn> returnOrder=orderReturnRepository.findByUserIdForAdmin(UserId,tempAdmin);
	if(returnOrder.size()>0) {
		returnOrder.forEach((r)->{
			OrderItem item=new OrderItem();
			item.setOrderstatus("Return");
			item.setQuantity(r.getQuantity());
			item.setTempproductId(String.valueOf(r.getTempAdminUser()));
			Optional<Product> p2=productRepository.findById(r.getProductId());
			if(p2.isPresent()) {
				item.setProduct(p2.get());
			}
			assignUsers(item,tempAdmin);
			list.add(item);
		});
		
	}
	object.put("order", list);
	apiResponse.setData(object);
	apiResponse.setStatus(true);
	
	apiResponse.setMessage(""+list.size());
}else {
	apiResponse.setStatus(false);
	apiResponse.setMessage("Invalid User");
}
	return apiResponse;
}
public ApiResponse filterAdminUser(Long UserId) {
 	ApiResponse apiResponse=new ApiResponse();
	Map<String,Object> object=new HashMap<String,Object>();
	Optional<User> user=userRepository.findById(UserId);
	if(user.isPresent()) {
		List<OrderItem> orderUser=orderItemRepository.findByUserIdUserPanel(UserId);
System.out.println(orderUser.size());
		if(orderUser.size()>0) {
			orderUser.forEach((u)->{
				Optional<User> adminUser=userRepository.findById(Long.parseLong(u.getTempproductId()));
				if(adminUser.isPresent()) {
					u.setAdminUser(adminUser.get());
				}
			});
			object.put("user", orderUser);
			apiResponse.setData(object);
			apiResponse.setStatus(true);
			
			apiResponse.setMessage(""+orderUser.size());
		}
	}else {
		apiResponse.setStatus(false);
		apiResponse.setMessage("Invalid User");
	}
	return apiResponse;
	
}
@Transactional
    public ApiResponse deleteorder(Long id,Long userId,Long user) {
     	ApiResponse apiResponse=new ApiResponse();
    	Map<String,Object> object=new HashMap<String,Object>();
    	Optional<Order> item=orderRepository.findById(id);
    	OrderPayment orderValdiate=null;
    	OrderPayment orderValdiate1 = null;
    	List<OrderPayment> pay=new ArrayList<OrderPayment>();
    	int sizecount=0;
    	if(item.isPresent()) {
    		Order itemdata=item.get();
    		if(itemdata.getProductuserId()==Integer.parseInt(itemdata.getTempproductId())) {
    			pay= orderPaymentRepository.getPaymentListdelete(itemdata.getId(),itemdata.getProductuserId(),user);
    			if(pay.size()==0) {
        	  		apiResponse.setStatus(true);
        	  		apiResponse.setMessage("Payment Not Clear");
        	    	
        	    	 return apiResponse;
        	    	
        	  	}
    			
    		}else {
    			pay= orderPaymentRepository.getPaymentListdelete(itemdata.getId(),Long.parseLong(itemdata.getTempproductId()),user);
    			if(pay.size()==0) {
        	  		apiResponse.setStatus(true);
        	  		apiResponse.setMessage("Payment Not Clear For Temp Admin");
        	    	 return apiResponse;
        	    	
        	  	}
    			pay= orderPaymentRepository.getPaymentListdelete(itemdata.getId(),itemdata.getProductuserId(),Long.parseLong(itemdata.getTempproductId()));
    			if(pay.size()==0) {
        	  		apiResponse.setStatus(true);
        	  		apiResponse.setMessage("Payment Not Clear For  Admin");
        	    	 return apiResponse;
        	    	
        	  	}
    		}
    	 	
    		orderValdiate=pay.get(0);
    	  	System.out.println("orderValdiate"+itemdata.getTempproductId()+"=="+itemdata.getProductuserId());
    	    double remainingAmount = Double.parseDouble(orderValdiate.getRemaningamount());
    	    double remainingFineWeight = Double.parseDouble(orderValdiate.getRemainfineWeight());

    	    if (remainingAmount != 0 || remainingFineWeight != 0) {
    	        apiResponse.setStatus(false);
    	        apiResponse.setMessage("Payment Not Deleted. Payment Pending From Seller Side");
    	        return apiResponse;
    	    }
    	    
    	    if(itemdata.getProductuserId()==userId)
    	    {
    	    	  orderPaymentRepository.deleteByOrderId(itemdata.getId());
    	    	   orderRepository.delete(itemdata);
    	    	   apiResponse.setStatus(true);
    	    		apiResponse.setMessage("Payment has been Deleted");
    	    	
    	    }else {
    	    	   apiResponse.setStatus(true);
    	    		apiResponse.setMessage("You Are Not Access Delete for Product");
    	    	
    	    }
    	   
    		
    	}else {
    		apiResponse.setStatus(false);
    		apiResponse.setMessage("Wrong Order Number ");
    	}
    	return apiResponse;
    }

public ApiResponse filteruserprofile(Long userId) {
	ApiResponse apiResponse=new ApiResponse();
	Map<String,Object> object=new HashMap<String,Object>();
	long approvalcount=0;
	long Approvedcount=0;
	long finalcount=0;
	long orderCount=0;
	long total=0;
	List<Order> order=orderRepository.findByListProduct(userId);
	System.out.println("order"+order.size());
	//List<OrderItem> orderItem=orderItemRepository.findByUserIdUserPanelSetting(userId);
	if(order.size()>0) {
 for(Order ord:order) {
	 List<OrderItem> orderItem=ord.getOrderItems();
	 System.out.println("orderItem"+orderItem.size());
	 approvalcount+=orderItem.stream().filter((p)->p.getOrderstatus().equals("Approval")).count();
	 Approvedcount+=orderItem.stream().filter((p)->p.getOrderstatus().equals("Approved")).count();
	 finalcount+=orderItem.stream().filter((p)->p.getOrderstatus().equals("final")).count();
	 orderCount+=orderItem.stream().filter((p)->p.getOrderstatus().equals("Order")).count();

 }

	}
	List<OrderReturn> orderReturncout=orderReturnRepository.findByUserId(userId);
	
	if(orderReturncout.size()>0) {
long retrunover=orderReturncout.stream().filter((s)->s.getStatus().equals("Pending")).count();
		object.put("retrunover", retrunover);
		
	}
	 total=approvalcount+Approvedcount+finalcount+orderCount;
	 object.put("list", order);
		object.put("totalOrder", total);
	object.put("approvalcount", approvalcount);
	object.put("orderCount", orderCount);
	object.put("Approvedcount", Approvedcount);
	object.put("finalcount", finalcount);
	apiResponse.setData(object);
	apiResponse.setStatus(true);
	return apiResponse;
}

public ApiResponse paymentDetete(Long paymentId) {
	ApiResponse apiResponse=new ApiResponse();
	Map<String,Object> object=new HashMap<String,Object>();
Optional<OrderPayment> payment=	orderPaymentRepository.findById(paymentId);
if(payment.isPresent()) {
	OrderPayment pay=payment.get();
	orderPaymentRepository.delete(pay);
	apiResponse.setStatus(true);
	apiResponse.setMessage("Payment Delete");
}
return apiResponse;
}
public ApiResponse getQrCodeValidate(Long productId,Long userId) {
	ApiResponse apiResponse=new ApiResponse();
	Map<String,Object> object=new HashMap<String,Object>();
	Optional<User> user=userRepository.findById(userId);
	if(user.isPresent()) {
		User userData=user.get();
		
		if(userData.getStatus().equals("Active")) {
			Optional<OrderItem> orderItem=orderItemRepository.QrCodeProductHistory(productId, userId);
			if(orderItem.isPresent()) {
				OrderItem item=orderItem.get();
				item.setAdminUser(getUserById(Long.parseLong(item.getTempproductId())));
				item.setRequestor(getUserById(item.getUserId()));
				item.setProduct(getProductById(item.getProductId()));
				object.put("item", item);
				apiResponse.setData(object);
				apiResponse.setStatus(true);
				apiResponse.setMessage("User Found");
			}else {
				apiResponse.setStatus(true);
				apiResponse.setMessage("InValidate ProductId");
			}
		
		}else {
			apiResponse.setStatus(true);
			apiResponse.setMessage("User has Been InActive");
		}
		
	}else {
		apiResponse.setStatus(false);
		apiResponse.setMessage("User Not Found");
	}
	return apiResponse;
}

public  User getUserById(Long id) {
	Optional<User> user=userRepository.findById(id);
	if(user.isPresent()) {
		return user.get();
	}else {
		return null;
	}
}
public Product getProductById(Long id) {
	Optional<Product> product=productRepository.findById(id);
	if(product.isPresent()) {
		return product.get();
	}else {
		return null;
	}
}
public ApiResponse getProductActivity(Long id) {
	ApiResponse apiResponse=new ApiResponse();
	Map<String,Object> object=new HashMap<String,Object>();
	List<OrderItem> orderItem=orderItemRepository.ActivityProduct(id);
	if(orderItem.size()>0) {
	orderItem.forEach((u1)->{
		Optional<User> user1=userRepository.findById(u1.getUserId());
		if(user1.isPresent()) {
			User u=user1.get();
			u1.setRequestor(u);
			Optional<User> user12=userRepository.findById(Long.parseLong(u.getVendorid()));
			if(user12.isPresent()) {
				u1.setAdminUser(user12.get());
			}
		}
	});
	}
	List<OrderReturn> returnitem=orderReturnRepository.findByActivity(id);
	if(returnitem.size()>0) {
		returnitem.forEach((u)->{
			Optional<User> user=userRepository.findById(u.getUserId());
			if(user.isPresent()) {
				u.setAdmin(user.get());
			}
		});
	}
	object.put("orderItem", orderItem);
	object.put("orderReturn", returnitem);
	apiResponse.setData(object);
	apiResponse.setMessage("Found");
	apiResponse.setStatus(true);
	return apiResponse;
}

public Long MissingIdgenerate(List<Long> ids) {
   
    Long expected = 1L;

    for (Long id : ids) {
        if (!id.equals(expected)) {
            return expected;
        }
        expected++;
    }

    return expected; // If no gap found
}
}
