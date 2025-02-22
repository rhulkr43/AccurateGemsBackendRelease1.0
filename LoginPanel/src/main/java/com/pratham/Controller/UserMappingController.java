package com.pratham.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.pratham.ApiResponse.ApiResponse;
import com.pratham.Model.UserVendorMapping;
import com.pratham.Service.UserVendorMappingService;

@RestController
@CrossOrigin(origins = "http://localhost:9000")
@RequestMapping("/api/users/mapping")
public class UserMappingController {
	
	@Autowired
	private UserVendorMappingService userVendorMappingService;
	
	@GetMapping(value="/all")
	public ApiResponse getAllMapping() {
		return userVendorMappingService.getAllAccessMapping();
	}
	@GetMapping(value="/vendorId/{vendorId}")
	public ApiResponse getAllMappingvendorId(@PathVariable("vendorId") long vendorId) {
		return userVendorMappingService.getAllAccessbyVendorId(vendorId);
	}
	@GetMapping(value="/UserId/{userId}")
	public ApiResponse getAllMappinguserId(@PathVariable("userId") long userId) {
		return userVendorMappingService.getAllAccessbyUserId(userId);
	}
	@PostMapping(value="/CreateorUpdate")
	public ApiResponse CreateOrUpdate(@RequestBody  UserVendorMapping userVendorMapping)
	{
		return userVendorMappingService.createUserMapping(userVendorMapping);
	}
}
