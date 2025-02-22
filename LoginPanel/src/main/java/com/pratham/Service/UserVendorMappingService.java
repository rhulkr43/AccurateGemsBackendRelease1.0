package com.pratham.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pratham.ApiResponse.ApiResponse;
import com.pratham.Model.UserVendorMapping;
import com.pratham.Repositpry.UserVendorMappingRepository;

@Service
public class UserVendorMappingService {

	private final String ACCESS_FOUND="USER MAPPING FOUND";
	private final String ACCESS_NOT_FOUND="USER MAPPING NOT FOUND";
	@Autowired
	private UserVendorMappingRepository userVendorMappingRepository;
	
	public ApiResponse createUserMapping(UserVendorMapping userVendorMapping)
	{
		ApiResponse apiResponse=new ApiResponse();
		UserVendorMapping userMapping=userVendorMappingRepository.save(userVendorMapping);
		if(userMapping!=null) {
			Map<String,Object> response=new HashMap<String,Object>();
			response.put("response", userMapping);
			apiResponse.setStatus(true);
			apiResponse.setMessage(ACCESS_FOUND);
			apiResponse.setData(response);
			
		}else {
			apiResponse.setStatus(false);
			apiResponse.setMessage(ACCESS_NOT_FOUND);
		
		}
		return apiResponse;
		
	}
	
	public ApiResponse getAllAccessbyVendorId(long vendorId) {
		ApiResponse apiResponse=new ApiResponse();
		List<UserVendorMapping> list=userVendorMappingRepository.findMappingByVendorId(vendorId);
		if(list.size()>0) {
			Map<String,Object> response=new HashMap<String,Object>();
			response.put("response", list);
			apiResponse.setStatus(true);
			apiResponse.setMessage(ACCESS_FOUND);
			apiResponse.setData(response);
		}else {
			apiResponse.setStatus(false);
			apiResponse.setMessage(ACCESS_NOT_FOUND);
		}
		return apiResponse;
	}
	public ApiResponse getAllAccessbyUserId(long UserId) {
		ApiResponse apiResponse=new ApiResponse();
		List<UserVendorMapping> list=userVendorMappingRepository.findMappingByuserId(UserId);
		if(list.size()>0) {
			Map<String,Object> response=new HashMap<String,Object>();
			response.put("response", list);
			apiResponse.setStatus(true);
			apiResponse.setMessage(ACCESS_FOUND);
			apiResponse.setData(response);
		}else {
			apiResponse.setStatus(false);
			apiResponse.setMessage(ACCESS_NOT_FOUND);
		}
		return apiResponse;
	}
	public ApiResponse getAllAccessMapping() {
		ApiResponse apiResponse=new ApiResponse();
		List<UserVendorMapping> list=userVendorMappingRepository.findAll();
		if(list.size()>0) {
			Map<String,Object> response=new HashMap<String,Object>();
			response.put("response", list);
			apiResponse.setStatus(true);
			apiResponse.setMessage(ACCESS_FOUND);
			apiResponse.setData(response);
		}else {
			apiResponse.setStatus(false);
			apiResponse.setMessage(ACCESS_NOT_FOUND);
		}
		return apiResponse;
	}

}
