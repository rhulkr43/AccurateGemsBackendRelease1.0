package com.pratham.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.pratham.Repositpry.CategoryRepository;
import com.pratham.UtillsConstraints;
import com.pratham.ApiResponse.ApiResponse;
import com.pratham.DTO.SupilerDTOList;
import com.pratham.Model.Category;
import com.pratham.Model.Product;
import com.pratham.Model.Supiler;
import com.pratham.Model.User;
import com.pratham.Repositpry.LoginRepository;
import com.pratham.Repositpry.SupilerRepository;

@Service
public class SuplierService {
	
	@Autowired
	private SupilerRepository  supilerRepository;
	@Autowired
	private LoginRepository userRepository;

	@Autowired
	private UtillsConstraints utillsConstraints;
	@Autowired
	private CategoryRepository categoryRepository;
	
	public List<Supiler> getAllData(){
		return supilerRepository.findAll();
	}
	
	public Supiler createOrUpdate(Supiler supiler) {
		Optional<User> userValidate=userRepository.findById(supiler.getSupiler_id());
		if(userValidate.isPresent()) {
			User u=userValidate.get();
			supiler.setTransferfrom(u.getRole());
		}
		Optional<User> userValidate1=userRepository.findById(supiler.getUser_id());
		if(userValidate1.isPresent()) {
			User u1=userValidate1.get();
			supiler.setTransferto(u1.getRole());
		}

		return supilerRepository.save(supiler);
	}
	public boolean validation(Supiler supiler) {
		List<Supiler> validation=supilerRepository.findMappingBysupilerProductValidation(supiler.getSupiler_id(), supiler.getUser_id(), supiler.getProduct_name());
		System.out.println(validation.size());
		if(validation.size()>0) {
			return true;
		}else {
			return false;
		}
				
	}
	public ApiResponse getProductBySupiler(long supilerId){
		ApiResponse api=new ApiResponse();
		List<Long> userId=new ArrayList<Long>();
		Map<String,Object> data=new HashMap<String,Object>();
		List<User> userList = userRepository.findAll();
		System.out.println("list/supiler"+userList.size());
		List<Supiler> supillerList=supilerRepository.findMappingBysupilerId(supilerId);
		supillerList.forEach((u)->{
			userId.add(u.getUser_id());
			Optional<User> user=userRepository.findById(u.getUser_id());
			if(user.isPresent()) {
				u.setUser(user.get());
				
			}
			});
		List<User> filteredList = userList.stream()
			    .filter(u -> u.getVendorid().equals(String.valueOf(supilerId)))
			    .collect(Collectors.toList());
		filteredList.forEach((d)->{
			Supiler s=new Supiler();
			s.setActive(false);
			s.setUser(d);
			s.setUser_id(d.getId());
			supillerList.add(s);
			
		});
		
		List<User> filter = userList.stream()
			    .filter(p -> !"Super Admin".equals(p.getRole()) && !p.getId().equals(supilerId))
			    .collect(Collectors.toList());

		data.put("filter", filter);
		data.put("supiller", supillerList);
		data.put("vendor", filteredList);
		api.setData(data);
		api.setMessage("Found");
		api.setStatus(true);
		return api;
	}
	public List<User> getBynotUseruserId(long userId){
		
		List<User> user=userRepository.findProductAccessUser(userId);
		
		return user;
	}
	
	public List<SupilerDTOList> getProductByUserId(Long userId) {
	    // Fetch all Supiler mappings for the user
	    List<Supiler> supillerList = supilerRepository.findMappingByUserId(userId);

	    // Collect all unique supiler IDs to fetch supiler details at once
	    Set<Long> supilerIds = supillerList.stream()
	            .map(Supiler::getSupiler_id)
	            .collect(Collectors.toSet());

	    Map<Long, User> supilerMap = userRepository.findAllById(supilerIds).stream()
	            .collect(Collectors.toMap(User::getId, Function.identity()));

	    // Group products by supiler_id
	    Map<Long, List<String>> productsBySupiler = supillerList.stream()
	            .filter(Supiler::isActive) // only active supilers
	            .collect(Collectors.groupingBy(
	                    Supiler::getSupiler_id,
	                    Collectors.mapping(Supiler::getProduct_name, Collectors.toList())
	            ));

	    // Build the result list
	    List<SupilerDTOList> result = new ArrayList<>();
	    for (Map.Entry<Long, List<String>> entry : productsBySupiler.entrySet()) {
	        Long supilerId = entry.getKey();
	        List<String> productNames = entry.getValue();
	        User supiler = supilerMap.get(supilerId);
	        
	        SupilerDTOList dto = new SupilerDTOList();
	        dto.setSupilerId(supilerId);
	        dto.setSupilerName(supiler != null ? supiler.getFullname() : null);
	        dto.setProductNames(productNames);
	        dto.setSupiler(supiler);
	        result.add(dto);
	    }

	    return result;
	}

	public List<User> getProductByUserIduserIdSupiler(long userId){
	
		List<Supiler> supillerList=supilerRepository.findMappingByUserId(userId);
		Set<Long> supilerId=new HashSet<Long>();
		supillerList.forEach((v)->{
			supilerId.add(v.getSupiler_id());
		});
		List<User> userList=new ArrayList<User>();
		supilerId.forEach((s)->{
			Optional<User> user=userRepository.findById(s);
			if(user.isPresent()) {
				userList.add(user.get());
			}
			
		});
		
		return userList;
	}
	public List<Supiler> findMappingBysupilerIdForDisabled(long userId){
		List<Supiler> supillerList=supilerRepository.findMappingBysupilerIdForDisabled(userId);
		supillerList.forEach((u)->{
			//u.setUser(utillsConstraints.getUserById(u.getUser_id()).join());
			Optional<User> user=userRepository.findById(u.getUser_id());
			if(user.isPresent()) {
				u.setUser(user.get());
			}
			
		});
		return supillerList;
		
	}
	public Optional<Supiler> getSupilerById(long id) {
		return supilerRepository.findById(id);
	}
	
	public List<Supiler> getByuserIdAndSupillerUpdate12(long userId,long supiller){
		List<Category> list=categoryRepository.findAll();
		list.forEach((p)->{
			System.out.println(p.getCatName());
			Optional<Supiler> sup=supilerRepository.findMappingBysupilerProductValidation1(supiller,userId,p.getCatName());
		if(!sup.isPresent()) {
			Supiler s=new Supiler(); 
			s.setActive(true);
			s.setCreateddate(LocalDateTime.now());
			s.setProduct_name(p.getCatName());
			s.setSupiler_id(supiller);
			s.setUser_id(userId);
			s.setTransferfrom("User");
			supilerRepository.save(s);
		}
		});
		List<Supiler> supillerList=supilerRepository.findMappingByUserIdAndSupiller(userId, supiller);
		 return supillerList;
	}
	public List<Supiler> getProductByUserIdSupiller(long userId,long supiller){
	
		
		List<Supiler> supillerList=supilerRepository.findMappingByUserIdAndSupiller(userId, supiller);
		supillerList.forEach((u)->{
			Optional<User> user=userRepository.findById(u.getUser_id());
			if(user.isPresent()) {
				u.setUser(user.get());
			}
			
		});
		return  supillerList;

	}
	
//	public List<Product> getAllProductByUserId(Long id){
//		
//	}
public ApiResponse getAllAdminMapping(Long userId){
	ApiResponse apiResponse=new ApiResponse();
	Map<String,Object> data=new HashMap<String,Object>();
	List<Supiler> list = supilerRepository.findMappingByUserId(userId);

	Map<Long, List<String>> grouped = list.stream()
	        .filter(Supiler::isActive) // only keep active suppliers
	        .collect(Collectors.groupingBy(
	                Supiler::getSupiler_id,                     // group by supplier id
	                Collectors.mapping(
	                        Supiler::getProduct_name,           // collect product names
	                        Collectors.toList()
	                )
	        ));

data.put("productAccess", grouped);
apiResponse.setData(data);
	return apiResponse;
}
}
