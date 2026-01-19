package com.pratham.product.Controller;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pratham.product.InMemoryCaching;
import com.pratham.product.DTO.ApiAccessDTO;
import com.pratham.product.Entity.Product;
import com.pratham.product.Service.UserProductService;
import com.pratham.productUtills.ApiResponse;

import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/user/product")
public class UserProductController {
	@Autowired
	private UserProductService userProductService;

	@Autowired
	 private  InMemoryCaching product;
	
	@GetMapping("/getByUserid/{userId}")
	public ApiResponse getByUserId(@PathVariable("userId") long userId){
		return userProductService.getDataByUserIdAsync(userId);
	}
//	@GetMapping("/V1/getByUseridnew/{userId}")
//	public ApiResponse getAllProductByUserId(@PathVariable("userId") long userId){
//		return userProductService.getDataByUserIdnewV1(userId);
//	}
	@GetMapping("/getByUseridnew/{userId}")
	public ApiResponse getByUserIdnew(@PathVariable("userId") long userId){
		return userProductService.getDataByUserIdnew(userId);
	}
	@PostMapping("/getProductByAdmin")
	public CompletableFuture<ApiResponse> getProductByAdmin(@RequestBody ApiAccessDTO apiAccess){
		return userProductService.getProductByAdmin(apiAccess);
	}
	@GetMapping("/getBySupiler/{SupilerId}")
	public ApiResponse getBySupilerId(@PathVariable("SupilerId") long SupilerId){
		return userProductService.getDataByVendorId(SupilerId);
	}
	
	 @GetMapping("/getProductByCat/{cat}/{userId}")
	    public CompletableFuture<ApiResponse> getProductByCat(@PathVariable("cat") String cat,@PathVariable("userId") long userId) {
	        return userProductService.getProductByCatNameAsync(cat, userId);
	    }
	@GetMapping("/getSuperAdminProduct")
	public ApiResponse defaultProduct() {
		return userProductService.getDefaultProduct();
	}
	@GetMapping("v1/getSuperAdminProduct")
	public ApiResponse defaultProductV1() {
		return userProductService.getDefaultproductV1();
	}
	
	@GetMapping("/getProductforCreator/{userId}")
	public List<Product> getProduct(@PathVariable("userId") String userId) {
		return userProductService.getProductByUser(userId);
	}

}
