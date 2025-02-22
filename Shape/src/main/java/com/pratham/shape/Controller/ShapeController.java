package com.pratham.shape.Controller;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.List;

import javax.imageio.ImageIO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.pratham.shape.Model.FileResponse;
import com.pratham.shape.Model.Shape;
import com.pratham.shape.Service.FileService;
import com.pratham.shape.Service.ShapeService;
import com.pratham.shape.Utills.ImageUtility;


@RestController
@RequestMapping("/api/shape")
public class ShapeController {
	
	@Autowired
	private ShapeService  shapeService;
	
	
	private static final String UPLOAD_DIR = "/uploads/";
	
	@GetMapping("/list")
	public ResponseEntity<List<Shape>> getAllCategory(){
	try {
		List<Shape> shape=shapeService.getShape();
		return new ResponseEntity<>(shape,HttpStatus.OK);
	}catch(Exception e) {
		return new ResponseEntity<>(null,HttpStatus.INTERNAL_SERVER_ERROR);
	}
	}
	


	@PostMapping("/upload")
	public ResponseEntity<Shape> fileUpload(@RequestParam("image") MultipartFile image,@RequestParam("name") String name)
	{
		
		try {
			Shape s=new Shape();
			BufferedImage originalImage = ImageIO.read(image.getInputStream());

	        // Step 2: Convert the image to WebP format
	        ByteArrayOutputStream webpOutputStream = new ByteArrayOutputStream();
	        ImageUtility.convertToWebP(originalImage, webpOutputStream);

	        // Step 3: Get the byte array of the WebP image
	        byte[] webpBytes = webpOutputStream.toByteArray();

	        // Step 4: Store or handle the byte array (webpBytes) here
	        // For this example, we simply write it to a file for demonstration
	        String imageName =ImageUtility.generateRandomImageName(".webp");
	        File outputFile = new File("uploads/"+imageName);
	        org.apache.commons.io.FileUtils.writeByteArrayToFile(outputFile, webpBytes);
			s.setName(name);
			s.setPimage(outputFile.getPath());
			s.setType(".webp");
			shapeService.createShape(s);
			return new ResponseEntity<Shape>(s,HttpStatus.OK);
		}catch(Exception e) {
			e.printStackTrace();
		}
	
		return new ResponseEntity<>(null,HttpStatus.OK);
	}
	
	
}
