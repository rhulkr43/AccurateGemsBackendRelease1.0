package com.pratham.product.Controller;

import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Random;

import javax.imageio.ImageIO;
import javax.imageio.ImageWriter;
import javax.imageio.stream.ImageOutputStream;

import org.apache.commons.io.FileUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.luciad.imageio.webp.WebPWriteParam;
import com.pratham.product.Entity.Category;
import com.pratham.product.Entity.Product;
import com.pratham.product.Entity.Shape;
import com.pratham.product.Entity.User;
import com.pratham.product.Repository.CategoryRepository;
import com.pratham.product.Repository.ImageRepository;
import com.pratham.product.Repository.ShapeRepository;
import com.pratham.product.Repository.UserRepository;
import com.pratham.productUtills.ImageUtility;


@RestController
@CrossOrigin(origins = "http://localhost:9005")
@RequestMapping("/api/Product")
public class ProductUpload {
	@Autowired
    ImageRepository imageRepository;
	@Autowired
	CategoryRepository categoryRepository;
	
	@Autowired
	ShapeRepository shapeRepository;
	
	@Autowired
	UserRepository userRepository;
	 @PostMapping
    public ResponseEntity<Product> uplaodImage(
    		@RequestParam("file") MultipartFile file,
    		@RequestParam("backimagefile") MultipartFile backimagefile,
    		@RequestParam("name") String name,
    		@RequestParam("mukhi") String mukhi,
    		@RequestParam("mmsize") String mmsize,
    		@RequestParam("pweight") String pweight,
    		@RequestParam("price") String price,
    		@RequestParam("quntity") String quntity,
    		@RequestParam("descr") String descr,
    		@RequestParam("cat") String cat,
    		@RequestParam("cat1") String cat1,
    		@RequestParam("user") String user,
    		@RequestParam("cat2") String cat2,
    		@RequestParam("isapproval") String isapproval,
    		@RequestParam("enhancement") String enhancement,
    		@RequestParam("ptype") String ptype,
    		@RequestParam("shape") String shape,
    		@RequestParam("id") long id
    		
        	)
            throws IOException {
				    Product img=new Product();
				    if(id!=0) {
				    	img.setId(id);
				    }
				    
				    BufferedImage originalImage = ImageIO.read(file.getInputStream());
			        BufferedImage backOriginalImage = ImageIO.read(backimagefile.getInputStream());

			        // Step 2: Resize images (optional but recommended)
			        originalImage = resizeImage(originalImage, 800, 800); // Resize to 800x800 (adjust as needed)
			        backOriginalImage = resizeImage(backOriginalImage, 800, 800);

			        // Step 3: Convert images to WebP with lossy compression (adjust quality as needed)
			        ByteArrayOutputStream webpOutputStream = new ByteArrayOutputStream();
			        convertToWebP(originalImage, webpOutputStream, 0.1f); // 10% quality for high compression

			        ByteArrayOutputStream backWebpOutputStream = new ByteArrayOutputStream();
			        convertToWebP(backOriginalImage, backWebpOutputStream, 0.1f);

			        // Step 4: Get byte arrays of the WebP images
			        byte[] webpBytes = webpOutputStream.toByteArray();
			        byte[] webpBytesBack = backWebpOutputStream.toByteArray();

			        // Step 5: Generate unique names for each image
			        String imageName = generateRandomImageName(".webp", "front");
			        String imageNameBack = generateRandomImageName(".webp", "back");

			        // Step 6: Write the WebP images to files
			        File outputFile = new File("uploads/products/" + imageName);
			        FileUtils.writeByteArrayToFile(outputFile, webpBytes);

			        File outputFileBack = new File("uploads/products/" + imageNameBack);
			        FileUtils.writeByteArrayToFile(outputFileBack, webpBytesBack);

			        // Step 7: Set image names in the object
			        img.setImagename(outputFile.getPath());
			        img.setBackImagename(outputFileBack.getPath());
				   // img.setBackImagename(outputFileback.getPath());
				img.setType(".webp");
				img.setProductname(name);
				img.setMukhi(mukhi);
				img.setMmsize(mmsize);
				img.setPweight(pweight);
				img.setPrice(price);
				img.setQuntity(quntity);
				img.setDescr(descr);
				img.setCat(cat);
				img.setCat1(cat1);
				img.setCat2(cat2);
				img.setIsapproval(isapproval);
				img.setEnhancement(enhancement);
				img.setCreatedBy(user);
				img.setPtype(ptype);
				List<Category> category=categoryRepository.getCategoryByName(ptype);
				if(category.size()>0) {
					img.setProductCategoryType(category.get(0).getCatType());
				}
				img.setShape(shape);
				System.out.println(img.toString());
				imageRepository.save(img);
				 return ResponseEntity.status(HttpStatus.OK)
				                .body(img);
    }
	 @PostMapping("/single")
	    public ResponseEntity<Product> uplaodSingleImage(
	    		@RequestParam("file") MultipartFile file,
	    		@RequestParam("name") String name,
	    		@RequestParam("mukhi") String mukhi,
	    		@RequestParam("mmsize") String mmsize,
	    		@RequestParam("pweight") String pweight,
	    		@RequestParam("price") String price,
	    		@RequestParam("quntity") String quntity,
	    		@RequestParam("descr") String descr,
	    		@RequestParam("cat") String cat,
	    		@RequestParam("cat1") String cat1,
	    		@RequestParam("user") String user,
	    		@RequestParam("cat2") String cat2,
	    		@RequestParam("isapproval") String isapproval,
	    		@RequestParam("enhancement") String enhancement,
	    		@RequestParam("ptype") String ptype,
	    		@RequestParam("shape") String shape,
	    		@RequestParam("id") long id
	        	)
	            throws IOException {
					    Product img=new Product();
					    if(id!=0) {
					    	img.setId(id);
					    }
					    
					    BufferedImage originalImage = ImageIO.read(file.getInputStream());
					
				        // Step 2: Convert the image to WebP format
				        ByteArrayOutputStream webpOutputStream = new ByteArrayOutputStream();
				        ImageUtility.convertToWebP(originalImage, webpOutputStream);
				     
				        // Step 3: Get the byte array of the WebP image
				        byte[] webpBytes = webpOutputStream.toByteArray();
				     
				        // Step 4: Store or handle the byte array (webpBytes) here
				        // For this example, we simply write it to a file for demonstration
				        String imageName =generateRandomImageName(".webp","front");
				    	   
				        File outputFile = new File("uploads/products/"+imageName);
				        org.apache.commons.io.FileUtils.writeByteArrayToFile(outputFile, webpBytes);
				      img.setImagename(outputFile.getPath());
				  	
					//img.setImage(webpBytes);
					img.setType(".webp");
					img.setProductname(name);
					img.setMukhi(mukhi);
					img.setMmsize(mmsize);
					img.setPweight(pweight);
					img.setPrice(price);
					img.setQuntity(quntity);
					img.setDescr(descr);
					img.setCat(cat);
					img.setCat1(cat1);
					img.setCat2(cat2);
					img.setIsapproval(isapproval);
					img.setEnhancement(enhancement);
					img.setCreatedBy(user);
					img.setPtype(ptype);
					List<Category> category=categoryRepository.getCategoryByName(ptype);
					if(category.size()>0) {
						img.setProductCategoryType(category.get(0).getCatType());
					}
					img.setShape(shape);
					imageRepository.save(img);
					 return ResponseEntity.status(HttpStatus.OK)
					                .body(img);
	    }
    @PostMapping("/jewellery")
    public ResponseEntity<Product> uplaodImageJewelley(
    		@RequestParam("file") MultipartFile file,
    		@RequestParam("backimagefile") MultipartFile backimagefile,
    		@RequestParam("quntity") String quntity,
    		
    		@RequestParam("name") String name,
    		@RequestParam("mmsize") String mmsize,
    		@RequestParam("pweight") String pweight,
    		@RequestParam("price") String price,
    		@RequestParam("totalexpance") String totalexpance,
    		@RequestParam("descr") String descr,
    		@RequestParam("cat") String cat,
    		@RequestParam("cat1") String cat1,
    		@RequestParam("user") String user,
    		@RequestParam("cat2") String cat2,
    		@RequestParam("isapproval") String isapproval,
    		@RequestParam("enhancement") String enhancement,
    		@RequestParam("ptype") String ptype,
    		@RequestParam("itemtype") String itemtype,
    		@RequestParam("ptypevalue") String ptypevalue,
    		@RequestParam("tounch") String tounch,
    		@RequestParam("kalamani") String kalamani,
    		@RequestParam("kalamaniless") String kalamaniless,
    		@RequestParam("ad") String ad,
    		@RequestParam("adless") String adless,
    		@RequestParam("mina") String mina,
    		@RequestParam("minaless") String minaless,
    		@RequestParam("netweight") String netweight,
    		@RequestParam("netweightless") String netweightless,
    		@RequestParam("totalexpanceamount") String totalexpanceamount,
    		@RequestParam("expance") String expance,
    		@RequestParam("expanceless") String expanceless,
    		@RequestParam("psize") String psize,
    		@RequestParam("psizevalue") String psizevalue,
    		@RequestParam("producttype") String producttype, 	

    		@RequestParam("id") long id
    		)
            throws IOException {
				    Product img=new Product();
				    if(id!=0) {
				    	img.setId(id);
				    }
				    BufferedImage originalImage = ImageIO.read(file.getInputStream());
			        BufferedImage backOriginalImage = ImageIO.read(backimagefile.getInputStream());

			        // Step 2: Resize images (optional but recommended)
			        originalImage = resizeImage(originalImage, 800, 800); // Resize to 800x800 (adjust as needed)
			        backOriginalImage = resizeImage(backOriginalImage, 800, 800);

			        // Step 3: Convert images to WebP with lossy compression (adjust quality as needed)
			        ByteArrayOutputStream webpOutputStream = new ByteArrayOutputStream();
			        convertToWebP(originalImage, webpOutputStream, 0.1f); // 10% quality for high compression

			        ByteArrayOutputStream backWebpOutputStream = new ByteArrayOutputStream();
			        convertToWebP(backOriginalImage, backWebpOutputStream, 0.1f);

			        // Step 4: Get byte arrays of the WebP images
			        byte[] webpBytes = webpOutputStream.toByteArray();
			        byte[] webpBytesBack = backWebpOutputStream.toByteArray();

			        // Step 5: Generate unique names for each image
			        String imageName = generateRandomImageName(".webp", "front");
			        String imageNameBack = generateRandomImageName(".webp", "back");

			        // Step 6: Write the WebP images to files
			        File outputFile = new File("uploads/products/" + imageName);
			        FileUtils.writeByteArrayToFile(outputFile, webpBytes);

			        File outputFileBack = new File("uploads/products/" + imageNameBack);
			        FileUtils.writeByteArrayToFile(outputFileBack, webpBytesBack);

			        // Step 7: Set image names in the object
			        img.setImagename(outputFile.getPath());
			        img.setBackImagename(outputFileBack.getPath());
				img.setType(".webp");
				img.setProductname(name);
				img.setMmsize(mmsize);
				img.setPweight(pweight);
				img.setNetweight(netweight);
				img.setNetweightless(netweightless);
				img.setKalamani(kalamani);
				img.setKalamaniless(kalamaniless);
				img.setAd(ad);
				img.setAdless(adless);
				img.setMini(mina);
				img.setMiniless(minaless);
				img.setExpance(expance);
				img.setExpanceless(expanceless);
				img.setTotalexpance(totalexpance);
				img.setPrice(price);
				img.setDescr(descr);
				img.setCat(cat);
				img.setTouch(tounch);
				img.setCat1(cat1);
				img.setCat2(cat2);
				img.setPsize(psize);
				img.setPsizevalue(psizevalue);
				img.setItemtype(itemtype);
				List<Category> category=categoryRepository.getCategoryByName(ptype);
				if(category.size()>0) {
					img.setProductCategoryType(category.get(0).getCatType());
				}
				img.setPtype(ptype);
				img.setPtypeValue(ptypevalue);
				img.setIsapproval(isapproval);
				img.setEnhancement(enhancement);
				img.setCreatedBy(user);
				img.setQuntity(quntity);
				imageRepository.save(img);
				 return ResponseEntity.status(HttpStatus.OK)
				                .body(img);
    }
    @PostMapping("/jewellery1")
    public ResponseEntity<Product> uplaodSingleImageJewelley(
    		@RequestParam("file") MultipartFile file,
    		@RequestParam("quntity") String quntity,
    		
    		@RequestParam("name") String name,
    		@RequestParam("mmsize") String mmsize,
    		@RequestParam("pweight") String pweight,
    		@RequestParam("price") String price,
    		@RequestParam("totalexpance") String totalexpance,
    		@RequestParam("descr") String descr,
    		@RequestParam("cat") String cat,
    		@RequestParam("cat1") String cat1,
    		@RequestParam("user") String user,
    		@RequestParam("cat2") String cat2,
    		@RequestParam("isapproval") String isapproval,
    		@RequestParam("enhancement") String enhancement,
    		@RequestParam("ptype") String ptype,
    		@RequestParam("itemtype") String itemtype,
    		@RequestParam("ptypevalue") String ptypevalue,
    		@RequestParam("tounch") String tounch,
    		@RequestParam("kalamani") String kalamani,
    		@RequestParam("kalamaniless") String kalamaniless,
    		@RequestParam("ad") String ad,
    		@RequestParam("adless") String adless,
    		@RequestParam("mina") String mina,
    		@RequestParam("minaless") String minaless,
    		@RequestParam("netweight") String netweight,
    		@RequestParam("netweightless") String netweightless,
    		@RequestParam("totalexpanceamount") String totalexpanceamount,
    		@RequestParam("expance") String expance,
    		@RequestParam("expanceless") String expanceless,
    		@RequestParam("psize") String psize,
    		@RequestParam("psizevalue") String psizevalue,
    		@RequestParam("producttype") String producttype, 	

    		@RequestParam("id") long id
    		)
            throws IOException {
				    Product img=new Product();
				    if(id!=0) {
				    	img.setId(id);
				    }
				    BufferedImage originalImage = ImageIO.read(file.getInputStream());
			
			        // Step 2: Convert the image to WebP format
			        ByteArrayOutputStream webpOutputStream = new ByteArrayOutputStream();
			        ImageUtility.convertToWebP(originalImage, webpOutputStream);
			      
			        // Step 3: Get the byte array of the WebP image
			        byte[] webpBytes = webpOutputStream.toByteArray();
			    
			        // Step 4: Store or handle the byte array (webpBytes) here
			        String imageName =generateRandomImageName(".webp","front");
			     
			        File outputFile = new File("uploads/products/"+imageName);
			        org.apache.commons.io.FileUtils.writeByteArrayToFile(outputFile, webpBytes);
			        img.setImagename(outputFile.getPath());
			    
				img.setType(".webp");
				img.setProductname(name);
				img.setMmsize(mmsize);
				img.setPweight(pweight);
				img.setNetweight(netweight);
				img.setNetweightless(netweightless);
				img.setKalamani(kalamani);
				img.setKalamaniless(kalamaniless);
				img.setAd(ad);
				img.setAdless(adless);
				img.setMini(mina);
				img.setMiniless(minaless);
				img.setExpance(expance);
				img.setExpanceless(expanceless);
				img.setTotalexpance(totalexpance);
				img.setPrice(price);
				img.setDescr(descr);
				img.setCat(cat);
				img.setTouch(tounch);
				img.setCat1(cat1);
				img.setCat2(cat2);
				img.setPsize(psize);
				img.setPsizevalue(psizevalue);
				img.setItemtype(itemtype);
				List<Category> category=categoryRepository.getCategoryByName(ptype);
				if(category.size()>0) {
					img.setProductCategoryType(category.get(0).getCatType());
				}
				img.setPtype(ptype);
				img.setPtypeValue(ptypevalue);
				img.setIsapproval(isapproval);
				img.setEnhancement(enhancement);
				img.setQuntity(quntity);
				
				img.setCreatedBy(user);
				imageRepository.save(img);
				 return ResponseEntity.status(HttpStatus.OK)
				                .body(img);
    }
    @PostMapping("/diamond")
    public ResponseEntity<Product> uplaodImagediamond(
    		@RequestParam("file") MultipartFile file,
    		@RequestParam("backimagefile") MultipartFile backimagefile,
        	
    		@RequestParam("cat") String cat,
    		@RequestParam("cat1") String cat1,
    		@RequestParam("cat2") String cat2,
    		@RequestParam("shape") String shape,
    		@RequestParam("user") String user,
    		@RequestParam("name") String name,
    		@RequestParam("pweight") String pweight,
    		@RequestParam("price") String price,
    		
    		//store the grading and color

    		@RequestParam("kalamani") String kalamani,
    		@RequestParam("kalamaniless") String kalamaniless,
    		
    		//store the carat and carat price

    		@RequestParam("ad") String ad,
    		@RequestParam("adless") String adless,
    		
    		//store the gold and malting
    		@RequestParam("mina") String mina,
    		@RequestParam("minaless") String minaless,
    		
    		//diamond pcs and quanity
    		@RequestParam("expance") String expance,
    		@RequestParam("expanceless") String expanceless,
    		//
    		
    		@RequestParam("itemtype") String itemtype,
    		@RequestParam("ptypevalue") String ptypevalue,
    	    @RequestParam("mmsize") String mmsize,
    		@RequestParam("psize") String psize,
    		@RequestParam("psizevalue") String psizevalue,
    		@RequestParam("producttype") String producttype,
    		@RequestParam("cut") String cut,
    		@RequestParam("Fluorescence") String Fluorescence,
    		@RequestParam("descr") String descr,
    		@RequestParam("isapproval") String isapproval,
    		@RequestParam("enhancement") String enhancement,

    		@RequestParam("id") long id
    		
    		)
            throws IOException {
				    Product img=new Product();
				    if(id!=0) {
				    	img.setId(id);
				    }
				    BufferedImage originalImage = ImageIO.read(file.getInputStream());
			        BufferedImage backOriginalImage = ImageIO.read(backimagefile.getInputStream());

			        // Step 2: Resize images (optional but recommended)
			        originalImage = resizeImage(originalImage, 800, 800); // Resize to 800x800 (adjust as needed)
			        backOriginalImage = resizeImage(backOriginalImage, 800, 800);

			        // Step 3: Convert images to WebP with lossy compression (adjust quality as needed)
			        ByteArrayOutputStream webpOutputStream = new ByteArrayOutputStream();
			        convertToWebP(originalImage, webpOutputStream, 0.1f); // 10% quality for high compression

			        ByteArrayOutputStream backWebpOutputStream = new ByteArrayOutputStream();
			        convertToWebP(backOriginalImage, backWebpOutputStream, 0.1f);

			        // Step 4: Get byte arrays of the WebP images
			        byte[] webpBytes = webpOutputStream.toByteArray();
			        byte[] webpBytesBack = backWebpOutputStream.toByteArray();

			        // Step 5: Generate unique names for each image
			        String imageName = generateRandomImageName(".webp", "front");
			        String imageNameBack = generateRandomImageName(".webp", "back");

			        // Step 6: Write the WebP images to files
			        File outputFile = new File("uploads/products/" + imageName);
			        FileUtils.writeByteArrayToFile(outputFile, webpBytes);

			        File outputFileBack = new File("uploads/products/" + imageNameBack);
			        FileUtils.writeByteArrayToFile(outputFileBack, webpBytesBack);

			        // Step 7: Set image names in the object
			        img.setImagename(outputFile.getPath());
			        img.setBackImagename(outputFileBack.getPath());
				//img.setImage(webpBytes);
				img.setType(".webp");
				img.setProductname(name);
				img.setMmsize(mmsize);
				img.setPweight(pweight);
				img.setKalamani(kalamani);
				img.setKalamaniless(kalamaniless);
				img.setCut(cut);
				img.setShape(shape);
				img.setQuntity(expanceless);
				img.setAd(ad);
				img.setAdless(adless);
				img.setMini(mina);
				img.setMiniless(minaless);
				img.setExpance(expance);
				img.setExpanceless(expanceless);
				img.setPrice(price);
				img.setDescr(descr);
				img.setCat(cat);
				img.setCat1(cat1);
				img.setCat2(cat2);
				img.setPsize(psize);
				img.setPsizevalue(psizevalue);
				img.setItemtype(itemtype);
				img.setPtype(cat);
				List<Category> category=categoryRepository.getCategoryByName(cat);
				if(category.size()>0) {
					img.setProductCategoryType(category.get(0).getCatType());
				}
				img.setPtypeValue(ptypevalue);
				img.setIsapproval(isapproval);
				img.setEnhancement(enhancement);
				img.setCreatedBy(user);
				imageRepository.save(img);
				 return ResponseEntity.status(HttpStatus.OK)
				                .body(img);
    }
    @PostMapping("/diamond1")
    public ResponseEntity<Product> uplaodSingleImagediamond(
    		@RequestParam("file") MultipartFile file,
    		@RequestParam("cat") String cat,
    		@RequestParam("cat1") String cat1,
    		@RequestParam("cat2") String cat2,
    		@RequestParam("shape") String shape,
    		@RequestParam("user") String user,
    		@RequestParam("name") String name,
    		@RequestParam("pweight") String pweight,
    		@RequestParam("price") String price,
    		
    		//store the grading and color

    		@RequestParam("kalamani") String kalamani,
    		@RequestParam("kalamaniless") String kalamaniless,
    		
    		//store the carat and carat price

    		@RequestParam("ad") String ad,
    		@RequestParam("adless") String adless,
    		
    		//store the gold and malting
    		@RequestParam("mina") String mina,
    		@RequestParam("minaless") String minaless,
    		
    		//diamond pcs and quanity
    		@RequestParam("expance") String expance,
    		@RequestParam("expanceless") String expanceless,
    		//
    		
    		@RequestParam("itemtype") String itemtype,
    		@RequestParam("ptypevalue") String ptypevalue,
    	    @RequestParam("mmsize") String mmsize,
    		@RequestParam("psize") String psize,
    		@RequestParam("psizevalue") String psizevalue,
    		@RequestParam("producttype") String producttype,
    		@RequestParam("cut") String cut,
    		@RequestParam("Fluorescence") String Fluorescence,
    		@RequestParam("descr") String descr,
    		@RequestParam("isapproval") String isapproval,
    		@RequestParam("enhancement") String enhancement,

    		@RequestParam("id") long id
    		
    		)
            throws IOException {
				    Product img=new Product();
				    if(id!=0) {
				    	img.setId(id);
				    }
				    BufferedImage originalImage = ImageIO.read(file.getInputStream());
			       ByteArrayOutputStream webpOutputStream = new ByteArrayOutputStream();
			        ImageUtility.convertToWebP(originalImage, webpOutputStream);
			   
			        // Step 3: Get the byte array of the WebP image
			        byte[] webpBytes = webpOutputStream.toByteArray();
			     
			        // Step 4: Store or handle the byte array (webpBytes) here
			        // For this example, we simply write it to a file for demonstration
			        String imageName =generateRandomImageName(".webp","front");
			  	  File outputFile = new File("uploads/products/"+imageName);
			        org.apache.commons.io.FileUtils.writeByteArrayToFile(outputFile, webpBytes);
			        img.setImagename(outputFile.getPath());
			    
				//img.setImage(webpBytes);
				img.setType(".webp");
				img.setProductname(name);
				img.setMmsize(mmsize);
				img.setPweight(pweight);
				img.setKalamani(kalamani);
				img.setKalamaniless(kalamaniless);
				img.setCut(cut);
				img.setShape(shape);
				
				img.setAd(ad);
				img.setAdless(adless);
				img.setMini(mina);
				img.setMiniless(minaless);
				img.setExpance(expance);
				img.setExpanceless(expanceless);
				img.setPrice(price);
				img.setDescr(descr);
				img.setCat(cat);
				img.setCat1(cat1);
				img.setCat2(cat2);
				img.setPsize(psize);
				img.setPsizevalue(psizevalue);
				img.setItemtype(itemtype);
				img.setPtype(cat);
				List<Category> category=categoryRepository.getCategoryByName(cat);
				if(category.size()>0) {
					img.setProductCategoryType(category.get(0).getCatType());
				}
				img.setPtypeValue(ptypevalue);
				img.setIsapproval(isapproval);
				img.setEnhancement(enhancement);
				img.setCreatedBy(user);
				imageRepository.save(img);
				 return ResponseEntity.status(HttpStatus.OK)
				                .body(img);
    }
    @GetMapping(path = {"/list/{id}"})
    public ResponseEntity<Product> getImage(@PathVariable("id") Long id) throws IOException {
    	Product p=new Product();
        final Optional<Product> dbImage = imageRepository.findById(id);
if(dbImage.isPresent()) {
	 p=dbImage.get();
	Optional<User> user=userRepository.findById(Long.parseLong(p.getCreatedBy()));
	if(user.isPresent()) {
		User u=user.get();
		p.setProductUser(u);
	}
	if(p.getShape()!=null) {
	if(p.getShape().trim().length()>0) {
		Optional<Shape> sp=shapeRepository.getByName(p.getShape());
		if(sp.isPresent()) {
		Shape shap=sp.get();
		p.setShapeObj(shap);
		}
	}
	}
	return  new ResponseEntity<>(p,HttpStatus.OK);
}
return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
        
}
 public static String generateRandomImageName(String extension,String imagetype) {
        Random random = new Random();
        int randomNumber = random.nextInt(1000000); // Generate a random number
        return "image_"+imagetype+"_" + randomNumber + extension; // Construct the image name
    }
 private static BufferedImage resizeImage(BufferedImage originalImage, int targetWidth, int targetHeight) {
     BufferedImage resizedImage = new BufferedImage(targetWidth, targetHeight, BufferedImage.TYPE_INT_RGB);
     Graphics2D g2d = resizedImage.createGraphics();
     g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
     g2d.drawImage(originalImage, 0, 0, targetWidth, targetHeight, null);
     g2d.dispose();
     return resizedImage;
 }
 private static void convertToWebP(BufferedImage image, ByteArrayOutputStream outputStream, float quality) throws IOException {
     Iterator<ImageWriter> writers = ImageIO.getImageWritersByMIMEType("image/webp");
     if (!writers.hasNext()) {
         throw new IllegalStateException("No WebP writer found");
     }

     ImageWriter writer = writers.next();
     ImageOutputStream ios = ImageIO.createImageOutputStream(outputStream);
     writer.setOutput(ios);

     WebPWriteParam param = new WebPWriteParam(writer.getLocale());
     param.setCompressionMode(WebPWriteParam.MODE_EXPLICIT);
     param.setCompressionType("Lossy");
     param.setCompressionQuality(quality); // Set quality (0.1f - 1.0f)

     writer.write(null, new javax.imageio.IIOImage(image, null, null), param);

     ios.close();
     writer.dispose();
 }

   
}
