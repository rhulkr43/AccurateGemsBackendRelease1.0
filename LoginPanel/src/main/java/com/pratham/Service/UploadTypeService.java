package com.pratham.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.pratham.Model.UploadType;

@Service
public interface UploadTypeService {
	
	
	UploadType create(UploadType type);
	List<UploadType> list();
	Optional<UploadType> getById(Long id);

}
