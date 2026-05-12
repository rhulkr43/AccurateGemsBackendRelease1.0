package com.advance.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.advance.TokenRequest;
import com.advance.entity.PaymentAdvance;
import com.advance.entity.TokenAdvance;
import com.advance.response.ApiResponse;
import com.advance.service.AdvancePaymentService;
import com.advance.service.TokencAdvanceService;

@RestController
@RequestMapping("/api/advance")
public class AdvancePaymentController {
	@Autowired
	private TokencAdvanceService tokencAdvanceService;
	@Autowired
	private AdvancePaymentService advancePaymentService;
	
	@PostMapping("/create")
	public ApiResponse AdvancePayment(@RequestBody  PaymentAdvance paymentAdvance) {
		return advancePaymentService.CreateUpdate(paymentAdvance);
	}
	@PostMapping("/list/ByAdmin/{adminId}")
	public ApiResponse AdvancePaymentAdminId(@PathVariable("adminId") Long adminId) {
		return advancePaymentService.getValueByAdminId(adminId);
	}
	@PostMapping("/list/ByUser/{userId}")
	public ApiResponse AdvancePaymentByUser(@PathVariable("userId") Long userId) {
		return advancePaymentService.getValueByUserId(userId);
	}
	
	@PostMapping("/list/ByUserAdmin/{userId}/{adminId}")
	public ApiResponse AdvancePaymentByUserAdmin(@PathVariable("userId") Long userId,@PathVariable("adminId") Long adminId) {
		return advancePaymentService.getValueByAdminIdAndUserId(userId, adminId);
	}
	@PostMapping("/GenerateToken")
	public ApiResponse GenerateToken(@RequestBody  TokenAdvance tokenAdvance) {
		return tokencAdvanceService.Generated(tokenAdvance);
	}
	
	
	@DeleteMapping("/delete/{id}")
	public ApiResponse deletePayment(@PathVariable("id") Long id) {
		return advancePaymentService.getDeletebyAdmin(id);
	}
	@PostMapping("/list/deleteByUserAdmin/{userId}/{adminId}")
	public ApiResponse deleteByUserAdmin(@PathVariable("userId") Long userId,@PathVariable("adminId") Long adminId) {
		return advancePaymentService.getDeleteAdminAdmin(userId, adminId);
	}
	
	@DeleteMapping("/delete/token/{id}")
	public ApiResponse deleteTokenById(@PathVariable("id") Long id) {
		return tokencAdvanceService.deleteByToken(id);
	}
	@PostMapping("/TokenValidate")
	public ApiResponse TokenValidate(@RequestBody TokenRequest request) {
		return tokencAdvanceService.TokenValidate(request);
	}
	
	
	

}
