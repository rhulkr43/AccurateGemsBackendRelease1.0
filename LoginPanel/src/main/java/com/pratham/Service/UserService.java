package com.pratham.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.pratham.ApiResponse.ApiResponse;
import com.pratham.ApiResponse.SmsResponse;
import com.pratham.Model.Supiler;
import com.pratham.Model.User;
import com.pratham.Repositpry.LoginRepository;
import com.pratham.Repositpry.SupilerRepository;

import jakarta.transaction.Transactional;

@Service
public class UserService {
	
	private final boolean STATUS_PASS=true;
	private final boolean STATUS_FAIL=false;
	private final String STATUS_PASS_MESSAGE="USER CREATED";
	private final String STATUS_FAIL_MESSAGE="USER NOT CREATED";
	@Autowired
	private LoginRepository userRepository;
	
	@Autowired
	private SupilerRepository supilerRepository;
	
	@Autowired
	RestTemplate rest;
	@Transactional
	public ApiResponse  CreateUser(User user) {
		ApiResponse apiResponse=new ApiResponse();
		Map<String,Object> responseData=new HashMap<String,Object>();
		
		if(user!=null) {
			
			User usersave=userRepository.save(user);
			
		
			responseData.put("data", usersave);
			apiResponse.setData(responseData);
			apiResponse.setMessage(STATUS_PASS_MESSAGE);
			apiResponse.setStatus(STATUS_PASS);
			
		}else {
			apiResponse.setMessage(STATUS_FAIL_MESSAGE);
			apiResponse.setStatus(STATUS_FAIL);
		}
				return apiResponse;
		
		
	}
	
	public List<User> getAllUser(){
		ApiResponse apiResponse=new ApiResponse();
		Map<String,Object> data=new HashMap<String,Object>();
		List<User> userlist=(List<User>) userRepository.findAll();
		
		return userlist;
	}
	
	public List<User> getUserList(String userid){
		return userRepository.findByUserId(userid);
	}
	public ApiResponse findByMobile(String mobile) {
		ApiResponse apiResponse=new ApiResponse();
		Map<String,Object> data=new HashMap<String,Object>();
		
		Optional<User> user=userRepository.findByMobile(mobile);
		if(user.isPresent()) {
			User user1=user.get();
			user1.setLastLogin(LocalDateTime.now());
			userRepository.save(user1);
			data.put("login", user.get());
			apiResponse.setData(data);
			apiResponse.setMessage(STATUS_PASS_MESSAGE);
			apiResponse.setStatus(STATUS_PASS);
		}else {
			apiResponse.setMessage(STATUS_FAIL_MESSAGE);
			apiResponse.setStatus(STATUS_FAIL);
		}
		
		return apiResponse;
	}
	public ApiResponse findByMobileOTP(String mobile) {
		ApiResponse apiResponse=new ApiResponse();
		Map<String,Object> data=new HashMap<String,Object>();
		
		Optional<User> user=userRepository.findByMobile(mobile);
		if(user.isPresent()) {
			User user1=user.get();
			user1.setLastLogin(LocalDateTime.now());
			userRepository.save(user1);
			SmsResponse sms=getOTP(user1.getMobile());
			data.put("login", user.get());
			apiResponse.setData(data);
			//apiResponse.s("otp",sms.getOtp());
			apiResponse.setOtp(sms.getOtp());
			apiResponse.setMessage(STATUS_PASS_MESSAGE);
			apiResponse.setStatus(STATUS_PASS);
		}else {
			apiResponse.setMessage(STATUS_FAIL_MESSAGE);
			apiResponse.setStatus(STATUS_FAIL);
		}
		return apiResponse;
	}
	
	public SmsResponse getOTP(String mobile) {
		SmsResponse sms=new SmsResponse();
		try {
			sms=rest.getForObject(
			            "https://2factor.in/API/V1/58b2ebbc-e6b5-11ef-8b17-0200cd936042/SMS/+91"+mobile+"/AUTOGEN2/OTP1",
			            SmsResponse.class);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return sms;
	}

	
	public Optional<User> getbyuser(Long id) {
		
		return userRepository.findById(id);
	}
	public List<User> getIdByVendor(String vendorid){
		
		return userRepository.findByVendorid(vendorid);
	}
	public Optional<User> getbyAdharCard(String adharcard) {
	
		return userRepository.findByAdharCard(adharcard);
		
	}
	public Optional<User> getbyRegisterTypeValue(String registertypevalue) {
		
		return 	userRepository.findByregistertypevalue(registertypevalue);
		
	}
	
}
