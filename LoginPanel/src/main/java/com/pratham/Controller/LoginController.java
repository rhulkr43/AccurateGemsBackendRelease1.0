package com.pratham.Controller;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;

import javax.imageio.ImageIO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.pratham.UtillsConstraints;
import com.pratham.ApiResponse.ApiResponse;
import com.pratham.Model.Permission;
import com.pratham.Model.Supiler;
import com.pratham.Model.User;
import com.pratham.Repositpry.LoginRepository;
import com.pratham.Service.UserService;
import com.pratham.Service.*;

@RestController
@RequestMapping("/api/users")
public class LoginController {
	
	@Autowired
	private UserService userService;
	@Autowired
	private LoginRepository userRepository;
	

	
  @PostMapping(value="saveUser")
	public ApiResponse  SaveUser(@RequestBody User user){
	  Optional<User> user1=userRepository.findByMobile(user.getMobile());
	  ApiResponse apiResponse=new ApiResponse();
	  if(user1.isPresent()) {
		  User v=user1.get();
		  apiResponse.setMessage("User Already Existing");
		  apiResponse.setStatus(false);
		  return apiResponse;
	  }
	  else {
		  Optional<User> adharcard=userRepository.findByAdharCard(user.getAdharCardPencard());
		  if(adharcard.isPresent()) {
		 	  apiResponse.setStatus(false);
			  apiResponse.setMessage("Adhar Card Already Exising");
			  return apiResponse;
		  }
		  Optional<User> registraionValue=userRepository.findByregistertypevalue(user.getRegisterTypeValue());
		  if(registraionValue.isPresent()) {
		 	  apiResponse.setStatus(false);
			  apiResponse.setMessage(user.getRegisterType() + " Already Exising");
			  return apiResponse;
		  }
		  apiResponse=userService.CreateUser(user);
		  apiResponse.setMessage("User Created Sucessfully");
		  apiResponse.setStatus(true);
		  return apiResponse;
	  }
	 
  }
	
  @PostMapping(value="update")
	public ApiResponse  updateUser(@RequestBody User user){
	 return userService.CreateUser(user);
  }
  @PostMapping(value = "uploadprofilepic")
  public ResponseEntity<User> updateUser(
          @RequestParam("file") MultipartFile file,
          @RequestParam("id") long id) {
     User userexisting = null;
      try {
          User u = new User();

          // Convert image to WebP
          BufferedImage originalImage = ImageIO.read(file.getInputStream());
          ByteArrayOutputStream webpOutputStream = new ByteArrayOutputStream();
          ImageUtility.convertToWebP(originalImage, webpOutputStream);
          byte[] webpBytes = webpOutputStream.toByteArray();

          // Prepare uploads folder
          String imageName = generateRandomImageName(".webp");
          File uploadDir = new File("./uploads/profiler");
          if (!uploadDir.exists()) uploadDir.mkdirs();

          File outputFile = new File(uploadDir, imageName);
          org.apache.commons.io.FileUtils.writeByteArrayToFile(outputFile, webpBytes);

          // Save to DB
          userexisting = userService.getbyuser(id);
         
              userexisting.setProfilepic("uploads/profiler/"+imageName);
              userService.CreateUser(u);
        

          return new ResponseEntity<>(userexisting, HttpStatus.CREATED);

      } catch (Exception e) {
          e.printStackTrace();
          return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
      }
  }


	@GetMapping("list")
	public ResponseEntity<List<User>> getAllData(){
		List<User> users=userService.getAllUser();
	 return new ResponseEntity<>(users, HttpStatus.OK);
		
	}
	@GetMapping("listById/{id}")
	public ResponseEntity<User> getByIdData(@PathVariable("id") long id){
		User users=userService.getbyuser(id);
			
			 return new ResponseEntity<>(users, HttpStatus.OK);
		
		
	}
	@PutMapping("updatePermission/{userId}")
	public ResponseEntity<Permission> updatePermission(@PathVariable("userId") Long userId,@RequestBody Permission permission){
		 return new ResponseEntity<>(userService.validatePermission(userId, permission), HttpStatus.OK);
			
		
	}
	@GetMapping("listByadharcard/{adharcard}")
	public ApiResponse getByadharcardData(@PathVariable("adharcard") String adharcard){
		ApiResponse apiResponse=new ApiResponse();
		Map<String,Object> data=new HashMap<String,Object>();
		Optional<User> users=userService.getbyAdharCard(adharcard);
		if(users.isPresent()) {
			data.put("user", users.get());
			apiResponse.setMessage("Data Already parsent");
			apiResponse.setData(data);
			apiResponse.setStatus(true);
		}else {
			apiResponse.setStatus(false);
			apiResponse.setMessage("Not Found");
		}
	 return apiResponse;
		
	}
	@GetMapping("listBygstnumber/{gstnumber}")
	public ApiResponse getBygstnumberData(@PathVariable("gstnumber") String gstnumber){
		ApiResponse apiResponse=new ApiResponse();
		Map<String,Object> data=new HashMap<String,Object>();
		Optional<User> users=userService.getbyRegisterTypeValue(gstnumber);
		if(users.isPresent()) {
			data.put("user", users.get());
			apiResponse.setMessage("Data Already parsent");
			apiResponse.setData(data);
			apiResponse.setStatus(true);
		}else {
			apiResponse.setStatus(false);
			apiResponse.setMessage("Not Found");
		}
	 return apiResponse;
		
	}
	@GetMapping("listdata/{id}/{role}")
	public ResponseEntity<List<User>> getUserListData(@PathVariable("id") String userId,@PathVariable("role") String role){
		try {
			
			List<User> userList=new ArrayList<User>();
			
		 List<User> users = userService.getUserList(userId);
		 if(users.size()>0) {
			 for(User u:users) {
				 if(u.getRole().equals("3")) {
					 userList.add(u);
				 }
				 if(u.getRole().equals("2")) {
					 userList.add(u);
				 }
			 }
			 return new ResponseEntity<>(userList, HttpStatus.OK);
		 }
		return new ResponseEntity<>(users, HttpStatus.OK);
	    	}catch(Exception e) {
	    			return new ResponseEntity<>(null,HttpStatus.INTERNAL_SERVER_ERROR);
	    	}
		
	}
	  public static String generateRandomImageName(String extension) {
	        Random random = new Random();
	        int randomNumber = random.nextInt(1000000); // Generate a random number
	        return "image_" + randomNumber + extension; // Construct the image name
	    }
	
	@GetMapping("list/{mobile}")
	public ApiResponse getByMobile(@PathVariable("mobile") String mobile){
		return userService.findByMobile(mobile);
		
	}
	@GetMapping("list/OTP/{mobile}")
	public ApiResponse getByMobileOTP(@PathVariable("mobile") String mobile){
		return userService.findByMobileOTP(mobile);
		
	}
	@GetMapping("vendorId/{id}")
	public ResponseEntity<List<User>> getByVendor(@PathVariable("id") String id){
		try {
			
		 List<User> users = userService.getIdByVendor(id);
		 if(users.size()>0) {
			 return new ResponseEntity<>(users, HttpStatus.OK);
		 }else {
			 
		 }return new ResponseEntity<>(users, HttpStatus.NOT_FOUND);
		
	    	}catch(Exception e) {
	    			return new ResponseEntity<>(null,HttpStatus.INTERNAL_SERVER_ERROR);
	    	}
		
	}
	
	@PostMapping("/uploadImage")
	public String uploadImage(@RequestParam("file") MultipartFile file,Long id) {
		String status="false";
		Optional<User> user=userRepository.findById(id);
		if(user.isPresent()) {
			User u=user.get();
			  try {
				BufferedImage originalImage = ImageIO.read(file.getInputStream());
			    ByteArrayOutputStream webpOutputStream = new ByteArrayOutputStream();
		        ImageUtility.convertToWebP(originalImage, webpOutputStream);
		        byte[] webpBytes = webpOutputStream.toByteArray();
		     String imageName =generateRandomImageName(".webp","profile");
		     File outputFile = new File("uploads/products/"+imageName);
		        org.apache.commons.io.FileUtils.writeByteArrayToFile(outputFile, webpBytes);
		        u.setProfilepic(outputFile.getPath());
		        userRepository.save(u);
		    status="true";
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}else {
			 status="false";
				
		}
		return status;
	}
	
	 public static String generateRandomImageName(String extension,String imagetype) {
	        Random random = new Random();
	        int randomNumber = random.nextInt(1000000); // Generate a random number
	        return "image_"+imagetype+"_" + randomNumber + extension; // Construct the image name
	    }
	 @GetMapping("/validate/{token}")
	public ApiResponse ValidateTOken(@PathVariable("token") String token) {
		Optional<User> user1=userRepository.findByMobileToken(token);
		  ApiResponse apiResponse=new ApiResponse();
		  System.out.println("user1"+user1.isPresent());
		  Map<String,Object> obj=new HashMap<String,Object>();
		  if(user1.isPresent()) {
			  apiResponse.setMessage("Validate Token");
			  apiResponse.setStatus(true);
			  obj.put("user",user1.get());
			  apiResponse.setData(obj);
		  }
		  else {
			  apiResponse.setStatus(false);
			  apiResponse.setMessage("Token Not Validate");
				 
		  }
		 return apiResponse;
	}
	 
	 
}
