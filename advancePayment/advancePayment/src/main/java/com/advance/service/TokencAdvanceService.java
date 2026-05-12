package com.advance.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import org.antlr.v4.runtime.misc.Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.advance.TokenRequest;
import com.advance.entity.OrderItem;
import com.advance.entity.OrderPayment;
import com.advance.entity.PaymentAdvance;
import com.advance.entity.TokenAdvance;
import com.advance.repository.OrderItemRepository;
import com.advance.repository.OrderPaymentRepository;
import com.advance.repository.PaymentAdvanceRepo;
import com.advance.repository.TokenAdvanceRepo;
import com.advance.response.ApiResponse;
import com.advance.utills.Utills;

@Service
public class TokencAdvanceService {
	
	@Autowired
	private TokenAdvanceRepo tokenAdvanceRepository; 
	@Autowired 
	private PaymentAdvanceRepo paymentAdvanceRepo;
	@Autowired
	private Utills utill;
	@Autowired
	private OrderItemRepository orderItemRepository;
	
	@Autowired
	private OrderPaymentRepository orderPaymentRepository;
	
	
    public ApiResponse Generated(TokenAdvance advancetoken) {

        ApiResponse object = new ApiResponse();
        Map<String, Object> data = new HashMap<>();

        try {

            // ==============================
            // CREATE
            // ==============================
            if (advancetoken.getId() == null) {

                advancetoken.setCreatedDate(LocalDateTime.now());

                // Default confirmation status
                   advancetoken.setConfirmation(advancetoken.getConfirmation());
               
                List<Long> id=tokenAdvanceRepository.findAll()
                .stream()
                .map(TokenAdvance::getId)
                .collect(Collectors.toList());
                advancetoken.setId(utill.generateMissingId(id));
           
                String token=generateToken(advancetoken.getCash(),advancetoken.getFine());
                advancetoken.setToken(token);
                BigDecimal tokenfine = safeBigDecimal(advancetoken.getFine())
                        .setScale(3, RoundingMode.HALF_UP);
advancetoken.setFine(tokenfine.toString());

BigDecimal tokencash = safeBigDecimal(advancetoken.getCash())
                        .setScale(3, RoundingMode.HALF_UP);
advancetoken.setCash(tokencash.toString());
                TokenAdvance saved = tokenAdvanceRepository.save(advancetoken);

                data.put("tokenAdvance", saved);

                object.setStatus("true");
                object.setMessage("Token Advance Created Successfully");
                object.setData(data);
            }

            // ==============================
            // UPDATE
            // ==============================
            else {

                Optional<TokenAdvance> existing =
                        tokenAdvanceRepository.findById(advancetoken.getId());

                if (existing.isPresent()) {

                    TokenAdvance updateObj = existing.get();

                    updateObj.setUserId(advancetoken.getUserId());
                    updateObj.setAdminId(advancetoken.getAdminId());
                    updateObj.setFine(advancetoken.getFine());
                    updateObj.setCash(advancetoken.getCash());
                    
                     updateObj.setConfirmation(advancetoken.getConfirmation());

                    if ("YES".equalsIgnoreCase(advancetoken.getConfirmation())) {
                        updateObj.setConfirmationdate(LocalDateTime.now());
                    }

                    TokenAdvance updated = tokenAdvanceRepository.save(updateObj);

                    data.put("tokenAdvance", updated);

                    object.setStatus("true");
                    object.setMessage("Token Advance Updated Successfully");
                    object.setData(data);

                } else {

                    object.setStatus("false");
                    object.setMessage("Token Advance Not Found");
                }
            }

        } catch (Exception e) {

            object.setStatus("false");
            object.setMessage("Error: " + e.getMessage());
        }

        return object;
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
    
    public ApiResponse deleteByToken(Long id) {
   	 ApiResponse object = new ApiResponse();
        Map<String, Object> data = new HashMap<>();
     Optional<TokenAdvance>  d=  tokenAdvanceRepository.findById(id);
     if(d.isPresent()) {
    	 TokenAdvance token=d.get();
    	 tokenAdvanceRepository.delete(token);
    	 object.setMessage("Token has been Deleted");
    	 object.setStatus("true");
     }else {
    	 object.setMessage("InValid Id");
    	 object.setStatus("false");
     }
        return object;
   }
    private String generateToken(String fine, String cash) {

        boolean hasGold = cash != null && !cash.trim().isEmpty();
        boolean hasCash = fine != null && !fine.trim().isEmpty();

        String prefix = "";

        if (hasCash && hasGold) {
            prefix = "CAFI";
        } 
        else if (hasCash) {
            prefix = "CA";
        } 
        else if (hasGold) {
            prefix = "FI";
        } 
        else {
            prefix = "T";
        }

        // Generate 5 digit random number (10000 - 99999)
        int random5Digit = (int) (Math.random() * 90000) + 10000;

        return prefix + random5Digit;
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
	public void priceUpdate(OrderPayment orderPayment) {
		 BigDecimal payweight = safeStringToBigDecimal(orderPayment.getPayfineWeight());
		BigDecimal totalfinewright = safeStringToBigDecimal(orderPayment.getFineWeight());
		
		BigDecimal remaning= totalfinewright.subtract(payweight);
		
		if(orderPayment.getFineprice()!="") {
				orderPayment.setFineWeight("0.000");
				orderPayment.setTotalamount(null);
			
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
			
		 orderPayment.setFineWeight(String.valueOf(totalfinewright));		
			
	}
		
		BigDecimal totalpay = safeStringToBigDecimal(orderPayment.getTotalamount());
		BigDecimal payamount = safeStringToBigDecimal(orderPayment.getPayamount());
		BigDecimal totalAmount1=totalpay.add(totalAmount).subtract(payamount);
		orderPayment.setTotalamount(String.valueOf(totalpay));
		BigDecimal finalremaningamount =totalAmount1;
		
		BigDecimal roundedfinalremaningamount = finalremaningamount.setScale(0, RoundingMode.HALF_UP);

		orderPayment.setRemaningamount(String.valueOf(roundedfinalremaningamount));
		if(orderPayment.getFineprice()!=null) {
			orderPayment.setTotalamount(String.valueOf(roundedfinalremaningamount));
		}
}
	public ApiResponse TokenValidate(TokenRequest request) {
		ApiResponse object = new ApiResponse();
        Map<String, Object> data = new HashMap<>();
        OrderPayment payment1=null;
        List<Long> list=orderPaymentRepository.findAll()
				.stream()
				.map(OrderPayment::getId)
				.collect(Collectors.toList());
   
    		
    	Optional<OrderItem> item=	orderItemRepository.findById(request.getOrderItem());
    		if(item.isPresent()) {
    			OrderItem item1=item.get();
    			OrderPayment newor=new OrderPayment();
    			if(request.getPaymentId()==null) {
    			newor.setId(MissingIdgenerate(list));
    			newor.setPay_date(LocalDateTime.now());
    			priceUpdate(newor);
    			payment1=orderPaymentRepository.save(newor);
    			request.setPaymentId(payment1.getId());
    			}
    			
    		
        Long payamount = null;
        Long remaningamount=null;
        Long payGold=null;
        Long remaingfine=null;
       
        
        Optional<OrderPayment> payment=orderPaymentRepository.findById(request.getPaymentId());
        if(payment.isPresent()) {
        	OrderPayment payment2=payment.get();
        	Optional<TokenAdvance> token=tokenAdvanceRepository.findByToken(request.getTokenId());
        	if(token.isPresent()) {
        		TokenAdvance token1=token.get();
        		if(token1.getConfirmation().equals("Expired")) {
        			object.setMessage("Tokend Already Used");
        			object.setStatus("false");
        			return object;
        		}
        		payment1=new OrderPayment();
        		// ------------------- CASH VALIDATION -------------------
        		if(token1.getCash()!=null && !token1.getCash().trim().isEmpty())
        		{
        		BigDecimal tokenCash = safeBigDecimal(token1.getCash());

        		if (token1.getCash()!=null) {

        		    BigDecimal remainingAmount = safeBigDecimal(payment2.getRemaningamount());
        		    BigDecimal alreadyPaid = safeBigDecimal(payment2.getPayamount());
        		  
        		    // remaining = remaining - tokenCash
        		    BigDecimal newRemainingAmount = remainingAmount.subtract(tokenCash);
        		    if (newRemainingAmount.compareTo(BigDecimal.ZERO) < 0) {
        		    	object.setMessage("Token cash exceeds remaining amount");
        		    	object.setStatus("false");
        		    	return object;
        		    }
        		  

        		    // paid = alreadyPaid + tokenCash
        		    BigDecimal newPaidAmount = alreadyPaid.add(tokenCash);
        		    BigDecimal totalamount=  alreadyPaid.add(remainingAmount);
        		    BigDecimal remaningamount1=  totalamount.subtract(newPaidAmount);
        			
        		    payment1.setPayamount(tokenCash.toPlainString());
        		    payment1.setTotalamount(""+totalamount);
        		    payment1.setRemaningamount(""+remaningamount1);
          		  
        		    
        		}
        	}
        		// ---------- CASH VALIDATION ----------
        		if(token1.getFine()!=null && !token1.getFine().trim().isEmpty())
        		{
        		
        		BigDecimal tokentokenFine = safeBigDecimal(token1.getFine());

        		if (tokentokenFine.compareTo(BigDecimal.ZERO)>0) {

        		    BigDecimal tokenFine = new BigDecimal(token1.getFine());
        		    BigDecimal remainingFine = new BigDecimal(payment2.getRemainfineWeight());

        		    BigDecimal newRemaining = remainingFine.subtract(tokenFine);
        		  
        		    payment2.setFineprice(payment2.getFineprice());
        		    payment2.setFineWeight(payment2.getFineWeight());
        		    payment2.setTotalamount(payment2.getTotalamount());
        		 
        		    payment1.setPayfineWeight(""+tokenFine);
        		    payment1.setFineWeight(remainingFine.toString());
        		    payment1.setRemainfineWeight(newRemaining.toString());
        		    payment1.setRemaningamount(""+payment2.getRemaningamount());
        		    payment1.setPayamount(payment2.getPayamount());
        		    payment1.setTotalamount(payment2.getTotalamount());
        		
        		}
        		}
        		boolean isAdminValid = Objects.equals(
        			    String.valueOf(token1.getAdminId()),
        			    String.valueOf(item1.getTempproductId())
        			);

        			boolean isUserValid = Objects.equals(
        			    String.valueOf(token1.getUserId()),
        			    String.valueOf(item1.getUserId())
        			);

        			if (!isAdminValid) {
        			    object.setMessage("Access denied. This token is not associated with your admin account.");
        			    object.setStatus("false");
        			    return object;
        			}

        			if (!isUserValid) {
        			    object.setMessage("This record does not belong to your account.");
        			    object.setStatus("false");
        			    return object;
        			}
        		payment1.setId(utill.generateMissingId(list));
        		//payment1.setPayamount(String.valueOf(payamount));
        	//	payment1.setPayfineWeight(""+payGold);
        	//	payment1.setRemainfineWeight(""+remaingfine);
        		//payment1.setRemaningamount(""+remaningamount);
        		payment1.setAdminId(payment2.getAdminId());
        		payment1.setUserId(payment2.getUserId());
        		payment1.setTempadminId(payment2.getTempadminId());
        		payment1.setOrderId(payment2.getOrderId());
        	
        		
        		orderPaymentRepository.save(payment1);
        		token1.setConfirmation("Expired");
        		token1.setConfirmationdate(LocalDateTime.now());
        		tokenAdvanceRepository.save(token1);
        		object.setStatus("true");
                object.setMessage("Updated");
        	
        	}else {
        	object.setStatus("false");
            object.setMessage("Token Issue ");
        	}
        }
        else {
        	 object.setStatus("false");
             object.setMessage("Wrong ");
        }
    	}
		return object;
	}
	
	
	private BigDecimal safeBigDecimal(String value) {
	    try {
	        if (value == null || value.trim().isEmpty()) {
	            return BigDecimal.ZERO;
	        }

	        // Remove comma if present (e.g. 30,000.50)
	        value = value.replace(",", "").trim();

	        return new BigDecimal(value);
	    } catch (Exception e) {
	        return BigDecimal.ZERO; // or throw custom exception if needed
	    }
	}
    
 

}
