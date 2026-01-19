package com.pratham.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pratham.Model.UploadType;
import com.pratham.Repositpry.UploadTypeRepository;

@Service
public class UploadTypeServiceImp  implements UploadTypeService{

	@Autowired 
	UploadTypeRepository uploadTypeRepository;
	
	@Override
	public UploadType create(UploadType type) {
		return uploadTypeRepository.save(type);
	}

	@Override
	public List<UploadType> list() {
		return uploadTypeRepository.findAll();
	}

	@Override
	public Optional<UploadType> getById(Long id) {
		return uploadTypeRepository.findById(id);
	}

}
