package com.pratham.order.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import com.pratham.order.Service.OrderService;
import com.pratham.order.Entity.Order;
import com.pratham.order.Entity.OrderItem;
import com.pratham.order.Entity.OrderPayment;
import com.pratham.order.Entity.Product;
import com.pratham.order.Entity.User;
import com.pratham.order.Repository.OrderItemRepository;
import com.pratham.order.Repository.OrderPaymentRepository;
import com.pratham.order.Repository.OrderRepository;
import com.pratham.order.Repository.ProductRepository;
import com.pratham.order.Repository.UserRepository;
import com.pratham.order.Response.ApiResponse;
import com.pratham.order.bean.PaymentDTO;

@Service
public class PriceCalculatorService {
	
	@Autowired
	private ProductRepository productRepository;
	
	@Autowired
	private OrderItemRepository orderItemRepository;
	
	@Autowired
	private OrderRepository orderRepository;
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private OrderPaymentRepository orderPaymentRepository;
	
	@Autowired
	@Lazy
	private OrderService orderService1;
	
	
	public ApiResponse CreatePayment(OrderPayment  orderPayment) {
		ApiResponse apiResponse=new ApiResponse();
		 Map<String,Object> obj=new HashMap<String,Object>();
		 List<Long> findId=orderPaymentRepository.findAll()
				 						.stream()
				 						.map(OrderPayment::getId)
				 						.collect(Collectors.toList());
		 List<OrderPayment> list=orderPaymentRepository.getPaymentListByUserIdAndOrderId(orderPayment.getUserId(), orderPayment.getOrderId());
			 if(list.size()>0) {
			 OrderPayment newpay1=list.get(list.size()-1);
			 orderPayment.setId(orderService1.MissingIdgenerate(findId));
			   
				    // Convert values safely to BigDecimal
			 	
				 	 BigDecimal totalamount = safeStringToBigDecimal(newpay1.getRemaningamount());
					 BigDecimal payamount = safeStringToBigDecimal(orderPayment.getPayamount());
					    BigDecimal remainingamount = totalamount.subtract(payamount);
						
					 orderPayment.setPayamount(""+payamount);
					 orderPayment.setRemaningamount(""+remainingamount);
					  priceUpdate(orderPayment);
					
			 orderPaymentRepository.save(orderPayment);
				
			 list.add(orderPayment);
				if(String.valueOf(orderPayment.getRemaningamount()).equals("0") && String.valueOf(orderPayment.getRemainfineWeight()).equals("0")) {
					Optional<Order> order=orderRepository.findById(orderPayment.getOrderId());
					if(order.isPresent()) {
						Order order1=order.get();
						
						if(String.valueOf(order1.getProductuserId()).equals(String.valueOf(orderPayment.getTempadminId()))) {
							order1.setPaymentstatus("Completed");
						}else {
							order1.setPaymentstatus("Payment Completed");
						}
						
						orderRepository.save(order1);
						 obj.put("order1", order1);
					}
				}
			 obj.put("payment", list);
			
				
			 apiResponse.setData(obj);
			 apiResponse.setStatus(true);
			 apiResponse.setMessage("Payment List");
		 }else {
			 orderPayment.setId(orderService1.MissingIdgenerate(findId));
			 
			 priceUpdate(orderPayment);
			 
			 orderPaymentRepository.save(orderPayment);
				if(String.valueOf(orderPayment.getRemaningamount()).equals("0")) {
					Optional<Order> order=orderRepository.findById(orderPayment.getOrderId());
					if(order.isPresent()) {
						Order order1=order.get();
						System.out.println("////"+String.valueOf(order1.getProductuserId()).equals(String.valueOf(orderPayment.getAdminId()))+"==="+orderPayment.getAdminId()+"==="+order1.getProductuserId());
						if(String.valueOf(order1.getProductuserId()).equals(String.valueOf(orderPayment.getTempadminId()))) {
							order1.setPaymentstatus("Completed");
						}else {
							order1.setPaymentstatus("Payment Completed");
						}
						
						orderRepository.save(order1);
						 obj.put("order1", order1);
					}
				}
			 obj.put("payment", orderPayment);
			 apiResponse.setData(obj);
			 apiResponse.setMessage("Payment List");
		 }
		 
		return apiResponse;
	
		 
	}
	
	public void priceUpdate(OrderPayment orderPayment) {
			 BigDecimal payweight = safeStringToBigDecimal(orderPayment.getPayfineWeight());
			BigDecimal totalfinewright = safeStringToBigDecimal(orderPayment.getFineWeight());
			
			BigDecimal remaning= totalfinewright.subtract(payweight);
			
			if(orderPayment.getFineprice()!="") {
					orderPayment.setFineWeight("0.000");
				
			}
			
			orderPayment.setRemainfineWeight(String.valueOf(remaning));		
			
			BigDecimal fineprice = safeStringToBigDecimal(orderPayment.getFineprice());
			BigDecimal totalAmount=safeStringToBigDecimal("");
			if("".equals(orderPayment.getPayfineWeight()) && !"".equals(orderPayment.getFineprice())) {
			 totalAmount = totalfinewright
			        .multiply(fineprice)
			        .divide(new BigDecimal("10"), 2, RoundingMode.HALF_UP);
			 orderPayment.setFineWeight(String.valueOf("0"));		
				
		}else {
			 totalAmount = payweight
			        .multiply(fineprice)
			        .divide(new BigDecimal("10"), 2, RoundingMode.HALF_UP);
			 orderPayment.setFineWeight(String.valueOf(remaning));		
				
		}
			
			BigDecimal totalpay = safeStringToBigDecimal(orderPayment.getTotalamount());
			BigDecimal payamount = safeStringToBigDecimal(orderPayment.getPayamount());
			BigDecimal totalAmount1=totalpay.add(totalAmount).subtract(payamount);
			orderPayment.setTotalamount(String.valueOf(totalAmount1));
			BigDecimal finalremaningamount =totalAmount1;
			
			BigDecimal roundedfinalremaningamount = finalremaningamount.setScale(0, RoundingMode.HALF_UP);

			orderPayment.setRemaningamount(String.valueOf(roundedfinalremaningamount));
			
	}
	
	public ApiResponse getPaymentListByUserIdAndAdminIdOrder(Long id,Long userid) {
		Map<String,Object> obj=new HashMap<String,Object>();
		ApiResponse apiResponse=new ApiResponse();
		
		 List<OrderPayment> list=orderPaymentRepository.getPaymentListByUserIdAndAdminIdOrder(id,userid);
		 if(list.size()>0) {
			 
			 apiResponse.setStatus(true);
			 obj.put("list", list);
			 apiResponse.setMessage("Payment Found");
		 }else {
			 apiResponse.setStatus(false);
			 apiResponse.setMessage("No Payment Found");
		 }
		  apiResponse.setData(obj);
		 return apiResponse;
	}
	public ApiResponse getPaymentByUserAndOrderId(PaymentDTO  paymentdto) {
		ApiResponse apiResponse=new ApiResponse();
		 Map<String,Object> obj=new HashMap<String,Object>();
		 System.out.println(paymentdto.getUserId()+"=="+paymentdto.getOrderId()+"="+paymentdto.getLoginId());
		 List<OrderPayment> list=orderPaymentRepository.getPaymentListByUserIdAndOrderIdPaymrny(paymentdto.getUserId(), paymentdto.getOrderId(),paymentdto.getLoginId());
		 System.out.print(list.size());
		 if(list.size()>0) {
		
			 apiResponse.setStatus(true);
			 obj.put("list", list);
			 apiResponse.setMessage("Payment Found");
		 }else {
			 apiResponse.setStatus(false);
			 apiResponse.setMessage("No Payment Found");
		 }
		 apiResponse.setData(obj);
		 return apiResponse;
	}
	private double safeToDouble(String val) {
	    try {
	        if (val == null || val.trim().isEmpty()) return 0.0;
	        return Double.parseDouble(val);
	    } catch (Exception e) {
	        return 0.0; // or log error
	    }
	}
	public ApiResponse paymentList(Long userId,Long adminId)
	{
	    ApiResponse response = new ApiResponse();
	    Map<String,Object> obj=new HashMap<String,Object>();
	    List<OrderPayment> list=  orderPaymentRepository.getPaymentSummaryByUser(userId, adminId);
	  for(OrderPayment p:list) {
		  List<OrderPayment> paysum=orderPaymentRepository.getPaymentListByUserIdAndOrderIdPaymrny(userId, p.getOrderId(), adminId);
		 	OrderPayment p1=paysum.get(paysum.size()-1);
		  double payamountlist= paysum.stream().mapToDouble(pay->safeToDouble(pay.getPayamount())).sum();
		  p.setPayamount(""+payamountlist);
		 p.setRemaningamount(p1.getRemaningamount());
		double payfinegoldlist= paysum.stream().mapToDouble(pay->safeToDouble(pay.getPayfineWeight())).sum();
			p.setPayfineWeight(""+payfinegoldlist);
		long rem=	paysum.stream().filter(x->x.getFineprice()!=null).count();
		if(rem>1) {
			p.setRemainfineWeight("0.0");
		}
		
	  }
	
	if(list.size()>0) {
		list.forEach(p->{
			 Optional<Order> order=orderRepository.findById(p.getOrderId());
				if(order.isPresent()) {
					p.setOrderNumber(order.get().getOrderNumber());
				}
		 });
		obj.put("list", list);
		response.setData(obj);
		response.setMessage("Payment Found");
		response.setStatus(true);
	}else {
		response.setStatus(false);
		response.setMessage("Payment Not Found");
	}
	    return response;
	};
	public ApiResponse Calculator(Long orderId,OrderItem orderItemId,Long userId) {
		ApiResponse apiResponse=new ApiResponse();
		 Map<String,Object> obj=new HashMap<String,Object>();
		 Optional<User> user=userRepository.findById(userId);
		 if(user.isPresent()) {
			 User u=user.get();
			 Optional<Order> items=orderRepository.findById(orderId);
			 if(items.isPresent()) {
				 Order item=items.get();
				Optional<OrderItem> orderItemData= item.getOrderItems().stream().filter((s)->s.getId()==orderItemId.getId()).findFirst();
				 if(orderItemData.isPresent()) {
					 OrderItem orderItm=orderItemData.get();
					 Optional<Product> p=productRepository.findById(orderItm.getProductId());
					 if(p.isPresent()) {
						 Product p1=p.get();
						 if(p1.getProductCategoryType().equals("Rudraksh") || p1.getProductCategoryType().equals("Color Stone")) {
						 if(orderItm.getTempproductId().endsWith(String.valueOf(u.getVendorid()))) {
							 p1.setTempadminprice(p1.getAdminprice());
						 }else {
							 p1.setTempadminprice(p1.getPrice());
						  }
						  }
						 else {
							 if(orderItm.getTempproductId().endsWith(String.valueOf(userId))) {
								 p1.setTempadminprice(p1.getAdminprice());
							 }
								
						 }
						
					 switch(p1.getProductCategoryType()) {
				        case "Rudraksh":
					        	return RudrakshaCalculator(p1,orderItm,item);
					        	
						case "Color Stone":
				             return ColorStoneCalculator(p1,orderItm,item);
					       
					        case "Diamond":
					         //   Handle discontinued product
					        	   return DiamondCalculator(p1,orderItm,item);
					        case "Jewellery":
						         //   Handle discontinued product
						        	   return JeweleryCalculator(p1,orderItm,item);
									            
					          
					        default:
					          
   }
						
					 }else {
						 apiResponse.setData(obj);
						 apiResponse.setMessage("InValide Product Id");
						 apiResponse.setStatus(true);
					 }
							 
				 }else {
					 apiResponse.setData(obj);
					 apiResponse.setMessage("InValide Order Item Id");
					 apiResponse.setStatus(false);
				 }
				
			 }else {
				 
				 apiResponse.setData(obj);
				 apiResponse.setMessage("InValide Order  Id");
				 apiResponse.setStatus(false);
			 }
			
		 }else {
			 apiResponse.setMessage("Invalide User Id");
			 apiResponse.setStatus(false);
		 }
		
		 return apiResponse;
		    
		}
		public ApiResponse DiamondCalculator(Product p, OrderItem items, Order order) {
			ApiResponse apiResponse=new ApiResponse();
			 Map<String,Object> obj=new HashMap<String,Object>();
		
			BigDecimal netweight1 = safeStringToBigDecimal(p.getNetweight());
			BigDecimal netweight=netweight1.multiply(safeStringToBigDecimal(String.valueOf(items.getQuantity())));
	    	
			BigDecimal melting = safeStringToBigDecimal(p.getMini());
			
			//carat and carat price cal
			BigDecimal carat = safeStringToBigDecimal(p.getCarat());
			
	    	BigDecimal caratPrice = safeStringToBigDecimal(p.getCaratPrice());
	    	BigDecimal totalCaratPrice1=carat.multiply(caratPrice);
	    	BigDecimal totalCaratPrice=totalCaratPrice1.multiply(safeStringToBigDecimal(String.valueOf(items.getQuantity())));
	    	
	    	items.setTotalCaratPrice(String.valueOf(totalCaratPrice));
	    	
	      if(p.getItemtype().equals("Per Pice")) {
	    		BigDecimal quantity=safeStringToBigDecimal(p.getPtypeValue());
	    		BigDecimal perpicprice=quantity.multiply(safeStringToBigDecimal(String.valueOf(items.getQuantity())));
	    		items.setPerPice(String.valueOf(perpicprice));
	    	}
	    	if(p.getItemtype().equals("Wastage")) {
	    		BigDecimal perpicprice=safeStringToBigDecimal(p.getPtypeValue());
	    		melting=melting.add(perpicprice);
	    		
	    	}
	    	if(p.getItemtype().equals("Per Gram")) {
	    		BigDecimal perpicprice=safeStringToBigDecimal(p.getPtypeValue());
	    		netweight=netweight.multiply(perpicprice);
	    		items.setPerGram(String.valueOf(netweight));
	    	}
	    	BigDecimal malringfinal = melting.divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP);

	    	BigDecimal totalGoldWeight=netweight.multiply(malringfinal);
	    	BigDecimal pergmPrice     = safeStringToBigDecimal(items.getPerGram());
	    	BigDecimal perpcPrice     = safeStringToBigDecimal(items.getPerPice());


	    	items.setFine_weight(String.valueOf(totalGoldWeight = totalGoldWeight.setScale(4, RoundingMode.HALF_UP)));
	    	if(!String.valueOf(order.getProductuserId()).equals(order.getTempproductId())) {
	    		//for temp admi
	    		BigDecimal tempCaratPrice = safeStringToBigDecimal(p.getAdminprice());
	    		BigDecimal totalCaratPrice3=carat.multiply(tempCaratPrice);
	    		BigDecimal tempCaratPricewithQuantity = safeStringToBigDecimal(String.valueOf(items.getQuantity()));
	    	
	    		BigDecimal totalCaratPricefinal =
	    		        tempCaratPricewithQuantity
	    		                .multiply(totalCaratPrice3)
	    		                .add(pergmPrice)
	    		                .add(perpcPrice)
	    		                .setScale(2, RoundingMode.HALF_UP);
	    		double finalValue = totalCaratPricefinal.doubleValue();
	    		items.setTempadminprice(String.valueOf(finalValue));
		     
	    		//for user
		    	BigDecimal usercaratPrice = safeStringToBigDecimal(items.getTotalCaratPrice());
		    
		    	// Add all BigDecimal values
		    	BigDecimal total = usercaratPrice
		    	                      .add(pergmPrice)
		    	                      .add(perpcPrice)
		    	                      .setScale(2, RoundingMode.HALF_UP);

		    	// Return type double
		    	double finalValue1 = total.doubleValue();	
		    	items.setPrice(finalValue1);
		     	
	    	}else {
	    		BigDecimal usercaratPrice = safeStringToBigDecimal(items.getTotalCaratPrice());
		    	
		    	// Add all BigDecimal values
		    	BigDecimal total = usercaratPrice
		    	                      .add(pergmPrice)
		    	                      .add(perpcPrice)
		    	                      .setScale(2, RoundingMode.HALF_UP);

		    	// Return type double
		    	double finalValue = total.doubleValue();	
		    	items.setPrice(finalValue);
		    	items.setTempadminprice(String.valueOf(finalValue));
	    	}
	    	orderItemRepository.save(items);
	    	 apiResponse.setData(obj);
			 apiResponse.setMessage("InValide Order  Id");
			 apiResponse.setStatus(false);

			 return apiResponse;
			
	    }
		public ApiResponse JeweleryCalculator(Product p, OrderItem items, Order order) {
			ApiResponse apiResponse=new ApiResponse();
			 Map<String,Object> obj=new HashMap<String,Object>();
		
			BigDecimal netweight = safeStringToBigDecimal(p.getNetweight());
			BigDecimal melting = safeStringToBigDecimal(p.getMukhi());
			
			if(p.getItemtype().equals("Per Pice")) {
	    		BigDecimal quantity=safeStringToBigDecimal(p.getPtypeValue());
	    		BigDecimal perpicprice=quantity.multiply(safeStringToBigDecimal(String.valueOf(items.getQuantity())));
		    	items.setPerPice(String.valueOf(perpicprice));
	    	}
			if (p.getItemtype().equals("Wastage")) {
				
			    BigDecimal perpicprice = safeStringToBigDecimal(p.getPtypeValue());

			    // Correct: assign back
			    melting = melting.add(perpicprice);

			    System.out.println("Updated melting = " + melting.toPlainString());
			}
	    	if (p.getItemtype().equals("Per Gram")) {

	    	    BigDecimal perpicprice = safeStringToBigDecimal(p.getPtypeValue());

	    	    // Multiply correctly
	    	    BigDecimal total = netweight.multiply(perpicprice);

	    	    // Store the calculated value
	    	    items.setPerGram(total.toPlainString());

	    	    System.out.println("Calculated PerGram = " + total.toPlainString());
	    	}
	    	BigDecimal totalGoldWeight = netweight
	    	        .multiply(melting)      // multiply net weight × melting %
	    	        .multiply(safeStringToBigDecimal(""+items.getQuantity()))
		    	    .divide(BigDecimal.valueOf(100)) // convert % into actual value
	    	        .setScale(4, RoundingMode.HALF_UP);	System.out.println("melting"+melting+"netweight"+netweight+"totalGoldWeight"+totalGoldWeight);
	    	        UserPriceCalculator(p, items, order);
	    	    	
		    if(!p.getCreatedBy().equals(order.getTempproductId()) && p.getItemtype().equals("Wastage")) {
		    	BigDecimal tempnetweight = safeStringToBigDecimal(p.getNetweight());
		    	BigDecimal maltingTempadmin = safeStringToBigDecimal(p.getAdminprice());
		    	 BigDecimal melting1 = safeStringToBigDecimal(p.getMukhi());
		    	 BigDecimal melting1V = melting1.add(maltingTempadmin);
					
		    	BigDecimal totalGoldWeight1 = tempnetweight
		    	        .multiply(melting1V)      // multiply net weight × melting %
		    	        .multiply(safeStringToBigDecimal(""+items.getQuantity()))
		    	        .divide(BigDecimal.valueOf(100)) // convert % into actual value
		    	        .setScale(4, RoundingMode.HALF_UP);	System.out.println("melting"+melting+"netweight"+netweight+"totalGoldWeight"+totalGoldWeight);
				items.setTempadminfineweight(""+totalGoldWeight1);
				//items.setTempadminprice("0");
		    }else {
		    	BigDecimal tempnetweight = safeStringToBigDecimal(p.getNetweight());
		    	 BigDecimal melting1 = safeStringToBigDecimal(p.getMukhi());
		    	 	
		    	BigDecimal totalGoldWeight1 = tempnetweight
		    	        .multiply(melting1)      // multiply net weight × melting %
		    	        .multiply(safeStringToBigDecimal(""+items.getQuantity()))
		    	        .divide(BigDecimal.valueOf(100)) // convert % into actual value
		    	        .setScale(4, RoundingMode.HALF_UP);	System.out.println("melting"+melting+"netweight"+netweight+"totalGoldWeight"+totalGoldWeight);
		    	       // items.setPrice(0);
				
		    }
	    	BigDecimal pergmPrice     = safeStringToBigDecimal(items.getPerGram());
	    	BigDecimal perpcPrice     = safeStringToBigDecimal(items.getPerPice());
	    	items.setFine_weight(String.valueOf(totalGoldWeight));
	    	//Rahul Ccom
	    	orderItemRepository.save(items);
	    	 apiResponse.setData(obj);
			 apiResponse.setMessage("InValide Order  Id");
			 apiResponse.setStatus(false);

			 return apiResponse;
		
		}
		
	public void UserPriceCalculator(Product p, OrderItem items, Order order) {
			
    		BigDecimal tempCaratPrice = safeStringToBigDecimal(p.getAdminprice());
    		BigDecimal tempCaratPriceuser = safeStringToBigDecimal(p.getItemtype());
        	BigDecimal tempCaratPricewithQuantity =tempCaratPrice.multiply(safeStringToBigDecimal(String.valueOf(items.getQuantity())));
    		
    		BigDecimal totalCaratPricefinal =
    		        tempCaratPricewithQuantity
    		                .setScale(2, RoundingMode.HALF_UP);
    		double finalValue = totalCaratPricefinal.doubleValue();
    		items.setTempadminprice(String.valueOf(finalValue));
    		BigDecimal tempCaratPricewithQuantityusermain =tempCaratPriceuser.multiply(safeStringToBigDecimal(String.valueOf(items.getQuantity())));
        	 BigDecimal totalCaratPricefinalUser =
    				 tempCaratPricewithQuantityusermain
     		              .setScale(2, RoundingMode.HALF_UP);
     		double finalValueuser = totalCaratPricefinalUser.doubleValue();
     		items.setPrice(finalValueuser);
		}
	
	
	
	public ApiResponse ColorStoneCalculator(Product p, OrderItem items, Order order) {
	    ApiResponse s1=new ApiResponse();
	    Map<String,Object> obj=new HashMap<String,Object>();
	    try {
	     	BigDecimal carat = safeStringToBigDecimal(p.getCarat());
	    	BigDecimal caratPrice = safeStringToBigDecimal(p.getCaratPrice());
	    	BigDecimal price = carat.multiply(caratPrice);
	    	
	    	BigDecimal tempadminprice =carat.multiply(safeStringToBigDecimal(p.getAdminprice()));
		    int quantity = items.getQuantity();
		    BigDecimal Price1 = price.multiply(BigDecimal.valueOf(quantity));
	        BigDecimal tempadminpricePrice = tempadminprice.multiply(BigDecimal.valueOf(quantity));
	       BigDecimal totalorder = safeStringToBigDecimalWithDefault(order.getTotalpriceuser(), BigDecimal.ZERO)
                    .add(Price1);
	       BigDecimal temptotalorder = safeStringToBigDecimalWithDefault(order.getTempadminprice(), BigDecimal.ZERO)
                       .add(tempadminpricePrice);
	        order.setTotalpriceuser(String.valueOf(totalorder));
			 order.setTempadminprice(String.valueOf(temptotalorder));
			 Optional<OrderItem> item=order.getOrderItems().stream().filter((p3)->p3.getId()==items.getId()).findFirst();
			 if(item.isPresent()) {
				 OrderItem s=item.get();
				 s.setTempadminprice(String.valueOf(tempadminpricePrice));
				 s.setPrice(Double.parseDouble(""+Price1));
			 }
			 orderRepository.save(order);
			obj.put("order", order);
			s1.setData(obj);
			return s1;
	    } catch (Exception e) {
	        System.err.println("Error in RudrakshaCalculator: " + e.getMessage());
	        e.printStackTrace();
	       
	    }
		return s1;
	}
	
	public ApiResponse RudrakshaCalculator(Product p, OrderItem items, Order order) {
		  ApiResponse apiResponse=new ApiResponse();
		    Map<String,Object> obj=new HashMap<String,Object>();
		 
		try {
		 
	        BigDecimal price = safeStringToBigDecimal(p.getPrice());
	        BigDecimal tempadminprice = safeStringToBigDecimal(p.getAdminprice());
	        int quantity = items.getQuantity();

	        BigDecimal Price = price.multiply(BigDecimal.valueOf(quantity));
	        BigDecimal tempadminpricePrice = tempadminprice.multiply(BigDecimal.valueOf(quantity));

	        BigDecimal totalorder = safeStringToBigDecimalWithDefault(order.getTotalpriceuser(), BigDecimal.ZERO)
	                .add(Price);
	        BigDecimal temptotalorder = safeStringToBigDecimalWithDefault(order.getTempadminprice(), BigDecimal.ZERO)
	                .add(tempadminpricePrice);

	        order.setTotalpriceuser(String.valueOf(totalorder));
	        order.setTempadminprice(String.valueOf(temptotalorder));

	        // Create a copy of list to avoid ConcurrentModificationException
	        List<OrderItem> orderItemsCopy = new ArrayList<>(order.getOrderItems());

	        for (OrderItem oi : orderItemsCopy) {
	            if (oi.getId().equals(items.getId())) {
	                oi.setTempadminprice(String.valueOf(tempadminpricePrice));
	                oi.setPrice(Price.doubleValue());
	                break; // Found the matching item
	            }
	        }

	        orderRepository.save(order);
	        apiResponse.setData(obj);
			 apiResponse.setMessage("InValide Order  Id");
			 apiResponse.setStatus(false);

			 return apiResponse;
		
	      

	    } catch (Exception e) {
	        System.err.println("Error in RudrakshaCalculator: " + e.getMessage());
	        e.printStackTrace();
	    }
		 return apiResponse;
	}

	private BigDecimal safeStringToBigDecimalWithDefault(String numberStr, BigDecimal defaultValue) {
	    if (numberStr == null || numberStr.trim().isEmpty()) {
	        return defaultValue;
	    }
	    
	    try {
	        String cleanNumber = numberStr.replaceAll("[^\\d.-]", "").trim();
	        return new BigDecimal(cleanNumber);
	    } catch (NumberFormatException e) {
	        return defaultValue;
	    }
	}
	
	private BigDecimal safeStringToBigDecimal(String numberStr) {
	    System.out.println("numberStr: " + numberStr);

	    if (numberStr == null || numberStr.trim().isEmpty()) {
	        return BigDecimal.ZERO;
	    }

	    try {
	        // Remove all non-numeric characters except digits, minus sign, and dot
	        String cleanNumber = numberStr.replaceAll("[^\\d.-]", "").trim();

	        // If the cleaned number is still empty or invalid, return zero safely
	        if (cleanNumber.isEmpty() || cleanNumber.equals("-") || cleanNumber.equals(".") || cleanNumber.equals("-.")) {
	            return BigDecimal.ZERO;
	        }

	        return new BigDecimal(cleanNumber);
	    } catch (NumberFormatException e) {
	        System.err.println("Invalid number format for input: " + numberStr);
	        return BigDecimal.ZERO; // fallback instead of throwing exception
	    }
	}

}

