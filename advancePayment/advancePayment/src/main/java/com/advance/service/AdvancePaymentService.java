package com.advance.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.advance.AdvanceUnionView;
import com.advance.entity.PaymentAdvance;
import com.advance.entity.TokenAdvance;
import com.advance.repository.PaymentAdvanceRepo;
import com.advance.repository.TokenAdvanceRepo;
import com.advance.response.ApiResponse;
import com.advance.utills.Utills;

@Service
public class AdvancePaymentService {
	@Autowired
	private PaymentAdvanceRepo paymentAdvanceRepo;
	@Autowired
	private Utills utill;
	
@Autowired
private TokenAdvanceRepo tokenAdvanceRepo;

	public ApiResponse CreateUpdate(PaymentAdvance paymentAdvance) {

	    ApiResponse object = new ApiResponse();
	    Map<String, Object> response = new HashMap<>();
	   
        
	    try {

	        if (paymentAdvance.getId() != null) {
	        	
	            Optional<PaymentAdvance> fetch = paymentAdvanceRepo.findById(paymentAdvance.getId());

	            if (fetch.isPresent()) {

	                PaymentAdvance payment = fetch.get();

	                // ✅ Set updated values from request
	                payment.setCash(paymentAdvance.getCash());
	                payment.setFine(paymentAdvance.getFine());
	                payment.setUserId(paymentAdvance.getUserId());
	                payment.setAdminId(paymentAdvance.getAdminId());
	                payment.setCreatedDate(LocalDateTime.now());

	                PaymentAdvance updated = paymentAdvanceRepo.save(payment);

	                object.setMessage("Payment Has been Updated");
	                object.setStatus("true");
	                response.put("data", updated);

	            } else {
	            	List<Long> list = paymentAdvanceRepo.findAll()
	            	        .stream()
	            	        .map(PaymentAdvance::getId)
	            	        .collect(Collectors.toList());
	            			
	            	Long id=utill.generateMissingId(list);
	            	paymentAdvance.setId(id);
	                paymentAdvance.setCreatedDate(LocalDateTime.now());
	                PaymentAdvance saved = paymentAdvanceRepo.save(paymentAdvance);

	                object.setMessage("Payment Has been Created");
	                object.setStatus("true");
	                response.put("data", saved);
	            }

	        } else {
	        	List<Long> list = paymentAdvanceRepo.findAll()
            	        .stream()
            	        .map(PaymentAdvance::getId)
            	        .collect(Collectors.toList());
            			
            	Long id1=utill.generateMissingId(list);
            
	        	paymentAdvance.setId(id1);
	             
	            paymentAdvance.setCreatedDate(LocalDateTime.now());
	            PaymentAdvance saved = paymentAdvanceRepo.save(paymentAdvance);

	            object.setMessage("Payment Has been Created");
	            object.setStatus("true");
	            response.put("data", saved);
	        }

	        // ✅ VERY IMPORTANT
	        object.setData(response);

	    } catch (Exception e) {
	        object.setMessage("Something went wrong");
	        object.setStatus("false");
	    }

	    return object;
	}
	
	public ApiResponse getValueByUserId(Long userId) {
		ApiResponse object=new ApiResponse();
		Map<String,Object> data=new HashMap<String,Object>();
		List<PaymentAdvance> list=paymentAdvanceRepo.findByUserId(userId);
		object.setMessage("Found Data");
		object.setStatus("true");
		data.put("data", list);
		object.setData(data);
		return object;
	}
	public ApiResponse getValueByAdminId(Long adminId) {
		ApiResponse object=new ApiResponse();
		Map<String,Object> data=new HashMap<String,Object>();
		List<PaymentAdvance> list=paymentAdvanceRepo.findByAdminId(adminId);
		object.setMessage("Found Data");
		object.setStatus("true");
		data.put("data", list);
		object.setData(data);
		return object;
	}
	public ApiResponse getDeletebyAdmin(Long id) {
		ApiResponse object=new ApiResponse();
			Map<String,Object> data=new HashMap<String,Object>();
		Optional<PaymentAdvance> list=paymentAdvanceRepo.findById(id);
		if(list.isPresent()) {
			PaymentAdvance paymnetdelete=list.get();
			paymentAdvanceRepo.delete(paymnetdelete);
			object.setMessage("Found Data");
			object.setStatus("true");
			
		}else {
			object.setMessage("Not Found Data");
			object.setStatus("false");
			
		}
		return object;
	}
	public ApiResponse getDeleteAdminAdmin(Long userId,Long adminId) {
		ApiResponse object=new ApiResponse();
		Map<String,Object> data=new HashMap<String,Object>();
		List<PaymentAdvance> list=paymentAdvanceRepo.findByAdminIdAndUserId(adminId, userId);
		
		if(list.size()>0) {
			list.forEach((p)->{
				paymentAdvanceRepo.delete(p);
				
			});
		List<TokenAdvance> list1=tokenAdvanceRepo.findByAdminIdAndUserId(adminId, userId);
		list1.forEach((x)->{
			tokenAdvanceRepo.delete(x);
		});
			object.setMessage("Found Data"+list.size());
			object.setStatus("true");
			
		}else {
			object.setMessage("Not Found Data");
			object.setStatus("false");
			
		}
		return object;
	}
	
	public ApiResponse getValueByAdminIdAndUserId(Long userId,Long adminId) {
		ApiResponse object=new ApiResponse();
		Map<String,Object> data=new HashMap<String,Object>();
		List<AdvanceUnionView> listnew=new ArrayList();
		List<AdvanceUnionView> list=paymentAdvanceRepo.getAdvancePaymentsByUser(userId, adminId);
		long i = 1;
		for (AdvanceUnionView s : list) {
			AdvanceUnionView s1=new AdvanceUnionView();
			s1.setId(i);   // set current value first
			if(s.getStatus().equals("DEBIT")) {
				s1.setDeleteId("DEBIT-"+s.getId());
			}
			if(s.getStatus().equals("CREDIT")) {
				s1.setDeleteId("CREDIT-"+s.getId());
			}
			s1.setAdminId(s.getAdminId());
			s1.setCash(s.getCash());
			s1.setCreatedDate(s.getCreatedDate());
			s1.setFine(s.getFine());
			s1.setStatus(s.getStatus());
			s1.setToken(s.getToken());
			s1.setUserId(s.getUserId());
			s1.setConfirmation(s.getConfirmation());
			s1.setConfirmationdate(s.getConfirmationdate());
			s1.setComment(s.getComment());
		    listnew.add(s1);
		    i++;          // then increment
		}
		object.setMessage("Found Data");
		object.setStatus("true");
		data.put("data", listnew);
		object.setData(data);
		return object;
	}
	
	 

}
