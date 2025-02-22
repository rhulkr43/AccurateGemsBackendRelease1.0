package com.pratham.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
	
	public List<Supiler> getAllData(){
		return supilerRepository.findAll();
	}
	
	public Supiler createOrUpdate(Supiler supiler) {

		return supilerRepository.save(supiler);
	}
	public boolean validation(Supiler supiler) {
		List<Supiler> validation=supilerRepository.findMappingBysupilerProductValidation(supiler.getSupiler_id(), supiler.getUser_id(), supiler.getProduct_name());
		if(validation.size()>0) {
			return true;
		}else {
			return false;
		}
				
	}
	public List<Supiler> getProductBySupiler(long supilerId){
		
		List<Supiler> supillerList=supilerRepository.findMappingBysupilerId(supilerId);
		supillerList.forEach((u)->{
			Optional<User> user=userRepository.findById(u.getUser_id());
			if(user.isPresent()) {
				User us=user.get();
				u.setUser(us);
			}
		});
		return supillerList;
	}
	public List<Supiler> getProductByUserId(long userId){
	
		List<Supiler> supillerList=supilerRepository.findMappingByUserId(userId);
		supillerList.forEach((u)->{
			Optional<User> user=userRepository.findById(u.getUser_id());
			if(user.isPresent()) {
				User us=user.get();
				u.setUser(us);
			}
		});
		return supillerList;
	}
	public List<Supiler> findMappingBysupilerIdForDisabled(long userId){
		List<Supiler> supillerList=supilerRepository.findMappingBysupilerIdForDisabled(userId);
		supillerList.forEach((u)->{
			Optional<User> user=userRepository.findById(u.getUser_id());
			if(user.isPresent()) {
				User us=user.get();
				u.setUser(us);
			}
		});
		return supillerList;
		
	}
	public Optional<Supiler> getSupilerById(long id) {
		return supilerRepository.findById(id);
	}
	public List<Supiler> getProductByUserIdSupiller(long userId,long supiller){
	
		List<Supiler> supillerList=supilerRepository.findMappingByUserIdAndSupiller(userId, supiller);
		supillerList.forEach((u)->{
			Optional<User> user=userRepository.findById(u.getUser_id());
			if(user.isPresent()) {
				User us=user.get();
				u.setUser(us);
			}
		});
		return  supillerList;

	}
	
	

}
