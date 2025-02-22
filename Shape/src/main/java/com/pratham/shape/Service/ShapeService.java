package com.pratham.shape.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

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
	
		return shapeRepository.save(shape);
		
	}
	
	public List<Shape> getShape(){
		List<Shape> s2=shapeRepository.findAll();
		
		return s2;
	}

}
