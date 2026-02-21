package com.pratham.product.Controller;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

import javax.imageio.ImageIO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import lombok.*;

import com.pratham.product.Entity.Product;
import com.pratham.product.Repository.*;
import com.pratham.product.Service.UserProductService;
import com.pratham.productUtills.ImageUtility;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;

@RestController
@CrossOrigin(origins = "http://localhost:9005")
@RequestMapping("/api/Upload1")
public class ImageController {
	@Autowired
    ImageRepository imageRepository;
	
	@Autowired
	private UserProductService userProductService;
	
    @PostMapping("/Rudraksh")
    public ResponseEntity<Product> uplaodImage(
    		@RequestParam("image") MultipartFile image,
    		@RequestParam("backimage") MultipartFile backimage,
    		
    		@RequestParam("name") String name
    		)
            throws IOException {
    		Product img=new Product();
		    BufferedImage originalImage = ImageIO.read(image.getInputStream());

	        // Step 2: Convert the image to WebP format
	        ByteArrayOutputStream webpOutputStream = new ByteArrayOutputStream();
	        ImageUtility.convertToWebP(originalImage, webpOutputStream);

	        // Step 3: Get the byte array of the WebP image
	        byte[] webpBytes = webpOutputStream.toByteArray();

	        // Step 4: Store or handle the byte array (webpBytes) here
	        // For this example, we simply write it to a file for demonstration
	        File outputFile = new File("output_image.webp");
	        org.apache.commons.io.FileUtils.writeByteArrayToFile(outputFile, webpBytes);
	       

		img.setType(img.getType());
		//img.setImage(webpBytes);
		img.setType(outputFile.getName());
		img.setPrice(name);
		img.setId(userProductService.generateMissingId(userProductService.mapTId(img.getCreatedBy()),img.getCreatedBy()));
		imageRepository.save(img);
		 return ResponseEntity.status(HttpStatus.OK)
		                .body(img);
    }

  @GetMapping(path = {"/Rudraksh/{id}"})
    public ResponseEntity<Product> getImage(@PathVariable("id") Long id) throws IOException {

        final Optional<Product> dbImage = imageRepository.findById(id);
if(dbImage.isPresent()) {
	Product p=dbImage.get();
	return  new ResponseEntity<>(p,HttpStatus.OK);
}
return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
        
    }
    
    @GetMapping(path = {"/Rudraksh"})
    public ResponseEntity<List<Product>> getImage() throws IOException {
    	List<Product> category=imageRepository.findAll();
		

        return  new ResponseEntity<>(category,HttpStatus.OK);
        
    }
    
    
    
}
