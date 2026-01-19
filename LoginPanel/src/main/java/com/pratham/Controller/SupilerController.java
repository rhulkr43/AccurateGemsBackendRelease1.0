package com.pratham.Controller;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pratham.UtillsConstraints;
import com.pratham.ApiResponse.ApiResponse;
import com.pratham.Bean.BulkDTO;
import com.pratham.DTO.CategoryDTO;
import com.pratham.DTO.ProductDTO;
import com.pratham.DTO.SupilerDTOList;
import com.pratham.DTO.UserDTO;
import com.pratham.Model.Product;
import com.pratham.Model.Supiler;
import com.pratham.Model.User;
import com.pratham.Repositpry.SupilerRepository;
import com.pratham.Service.SuplierService;

@RestController
@CrossOrigin(origins = "http://localhost:9000")
@RequestMapping("/api/supiler")
public class SupilerController {

	@Autowired
	private SuplierService supilerService;
	@Autowired
	private SupilerRepository supilerRepository;
	@Autowired
	private UtillsConstraints utillsConstraints;
	
	@GetMapping("/validateAdminProduct/{adminId}")
	public List<ProductDTO> getValidateProduct(@PathVariable("adminId") Long adminId){
		return utillsConstraints.getProductById(adminId);
		
	}
	
	
	@PostMapping("/createUpdate/{adminUserId}/{userId}")
	public ApiResponse createUpdate(@PathVariable("adminUserId") Long adminUserId,@PathVariable("userId") Long userId) {
		System.out.println("adminUserId"+adminUserId+"userId"+userId);
		ApiResponse apiResponse=new ApiResponse();
		Map<String,Object> data=new HashMap<String,Object>();
		List<Supiler> newList=new ArrayList<>();
		List<ProductDTO> productValidate=utillsConstraints.getProductById(adminUserId);
		List<Supiler> list=new ArrayList<>();
		List<CategoryDTO> category=utillsConstraints.getCategory();
		if(adminUserId!=userId) {
			if(productValidate.size()>0) {
				category.stream().filter((s)->s.getStatus().equals("1")).collect(Collectors.toList());
				category.forEach((v)->{
					Optional<Supiler> supilerExisting=supilerRepository.findValidateSupiller(adminUserId, userId,v.getCatName());
					if(!supilerExisting.isPresent()) {
						UserDTO adminUser=utillsConstraints.getUserDTOById(adminUserId);
						UserDTO User=utillsConstraints.getUserDTOById(userId);
						
						Supiler s=new Supiler();
						s.setActive(true);
						s.setCreateddate(LocalDateTime.now());
						s.setProduct_name(v.getCatName());
						s.setSupiler_name(adminUser.getFullname());
						
						s.setUser_id(userId);
						s.setUsername(User.getFullname());
						s.setUserName(User.getFullname());
						s.setTransferfrom(adminUser.getRole());
						s.setTransferto(User.getRole());
						s.setSupiler_id(adminUserId);
						s.setUserCode(adminUserId+""+userId);
						supilerRepository.save(s);
						list.add(s);
					}else {
						list.add(supilerExisting.get());
					}
				});
				data.put("supiller", list);
				apiResponse.setData(data);
				apiResponse.setMessage(" Product Found"+list.size());
				apiResponse.setStatus(true);
			}
			else {
				data.put("category", category);
				apiResponse.setData(data);
				
				apiResponse.setMessage("No Product Found");
				apiResponse.setStatus(false);
			}
		}
	else {
			data.put("category", category);
			apiResponse.setData(data);
			
			apiResponse.setMessage("No Product Found");
			apiResponse.setStatus(false);
		}
		
		
		return apiResponse;
	}
	
@PostMapping("/createorUpdate")
public ApiResponse createSupiler(@RequestBody BulkDTO supilerList) {
	List<Supiler> supiler=supilerList.supiler;
	ApiResponse apiResponse=new ApiResponse();
	Map<String,Object> data=new HashMap<String,Object>();
	List<Supiler> newList=new ArrayList<>();
	
	if(supiler.size()>0) {
		
		supiler.forEach((s)->{
			boolean status=supilerService.validation(s);
			if(!status) {
				Supiler s11=supilerService.createOrUpdate(s);
				newList.add(s11);
			}
		 });
	}
	data.put("supiler", newList);
	apiResponse.setData(data);
	apiResponse.setMessage("Sucess");
	apiResponse.setStatus(true);
	return apiResponse;
}
@PostMapping("/statusChanges/{id}")
public Supiler statusChanges(@PathVariable("id") long id) {
	Supiler s=new Supiler();
	Optional<Supiler> supiler=supilerService.getSupilerById(id);
	if(supiler.isPresent()) {
		s=supiler.get();
		if(s.isActive()) {
			s.setActive(false);
		}else {
			s.setActive(true);
		}
	}
	
	return supilerService.createOrUpdate(s);
}
@PostMapping("/statusChangesAll/{SupilerId}/{userId}")
public ApiResponse statusChangesAll(@PathVariable("SupilerId") long SupilerId,@PathVariable("userId") long userId) {
ApiResponse apiResponse=new ApiResponse();
System.out.println("=="+SupilerId+"==="+userId);
	List<Supiler> supiler=supilerService.getProductByUserIdSupiller(SupilerId,userId);
	List<Supiler> supiler1=new ArrayList<>();
	Map<String,Object> data=new HashMap<String,Object>();
	if(supiler.size()>0) {
		supiler.forEach((s1)->{
			Supiler sup1=new Supiler();
			Optional<Supiler> supilerbydid=supilerService.getSupilerById(s1.getId());
			if(supilerbydid.isPresent()) {
				Supiler sup=supilerbydid.get();
				 if(sup.isActive()) {
						sup.setActive(false);
					}else {
						sup.setActive(true);
					}
					sup1= supilerService.createOrUpdate(sup);
					supiler1.add(sup1);
				}
			});
		
		data.put("list", supiler1);
		apiResponse.setData(data);
		apiResponse.setMessage("Success");
		apiResponse.setStatus(true);
	}
	return apiResponse;
}
@GetMapping("/list/supiler/{supilerId}")
public ApiResponse getBySupilerId(@PathVariable("supilerId") long  supilerId) {
	
	return supilerService.getProductBySupiler(supilerId);
	
}
@GetMapping("/list/userId/{userId}")
public List<SupilerDTOList> getByuserId(@PathVariable("userId") long  userId) {
	
	return supilerService.getProductByUserId(userId);
	
}
@GetMapping("/filterlist/userIdSupiler/{userId}")
public List<User> userIdSupiler(@PathVariable("userId") long  userId) {
	
	return supilerService.getProductByUserIduserIdSupiler(userId);
	
}
@GetMapping("/Supilerlist/userId/{userId}")
public ApiResponse Supilerlist(@PathVariable("userId") long  userId) {
	
	return supilerService.getAllAdminMapping(userId);
	
}
@GetMapping("/list/notUser/{userId}")
public List<User> getBynotUseruserId(@PathVariable("userId") long  userId) {
	
	return supilerService.getBynotUseruserId(userId);
	
}
@GetMapping("/list/userId/supiller/{userId}/{supiller}")
public List<Supiler> getByuserIdAndSupiller(@PathVariable("userId") long  userId,@PathVariable("supiller") long  supiller)
{
	return supilerService.getProductByUserIdSupiller(userId,supiller);
	
}
@PostMapping("/list/userId/supiller/{userId}/{supiller}")
public List<Supiler> getByuserIdAndSupillerUpdate(@PathVariable("userId") long  userId,@PathVariable("supiller") long  supiller)
{
	return supilerService.getByuserIdAndSupillerUpdate12(userId,supiller);
	
}

//@GetMapping("/user/productList/{id}")
//public List<Product> getAllUserProduct(@PathVariable("id") Long id){
//	
//	return supilerService.getAllProductByUserId(id);
//	
//}

}
