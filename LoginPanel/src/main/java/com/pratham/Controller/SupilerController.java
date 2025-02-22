package com.pratham.Controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pratham.ApiResponse.ApiResponse;
import com.pratham.Bean.BulkDTO;
import com.pratham.Model.Supiler;
import com.pratham.Service.SuplierService;

@RestController
@CrossOrigin(origins = "http://localhost:9000")
@RequestMapping("/api/supiler")
public class SupilerController {

	@Autowired
	private SuplierService supilerService;
	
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
public List<Supiler> getBySupilerId(@PathVariable("supilerId") long  supilerId) {
	
	return supilerService.getProductBySupiler(supilerId);
	
}
@GetMapping("/list/userId/{userId}")
public List<Supiler> getByuserId(@PathVariable("userId") long  userId) {
	
	return supilerService.getProductByUserId(userId);
	
}
@GetMapping("/list/userId/supiller/{userId}/{supiller}")
public List<Supiler> getByuserIdAndSupiller(@PathVariable("userId") long  userId,@PathVariable("supiller") long  supiller)
{
	return supilerService.getProductByUserIdSupiller(userId,supiller);
	
}

}
