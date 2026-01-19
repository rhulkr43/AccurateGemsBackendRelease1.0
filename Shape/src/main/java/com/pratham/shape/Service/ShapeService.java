package com.pratham.shape.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.pratham.shape.Model.Shape;
import com.pratham.shape.Repository.ShapeRepository;
import com.pratham.shape.Utills.ImageUtility;

@Service
public class ShapeService {
	
	@Autowired
	private ShapeRepository shapeRepository;
	
	public Shape createShape(Shape shape) throws IOException{
				Optional<Shape> shapeFind=shapeRepository.findById(shape.getId());
				if(shapeFind.isPresent()) {
					Shape s=shapeFind.get();
					s.setName(shape.getName());
					s.setPimage(shape.getPimage());
					s.setType(shape.getType());
					return shapeRepository.save(s);
				}else {
					return shapeRepository.save(shape);
				}
			
	}
	
	public List<Shape> getShape(){
		List<Shape> s2=shapeRepository.findAll();
		
		return s2;
	}
	public Shape getShapeById(Long id){
		Optional<Shape> s2=shapeRepository.findById(id);
		if(s2.isPresent()) {
			return s2.get();
		}else {
			return null;
		}
		
	}

}
