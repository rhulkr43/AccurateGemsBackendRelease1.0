package com.pratham.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pratham.Model.UploadType;
import com.pratham.Service.UploadTypeService;

@RestController
@RequestMapping("/api/UploadType")
public class UploadTypeController {
	
	
	@Autowired
	private UploadTypeService uploadTypeService;
	
	@PostMapping("/create")
	public UploadType create(@RequestBody UploadType uploadType)
	{
		return uploadTypeService.create(uploadType);
	}
	
  @GetMapping("/list")
  public List<UploadType> getAllList(){
	  return uploadTypeService.list();
  }
  
  @GetMapping("/list/{id}")
  public ResponseEntity<UploadType> getAllById(@PathVariable Long id) {
      return uploadTypeService.getById(id)
              .map(ResponseEntity::ok)
              .orElse(ResponseEntity.notFound().build());
  }
	
  
	
	
	

}
