package com.pratham.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pratham.UtillsConstraints;
import com.pratham.ApiResponse.ApiResponse;
import com.pratham.ApiResponse.SmsResponse;
import com.pratham.DTO.SupilerDTO;
import com.pratham.DTO.UserDTO;
import com.pratham.Model.Permission;
import com.pratham.Model.Supiler;
import com.pratham.Model.UploadType;
import com.pratham.Model.User;
import com.pratham.Repositpry.LoginRepository;
import com.pratham.Repositpry.PermissionRepository;
import com.pratham.Repositpry.SupilerRepository;
import com.pratham.Repositpry.UploadTypeRepository;
import com.pratham.Utills.Utills;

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
	private UtillsConstraints utillsConstraints;
	@Autowired
	private PermissionRepository permissionRepository;
	
	@Autowired
	private UploadTypeRepository uploadTypeRepository;
	
	
	@Autowired
	private	RestTemplate rest;
	@Transactional
	public ApiResponse  CreateUser(User user) {
		ApiResponse apiResponse=new ApiResponse();
		Map<String,Object> responseData=new HashMap<String,Object>();
		 if(user!=null) {
			if(user.getVendorid()!=null) {
			user.setToken(Utills.generateToken());
			User usersave=userRepository.save(user);
			if(usersave.getRole().equals("Admin")) {
				List<UploadType> list=uploadTypeRepository.findAll();
				List<Long> uploadId=list.stream().map((p)->p.getId()).toList();
				Permission p=new Permission();
				p.setUserId(usersave.getId());
				String uploadIds = list.stream()
				        .map(p5 -> String.valueOf(p5.getId()))
				        .collect(Collectors.joining(","));

				p.setUploadTypeId(uploadIds);
				permissionRepository.save(p);
			}
			
			 responseData.put("data", usersave);
			apiResponse.setData(responseData);
			apiResponse.setMessage(STATUS_PASS_MESSAGE);
			apiResponse.setStatus(STATUS_PASS);
			}
		}else {
			apiResponse.setMessage(STATUS_FAIL_MESSAGE);
			apiResponse.setStatus(STATUS_FAIL);
		}
				return apiResponse;
		
		
	}
	@SuppressWarnings("null")
	public Permission validatePermission(Long id,Permission permission){
		Permission p2=null;
		List<String> uploadId=new ArrayList<String>();
		String[] list = new String[0]; // default empty

		p2=permissionRepository.findByUserId(id);
		if(p2!=null) {
			System.out.print("list"+ p2.getUploadTypeId().isBlank());
			String uploadTypeId1 = p2.getUploadTypeId();
			
			if (uploadTypeId1 != null && !uploadTypeId1.isBlank()) {
			    list = Arrays.stream(uploadTypeId1.split(","))
			                 .map(String::trim)
			                 .filter(s -> !s.isEmpty())
			                 .toArray(String[]::new);
			}else {
				uploadId.add(permission.getUploadTypeId());
			}
			if(list.length>0) {
				for(String s:list) {
					uploadId.add(s);
				}
				List<String> existing=uploadId.stream().filter((v)->v.equals(permission.getId().toString())).toList();
				String permIdStr = permission.getId().toString();

				// toggle
				if (uploadId.contains(permIdStr)) {
				    uploadId.remove(permIdStr); // remove if exists
				} else {
				    uploadId.add(permIdStr); // add if not exists
				}
				String uploadTypeId = uploadId.stream()
                        .filter(Objects::nonNull)
                        .collect(Collectors.joining(","));
				p2.setUploadTypeId(uploadTypeId);
				permissionRepository.save(p2);
					
			}else {
				uploadId.add(permission.getId().toString());
				String uploadTypeId = uploadId.stream()
                        .filter(Objects::nonNull)
                        .collect(Collectors.joining(","));
				p2.setUploadTypeId(uploadTypeId);
				permissionRepository.save(p2);
				System.out.println("Not Existed");
			}
			
		}else {
			p2=new Permission();
			String uploadTypeId = String.join(",", permission.getId().toString());
			p2.setUserId(id);
			p2.setUploadTypeId(uploadTypeId);
			uploadId.add(uploadTypeId);
			System.out.println("Not User");
			permissionRepository.save(p2);
		}
		List<Long> longList = uploadId.stream()
                .filter(Objects::nonNull)
                .filter(s -> !s.isBlank())
                .map(Long::valueOf)
                .collect(Collectors.toList());
		p2.setPermission(	uploadTypeRepository.getByList(longList));
		return p2;
	}
	public List<User> getAllUser(){
		ApiResponse apiResponse=new ApiResponse();
		Map<String,Object> data=new HashMap<String,Object>();
		List<User> userlist=(List<User>) userRepository.findAll();
		userlist.forEach((p)->{
			p.setSupiler(getSupillerByUserId(p.getId()).join());
		});
		return userlist;
	}
	
	public List<User> getUserList(String userid){
		return userRepository.findByUserId(userid);
	}
	

	private CompletableFuture<UserDTO> getAllUserListById(Long id){
		return utillsConstraints.getUserById(id);
	}
	private CompletableFuture<List<SupilerDTO>> getSupillerByUserId(Long id){
		return utillsConstraints.getSupillerByUserId(id);
	}
	public ApiResponse findByMobile(String mobile) {
		ApiResponse apiResponse=new ApiResponse();
		Map<String,Object> data=new HashMap<String,Object>();
		
		Optional<User> user=userRepository.findByMobile(mobile);
		if(user.isPresent()) {
			User user1=user.get();
			user1.setLastLogin(LocalDateTime.now());
			user1.setSupiler(getSupillerByUserId(user1.getId()).join());
			
			userRepository.save(user1);
			data.put("login", user1);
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
		    user1.setToken(Utills.generateToken());
			
			 userRepository.save(user1);
			 user1.setSupiler(getSupillerByUserId(user1.getId()).join());
					
			SmsResponse sms;
			sms = getOTP(user1.getMobile());
			data.put("login", user.get());
			apiResponse.setData(data);
			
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
	    String url = "https://2factor.in/API/V1/58b2ebbc-e6b5-11ef-8b17-0200cd936042/SMS/+91"
	                 + mobile + "/AUTOGEN2/OTP1";

	    SmsResponse sms = null; // ✅ initialize

	    try {
	        // Get raw response as String (since API returns octet-stream header)
	        ResponseEntity<String> response = rest.getForEntity(url, String.class);

	        // Map JSON -> SmsResponse
	        ObjectMapper mapper = new ObjectMapper();
	        sms = mapper.readValue(response.getBody(), SmsResponse.class);

	        System.out.println("OTP Response: " + sms);
	    } catch (Exception e) {
	        System.out.println("Error while fetching OTP: " + e.getMessage());
	        e.printStackTrace();
	    }

	    return sms; // ✅ always safe, even if null
	}


	
	public User getbyuser(Long id) {
		
		Optional<User> u=userRepository.findById(id);
		if(u.isPresent()) {
			User u1=u.get();
			u1.setSupiler(getSupillerByUserId(u1.getId()).join());
			getPermissionList(u1);
			return u1;
		}else {
			return null;
		}
		
	}
	public void getPermissionList(User userId) {
		Permission per=   permissionRepository.findByUserId(userId.getId());
		if(per!=null) {
		List<Long> list = Stream.of(per.getUploadTypeId().split(","))
		        .map(Long::parseLong)
		        .toList();
		List<UploadType> uploadtype=uploadTypeRepository.getByList(list);
		List<UploadType> permissionData=new ArrayList<>();
		if(list.size()!=0) {
			list.forEach((p)->{
				Optional<UploadType> permission=uploadTypeRepository.findById(p);
				if(permission.isPresent()) {
					permissionData.add(permission.get());
				}
			});
		}
		
		userId.setPermission(permissionData);
		System.out.println("per"+permissionData.size());
		}
	}
	public List<User> getIdByVendor(String vendorid){
		List<User> user=userRepository.findByVendorid(vendorid);
		
		return user;
	}
	public Optional<User> getbyAdharCard(String adharcard) {
	
		return userRepository.findByAdharCard(adharcard);
		
	}
	public Optional<User> getbyRegisterTypeValue(String registertypevalue) {
		
		return 	userRepository.findByregistertypevalue(registertypevalue);
		
	}
	
}
