package com.pratham.product.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pratham.product.Entity.Product;
import com.pratham.product.Service.UserProductService;
import com.pratham.productUtills.ApiResponse;

@RestController
@CrossOrigin(origins = "http://localhost:9005")
@RequestMapping("/api/user/product")
public class UserProductController {
	@Autowired
	private UserProductService userProductService;
	@GetMapping("/getByUserid/{userId}")
	public ApiResponse getByUserId(@PathVariable("userId") long userId){
		return userProductService.getDataByUserId(userId);
	}
	@GetMapping("/getBySupiler/{SupilerId}")
	public ApiResponse getBySupilerId(@PathVariable("SupilerId") long SupilerId){
		return userProductService.getDataByVendorId(SupilerId);
	}
	
	@GetMapping("/getSuperAdminProduct")
	public ApiResponse defaultProduct() {
		return userProductService.getDefaultproduct();
	}
	
	@GetMapping("/getProductforCreator/{userId}")
	public List<Product> getProduct(@PathVariable("userId") String userId) {
		return userProductService.getProductByUser(userId);
	}

}
