package com.pratham.order.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.pratham.order.Entity.Cart;
import com.pratham.order.Entity.Order;
import com.pratham.order.Entity.OrderItem;
import com.pratham.order.Entity.Product;
import com.pratham.order.Repository.CartRepository;
import com.pratham.order.Repository.OrderItemRepository;
import com.pratham.order.Repository.OrderRepository;
import com.pratham.order.Repository.ProductRepository;
import com.pratham.order.Response.ApiResponse;
import com.pratham.order.Service.OrderService;
import com.pratham.order.Service.PriceCalculatorService;
import com.pratham.order.bean.AdminApprovedOrReject;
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
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
	
    @Autowired
    private OrderService orderService;
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private OrderItemRepository orderItemRepository;
	@Autowired
	private ProductRepository productRepository;
 @Autowired
 private CartRepository cartRepository;
   
 @Autowired
private PriceCalculatorService priceCalculatorService;
 @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }
 

    @PostMapping
    public ApiResponse createOrder(@RequestBody ProductResponse response) {

        List<ProductDetails> p = response.getProduct();

        Map<String, Object> orderdaList1 = new HashMap<>();
        StringJoiner s = new StringJoiner(",");

        ApiResponse apiResponse = new ApiResponse();
        Set<String> uniqueAdmin = new HashSet<>();

        for (ProductDetails p1 : p) {
            uniqueAdmin.add(p1.getProductuserId());
        }

        uniqueAdmin.forEach((ord) -> {

            List<OrderItem> orderItemList = new ArrayList<>();

            List<Long> ids = orderRepository.findAllIdsOrdered();

            Order order1 = new Order();
            order1.setId(orderService.MissingIdgenerate(ids));

            order1.setAddress(response.getOrder().getAddress());
            order1.setApprovaldays(response.getOrder().getApprovaldays());
            order1.setComment(response.getOrder().getComment());
            order1.setFullname(response.getOrder().getFullname());
            order1.setPaymenttype("ByNow");
            order1.setOrderType(response.getOrder().getOrderType());
            order1.setPhoneNumber(response.getOrder().getPhoneNumber());
            order1.setUserId(response.getOrder().getUserId());
            order1.setProductuserId(Long.parseLong(ord));

            // fetch existing ids
            List<Long> itemfetch = orderItemRepository.findAll()
                    .stream()
                    .map(OrderItem::getId)
                    .collect(Collectors.toList());

            Long orderItemId = orderService.MissingIdgenerate(itemfetch);

            for (ProductDetails orderitem : p) {

                if (orderitem.getProductuserId().equals(ord)) {

                    OrderItem orderit = new OrderItem();

                    orderit.setId(orderItemId++);  // ✅ increment correctly

                    orderit.setPrice(0);
                    orderit.setProductId(orderitem.getProductId());
                    orderit.setQuantity(orderitem.getQuantity());
                    orderit.setUserId(response.getOrder().getUserId());
                    orderit.setProductName(orderitem.getProductName());
                    orderit.setAppoved_date(LocalDateTime.now());
                    orderit.setTempproductId(orderitem.getTempProductId());
                    orderit.setOrderstatus(response.getOrder().getOrderType());
                    orderit.setDate_return(LocalDateTime.now());
                    orderit.setOrderNumber(order1.getOrderNumber());
                    orderit.setOrder(order1);

                    orderItemList.add(orderit);

                    Optional<Cart> cartdelete = cartRepository.getCartByUserIdDelete(
                            Long.parseLong("" + orderitem.getUserId()),
                            Long.parseLong("" + orderitem.getProductId()));

                    cartdelete.ifPresent(cartRepository::delete);
                }
            }

            order1.setOrderItems(orderItemList);
            order1.setApproverComment(response.getOrder().getComment());

            if (!orderItemList.isEmpty()) {
                order1.setTempproductId(orderItemList.get(0).getTempproductId());
            }

            Order orderl = orderService.createOrder(order1);

            s.add(orderl.getOrderNumber());

        });

        orderdaList1.put("order", s.toString());

        apiResponse.setStatus(true);
        apiResponse.setData(orderdaList1);

        return apiResponse;
    }
    

 
  @PutMapping("/update/{id}")
  public ApiResponse updateOrder(@PathVariable("id") Long id,@RequestBody Order order ) {
	return  orderService.createUpdateOrder(id,order);
  }
  
  @PutMapping("/ApprovedOrReject/{id}/{status}")
  public ApiResponse ApprovedOrReject(@PathVariable("id") Long id,@PathVariable("status") String status) {
	return  orderService.ApprovedOrReject(id,status);
  }
  
  @PutMapping("/finalorder/{orderId}/{itemId}")
  public ApiResponse finalorder(@PathVariable("orderId") Long orderId,@PathVariable("itemId") Long itemId,@RequestBody OrderItem orderItem) {
	return  orderService.finalorder(orderId,itemId,orderItem);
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
  @GetMapping("details/{userId}/{type}")
  public ApiResponse ByUserdetails(@PathVariable Long userId,@PathVariable String type) {
        return orderService.getOrderByRequestordetails(userId,type);
    }
  @GetMapping("useridfilter/{userId}/{type}/{loginUser}")
  public ApiResponse ByUserINAdminView(@PathVariable Long userId,@PathVariable String type,@PathVariable Long loginUser) {
        return orderService.getOrderByRequestorByUserINAdminView(userId,type,loginUser);
    }
  @GetMapping("admin/{userId}/{type}")
  public ApiResponse ByUseradmin(@PathVariable Long userId,@PathVariable String type) {
        return orderService.getOrderByRequestoradmin(userId,type);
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
  @GetMapping("getReturnUpdate/{id}/{status}/{userId}")
  public ApiResponse getReturnListByUser(@PathVariable Long id,@PathVariable String status,@PathVariable Long userId) {
        return orderService.getReturnUpdate(id,status,userId);
    }
 @PostMapping("orderItemUpdate/{orderId}/{orderItemId}")
 public ApiResponse orderItemUpdateFinalUpdate(@PathVariable("orderId") Long orderId,@PathVariable("orderItemId") Long orderItemId,@RequestBody OrderItem orderItem) {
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
 
 @PostMapping("/tempAdminApprovedOrReject")
 public ApiResponse tempAdminApprovedOrReject(@RequestBody AdminApprovedOrReject data) {
		 return orderService.tempAdminApprovedOrReject(data);
 }
 
 @GetMapping("/DeliveredReject/{id}/{status}/{loginUser}")
 public ApiResponse DeliveredRejectProduct(@PathVariable("id") Long id,@PathVariable("status") String status,@PathVariable("loginUser") Long loginUser) {
		 return orderService.DeliveredReject(id,status,loginUser);
 }
 @PostMapping("/orderbyreturn/{userId}")
 public ApiResponse orderconfirm(@PathVariable("userId") Long userId) {
	
	 return orderService.ordernumber(userId);
 }
 
 @PutMapping("/orderItemdelete/{id}")
 public ApiResponse deleteorderItem(@PathVariable("id") Long id) {
	 return orderService.deleteorderItem(id);
 }
 @DeleteMapping("/orderdelete/{id}/{userId}/{user}")
 public ApiResponse deleteorder(@PathVariable("id") Long id,@PathVariable("userId") Long userId,@PathVariable("user") Long user) {
	 return orderService.deleteorder(id,userId,user);
 }
 @GetMapping("/filterAdmin/{userId}")
 public ApiResponse filterAdmin(@PathVariable("userId") Long userId) {
	 return orderService.filterAdminUser(userId);
 }
 @GetMapping("/filterAdminProductdetails/{userId}/{tempAdmin}")
 public ApiResponse filterAdminProductdetails(@PathVariable("userId") Long userId,@PathVariable("tempAdmin") Long tempAdmin) {
	 return orderService.filterAdminProductdetails(userId,tempAdmin);
 }
 @GetMapping("/userprofile/{userId}")
 public ApiResponse filteruserprofiles(@PathVariable("userId") Long userId) {
	 return orderService.filteruserprofile(userId);
 }
 
 @GetMapping("/listofProduct/{tempId}")
 public ApiResponse listofProduct(@PathVariable("tempId") Long tempId) {
	 return orderService.listofProduct(tempId);
 }
 @GetMapping("/activity/{productId}")
 public ApiResponse getProductActivity(@PathVariable("productId") Long productId) {
	 return orderService.getProductActivity(productId);
 }
 @GetMapping("/QrCodeValidate/{productId}/{userId}")
 public ApiResponse getQrCodeValidate(@PathVariable("productId") Long productId,@PathVariable("userId") Long userId) {
	 return orderService.getQrCodeValidate(productId,userId);
 }
 @GetMapping("/paymentDetete/{paymentId}")
 public ApiResponse paymentDetete(@PathVariable("paymentId") Long paymentId) {
	 return orderService.paymentDetete(paymentId);
 }
}
