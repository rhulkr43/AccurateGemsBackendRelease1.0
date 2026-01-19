package com.pratham.order.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pratham.order.Entity.OrderPayment;
import com.pratham.order.Response.ApiResponse;
import com.pratham.order.Service.PriceCalculatorService;
import com.pratham.order.bean.PaymentDTO;

@RestController
@RequestMapping("/api/payment")
public class PriceCalculatorController {

	@Autowired
	private PriceCalculatorService priceCalculatorService;
	


	 @PostMapping("/list")
	public ApiResponse getPaymentByUserAndOrderId(@RequestBody PaymentDTO paymentDTO) {
		return priceCalculatorService.getPaymentByUserAndOrderId(paymentDTO);
	}
	@GetMapping("/order/{id}/{userid}")
	public ApiResponse GetOrderById(@PathVariable("id") Long id,@PathVariable("userid") Long userid) {
		return priceCalculatorService.getPaymentListByUserIdAndAdminIdOrder(id,userid);
	}
	 @PostMapping("/CreatePayment")
	public ApiResponse CreatePayment(@RequestBody OrderPayment orderPayment) {
		return priceCalculatorService.CreatePayment(orderPayment);
	}
	 
	 @GetMapping("/paymentList/{userId}/{adminId}")
	 public ApiResponse paymentList(@PathVariable Long userId,@PathVariable Long adminId) {
		 return priceCalculatorService.paymentList(userId, adminId);
	 }
	
	
}
