package com.pratham.product.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pratham.product.Entity.Product;
import com.pratham.product.Repository.ImageRepository;
import com.pratham.productUtills.ApiResponse;

@Service
public class UserProductService {
	
	@Autowired
	private ImageRepository imageRepository;
	
	public ApiResponse getDataByUserId(long userId) {
		ApiResponse apiResponse=new ApiResponse();
		List<Product> list=imageRepository.getProductByuserId(userId);
		if(list.size()>0) {
			apiResponse.setStatus(true);
			Map<String,Object> data=new HashMap<String,Object>();
			data.put("list", list);
			apiResponse.setData(data);
			apiResponse.setMessage("List Of User Product");
			
		}else {
			apiResponse.setStatus(false);
			
			apiResponse.setMessage("No Product Found");
		}
		return apiResponse;
		
	}

	public ApiResponse getDataByVendorId(long VendorId) {
		ApiResponse apiResponse=new ApiResponse();
		List<Product> list=imageRepository.getProductByVendorId(VendorId);
		if(list.size()>0) {
			apiResponse.setStatus(true);
				Map<String,Object> data=new HashMap<String,Object>();
			data.put("list", list);
			apiResponse.setData(data);
			apiResponse.setMessage("List Of User Product");
			
		}else {
			
			apiResponse.setStatus(false);
				apiResponse.setMessage("List Of User Product");
		}
		return apiResponse;
		
	}
	public ApiResponse getDefaultproduct() {
		ApiResponse apiResponse=new ApiResponse();
		List<Product> list=imageRepository.getDefaultProductd();
		if(list.size()>0) {
			apiResponse.setStatus(true);
				Map<String,Object> data=new HashMap<String,Object>();
			data.put("list", list);
			apiResponse.setData(data);
			apiResponse.setMessage("List Of User Product");
			
		}else {
			
			apiResponse.setStatus(false);
			apiResponse.setMessage("List Of User Product");
		}
		return apiResponse;
		
	}
	
	public List<Product> getProductByUser(String userId) {
		List<Product> list=imageRepository.getProductByUser(userId);
	
		return list;
		
	}

}
