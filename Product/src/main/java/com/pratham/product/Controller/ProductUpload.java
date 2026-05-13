 package com.pratham.product.Controller;

import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.concurrent.CompletableFuture;

import javax.imageio.ImageIO;
import javax.imageio.ImageWriter;
import javax.imageio.stream.ImageOutputStream;

import org.apache.commons.io.FileUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Async;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.google.zxing.WriterException;
import com.luciad.imageio.webp.WebPWriteParam;
import com.pratham.product.InMemoryCaching;
import com.pratham.product.UtiilsConstraints;
import com.pratham.product.DTO.ShapeDTO;
import com.pratham.product.DTO.UserDTO;
import com.pratham.product.Entity.Category;
import com.pratham.product.Entity.OrderReturn;
import com.pratham.product.Entity.Product;
import com.pratham.product.Entity.Supiler;
import com.pratham.product.Repository.CategoryRepository;
import com.pratham.product.Repository.ImageRepository;
import com.pratham.product.Repository.OrderReturnRepository;
import com.pratham.product.Repository.SupilerRepository;
import com.pratham.product.Service.QrCodeCreate;
import com.pratham.product.Service.UserProductService;
import com.pratham.product.cache.InMemoryCache;
import com.pratham.productUtills.ApiResponse;
import com.pratham.productUtills.ImageUtility;

import reactor.core.publisher.Mono;


@RestController
@RequestMapping("/api/Product")
public class ProductUpload {
	@Autowired
    ImageRepository imageRepository;
	private Product img;
	
	@Autowired
	QrCodeCreate qrCodeCreate;
	
	@Autowired
	CategoryRepository categoryRepository;
	
	@Autowired
	SupilerRepository supilerRepository;
	@Autowired
	 private  InMemoryCaching product;
	
	@Autowired
	private UtiilsConstraints utiilsConstraints;
	
	@Autowired
	private UserProductService userProductService;
	
	@Autowired
	private OrderReturnRepository orderReturnRepository;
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
    		@RequestParam(value = "id", required = false,defaultValue = "0") Long id,
    		@RequestParam("psize") String psize,
    		@RequestParam("psizevalue") String psizevalue,
    		@RequestParam("adminprice") String adminprice
        	)
            throws IOException, WriterException {
				    img=new Product();
				    
		   if ( id != 0) {
		        Optional<Product> p = imageRepository.findById(id);
		        if (p.isPresent()) {
		            img = p.get();
		        }
		    }else {
		    	img.setId(userProductService.generateMissingId(userProductService.mapTId(img.getCreatedBy()),img.getCreatedBy()));
				
		    }
				    
				    BufferedImage originalImage = ImageIO.read(file.getInputStream());
			        BufferedImage backOriginalImage = ImageIO.read(backimagefile.getInputStream());

			        // Step 2: Resize images (optional but recommended)
//			        originalImage = resizeImage(originalImage, 800, 800); // Resize to 800x800 (adjust as needed)
//			        backOriginalImage = resizeImage(backOriginalImage, 800, 800);

			        // Step 3: Convert images to WebP with lossy compression (adjust quality as needed)
			        ByteArrayOutputStream webpOutputStream = new ByteArrayOutputStream();
			        convertToWebP(originalImage, webpOutputStream, 0.1f); // 10% quality for high compression

			        ByteArrayOutputStream backWebpOutputStream = new ByteArrayOutputStream();
			        ImageUtility.convertToWebP(backOriginalImage, backWebpOutputStream);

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
				img.setQuntity(quntity);
				img.setDescr(descr);
				img.setCat(cat);
				img.setCat1(cat1);
				img.setCat2(cat2);
				img.setIsapproval(isapproval);
				img.setEnhancement(enhancement);
				img.setPsize(psize);
				img.setPsizevalue(psizevalue);
				img.setCreatedBy(user);
				img.setPtype(ptype);
				img.setShape(shape);
			 List<Category> catFilter=	categoryRepository.getCategoryByName(ptype);
				if(catFilter.size()>0) {
					Category catgeroty=catFilter.get(0);
					img.setProductCategoryType(catgeroty.getCatType());
		          
				}
				

			if(img.getProductCategoryType().equals("Color Stone")) {
				img.setCaratPrice(price);
				img.setCarat(mukhi);
				img.setShape(shape);
			}else {
				img.setPrice(price);
				img.setMukhi(mukhi);
				
			}
				
				img.setAdminprice(adminprice);
				imageRepository.save(img);
				qrCodeCreate.createProductQrCode(img);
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
	    		@RequestParam(value = "id", required = false,defaultValue = "0") Long id,
	        	@RequestParam("adminprice") String adminprice
	        	)
	            throws IOException {
		    img=new Product();
			   if (id != 0) {
			        Optional<Product> p = imageRepository.findById(id);
			        if (p.isPresent()) {
			            img = p.get();
			        }
			    }else {
			    	img.setId(userProductService.generateMissingId(userProductService.mapTId(img.getCreatedBy()),img.getCreatedBy()));
					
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
					img.setQuntity(quntity);
					img.setDescr(descr);
					img.setCat(cat);
					img.setCat1(cat1);
					img.setCat2(cat2);
					img.setIsapproval(isapproval);
					img.setEnhancement(enhancement);
					img.setCreatedBy(user);
					img.setPtype(ptype);
					 Optional<Category> catFilter=	categoryRepository.getCategoryByType(ptype.trim());
						if(catFilter.isPresent()) {
							Category catgeroty=catFilter.get();
							img.setProductCategoryType(catgeroty.getCatType());
				            img.setProductCategoryType(catgeroty.getCatType());
				    
						}
					if(img.getProductCategoryType().equals("Color Stone")) {
						img.setCaratPrice(price);
						img.setCarat(mukhi);
						
					}else {
						img.setPrice(price);
						img.setMukhi(mukhi);
						
					}
					img.setShape(shape);
					img.setAdminprice(adminprice);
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
	    		@RequestParam(value = "id", required = false,defaultValue = "0") Long id,
	    		@RequestParam("adminprice") String adminprice,
	    		@RequestParam("melting") String melting
	    		
	    		)
	            throws IOException, WriterException {
	    	 img=new Product();
			   if ( id != 0) {
			        Optional<Product> p = imageRepository.findById(id);
			        if (p.isPresent()) {
			            img = p.get();
			        }
			    }
			   else {
					img.setId(userProductService.generateMissingId(userProductService.mapTId(img.getCreatedBy()),img.getCreatedBy()));
					
			    }
					    BufferedImage originalImage = ImageIO.read(file.getInputStream());
				        BufferedImage backOriginalImage = ImageIO.read(backimagefile.getInputStream());

				          ByteArrayOutputStream webpOutputStream = new ByteArrayOutputStream();
				        //convertToWebP(originalImage, webpOutputStream, 0.1f); // 10% quality for high compression
				        ImageUtility.convertToWebP(originalImage, webpOutputStream);
					      
				        ByteArrayOutputStream backWebpOutputStream = new ByteArrayOutputStream();
				        //convertToWebP(backOriginalImage, backWebpOutputStream, 0.1f);
				        ImageUtility.convertToWebP(backOriginalImage, backWebpOutputStream);
					      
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
					img.setMukhi(melting);
					
					img.setTouch(tounch);
					img.setCat1(cat1);
					img.setCat2(cat2);
					img.setPsize(psize);
					img.setPsizevalue(psizevalue);
					img.setItemtype(itemtype);
					img.setTotalamount(totalexpanceamount);
					img.setProductCategoryType("Jewellery");
					img.setPtype(ptype);
					img.setPtypeValue(ptypevalue);
					img.setIsapproval(isapproval);
					img.setEnhancement(enhancement);
					img.setCreatedBy(user);
					img.setQuntity(quntity);
					img.setAdminprice(adminprice);
					imageRepository.save(img);
					qrCodeCreate.createProductQrCode(img);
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

    		@RequestParam(value = "id", required = false,defaultValue = "0") Long id,
        	

    		@RequestParam("adminprice") String adminprice
    		)
            throws IOException {
    	 img=new Product();
		   if ( id != 0) {
		        Optional<Product> p = imageRepository.findById(id);
		        if (p.isPresent()) {
		            img = p.get();
		        }
		    }else {
		    	img.setId(userProductService.generateMissingId(userProductService.mapTId(img.getCreatedBy()),img.getCreatedBy()));
				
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
				//img.setPrice(price);
				img.setDescr(descr);
				img.setCat(cat);
				img.setTouch(tounch);
				img.setCat1(cat1);
				img.setCat2(cat2);
				img.setPsize(psize);
				img.setPsizevalue(psizevalue);
				img.setItemtype(itemtype);
				 Optional<Category> catFilter=	categoryRepository.getCategoryByType(ptype.trim());
					if(catFilter.isPresent()) {
						Category catgeroty=catFilter.get();
						img.setProductCategoryType(catgeroty.getCatType());
			            img.setProductCategoryType(catgeroty.getCatType());
			    
					}
				img.setPtype(ptype);
				img.setPtypeValue(ptypevalue);
				img.setIsapproval(isapproval);
				img.setEnhancement(enhancement);
				img.setQuntity(quntity);
				
				img.setCreatedBy(user);
				img.setAdminprice(adminprice);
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
    		   @RequestParam(value = "id", required = false,defaultValue = "0") Long id,
    		   
    		@RequestParam("adminprice") String adminprice,
    		@RequestParam("gweight") String gweight,
    		@RequestParam("stone") String stone,
    		@RequestParam("stonePrice") String stonePrice,
    		@RequestParam("solitaire") String solitaire,
    		@RequestParam("solitairePrice") String solitairePrice,
			@RequestParam("solitaireAdminPrice") String solitaireAdminPrice
    		
    		)
            throws IOException, WriterException {
    	 img=new Product();
		   if ( id != 0) {
		        Optional<Product> p = imageRepository.findById(id);
		        if (p.isPresent()) {
		            img = p.get();
		        }
		    }
		   else {
				img.setId(userProductService.generateMissingId(userProductService.mapTId(img.getCreatedBy()),img.getCreatedBy()));
					
		    }
				    BufferedImage originalImage = ImageIO.read(file.getInputStream());
			        BufferedImage backOriginalImage = ImageIO.read(backimagefile.getInputStream());

			        // Step 2: Resize images (optional but recommended)
//			        originalImage = resizeImage(originalImage, 800, 800); // Resize to 800x800 (adjust as needed)
//			        backOriginalImage = resizeImage(backOriginalImage, 800, 800);

			        // Step 3: Convert images to WebP with lossy compression (adjust quality as needed)
			        ByteArrayOutputStream webpOutputStream = new ByteArrayOutputStream();
			        ImageUtility. convertToWebP(originalImage, webpOutputStream); // 10% quality for high compression

			        ByteArrayOutputStream backWebpOutputStream = new ByteArrayOutputStream();
			        ImageUtility.convertToWebP(backOriginalImage, backWebpOutputStream);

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
				img.setCat(cat);
				img.setCat1(cat1);
				img.setCat2(cat2);
				img.setShape(shape);
				img.setCreatedBy(user);
				img.setProductname(name);
				img.setPweight(pweight);
				img.setPrice(price);
				//Grading and Color 
				img.setKalamani(kalamani);
				img.setKalamaniless(kalamaniless);
				//Carat and Carat price
				img.setCarat(ad);
				img.setCaratPrice(adless);
				//melting and Netweight
				img.setMini(mina);
				img.setMiniless(minaless);
				img.setNetweight(minaless);
				//quantity and DiamondPCS
				img.setExpance(expance);
				img.setExpanceless(expanceless);
				img.setQuntity(expance);
				img.setMukhi(gweight);
				//item type and value
				img.setPtype(itemtype);
				img.setPtypeValue(ptypevalue);
				img.setPtype(cat);
				img.setMmsize(mmsize);
				img.setPsize(psize);
				img.setPsizevalue(psizevalue);
				img.setCut(cut);
				img.setFluorescence(Fluorescence);
				img.setDescr(descr);
				img.setIsapproval(isapproval);
				img.setEnhancement(enhancement);
				img.setAdminprice(adminprice);
				img.setItemtype(itemtype);
				 img.setProductCategoryType("Diamond");
				 img.setSolitaire(solitaire);
				 img.setSolitairePrice(solitairePrice);
				 img.setStone(stone);
				 img.setStonePrice(stonePrice);
				imageRepository.save(img);
				qrCodeCreate.createProductQrCode(img);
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

    		   @RequestParam(value = "id", required = false,defaultValue = "0") Long id,
    		@RequestParam("adminprice") String adminprice,
    		@RequestParam("stone") String stone,
    		@RequestParam("stonePrice") String stonePrice,
    		@RequestParam("solitaire") String solitaire,
    		@RequestParam("solitairePrice") String solitairePrice,
    		@RequestParam("solitaireAdminPrice") String solitaireAdminPrice
    		
    		)
            throws IOException {
    	img=new Product();

        // ✅ Fetch existing product if id is provided and not null
        if ( id != 0) {
            Optional<Product> p = imageRepository.findById(id);
            if (p.isPresent()) {
                img = p.get();
            }
        }
        else {
        	img.setId(userProductService.generateMissingId(userProductService.mapTId(img.getCreatedBy()),img.getCreatedBy()));
			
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
				img.setNetweight(minaless);
				
				img.setTouch(adless);
				img.setFluorescence(Fluorescence);
				img.setMini(mina);
				img.setQuntity(expance);
				//img.setPrice(price);
				img.setDescr(descr);
				img.setCat(cat);
				img.setCat1(cat1);
				img.setCat2(cat2);
				img.setPsize(psize);
				img.setPsizevalue(psizevalue);
				img.setItemtype(itemtype);
				img.setPtype(cat);
				img.setCarat(ad);
				img.setCaratPrice(adless);
				Optional<Category> catFilter=	categoryRepository.getCategoryByType(cat.trim());
					if(catFilter.isPresent()) {
						Category catgeroty=catFilter.get();
						img.setProductCategoryType(catgeroty.getCatType());
			            img.setProductCategoryType(catgeroty.getCatType());
			    
					}
				img.setPtypeValue(ptypevalue);
				img.setIsapproval(isapproval);
				img.setEnhancement(enhancement);
				img.setFluorescence(Fluorescence);
				img.setCreatedBy(user);
				img.setAdminprice(adminprice);
				img.setSolitaire(solitaire);
				 img.setSolitairePrice(solitairePrice);
				 img.setStone(stone);
				 img.setStonePrice(stonePrice);
				 img.setSolitaireAdminPrice(solitaireAdminPrice);
				imageRepository.save(img);
				 return ResponseEntity.status(HttpStatus.OK)
				                .body(img);
    }
    @GetMapping("/listByCreatedBY/{userId}")
    public ResponseEntity<List<Product>> listByCreatedBY(@PathVariable("userId") String userId) throws IOException {
    	List<Product> list=imageRepository.getProductByCreatedBy(userId);
            return new ResponseEntity<>(list, HttpStatus.OK);
    }
    @GetMapping("/V1/list")
    public ResponseEntity<List<Product>> listProduct() throws IOException {
    	List<Product> list=imageRepository.findAll();
            return new ResponseEntity<>(list, HttpStatus.OK);
   }
    @GetMapping("/list")
    public ResponseEntity<List<Product>> listAllProduct() throws IOException {
    	List<Product> list=product.getAllProducts();
            return new ResponseEntity<>(list, HttpStatus.OK);
            
        
    }
    @GetMapping("/V1/list/{id}")
    public ResponseEntity<Product> ProductById(@PathVariable("id") Long id) throws IOException {
   Product productData=product.getProduct(id);
   return new ResponseEntity<>(productData, HttpStatus.OK);
    }
    @GetMapping("/list/{id}")
    public ResponseEntity<Product> getImage(@PathVariable("id") Long id) throws IOException {
    Optional<Product> dbImage = imageRepository.findById(id);
        if (dbImage.isPresent()) {
            Product img = dbImage.get();

            Long userId = Long.parseLong(img.getCreatedBy());
            Long shapeId = (img.getShape() != null && !"null".equalsIgnoreCase(img.getShape().trim()))
                    ? Long.parseLong(img.getShape())
                    : null;

            // Blocking call to get UserDTO
            UserDTO user = utiilsConstraints.getUserDTOById(userId);
            img.setProductUser(user);

            // Blocking call to get ShapeDTO
            ShapeDTO shape = (shapeId != null) ? utiilsConstraints.getShapeByIdAsync(shapeId).block() : null;
            img.setShapeObj(shape);
            img.setShape(shape != null ? shape.getId().toString() : null);

            return new ResponseEntity<>(img, HttpStatus.OK);
       
    }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @GetMapping(path = {"V1/list/{id}/{createdBy}"})
    public ResponseEntity<Product> getProductByCreatedBy(@PathVariable("id") Long id,@PathVariable("createdBy") String createdBy) throws IOException {
    	List<Product> productList=product.getAllProductForUserCreatedBy(Long.parseLong(createdBy));
    Optional<Product> p=	productList.stream().filter((v)->v.getId()==id).findFirst();
    	if(p.isPresent()) {
    		return new ResponseEntity<>(p.get(),HttpStatus.OK);
    		   
    	}
    	return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @GetMapping(path = {"/list/{id}/{createdBy}"})
    @Cacheable(value = "productByIdCache", key = "#id + '_' + #createdBy")
    public ResponseEntity<Product> getImagecreatedBy(
            @PathVariable("id") Long id,
            @PathVariable("createdBy") String createdBy) {
  Optional<Product> dbImage = imageRepository.findById(id);
        if (dbImage.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        Product img = dbImage.get();

        try {
            // Fetch creator user (createdBy)
        	Optional<Supiler> sup=supilerRepository.findByValidateIsAdminForOrder(Long.parseLong(img.getCreatedBy()), img.getCat(), Long.parseLong(createdBy));
        	if(sup.isPresent()) {
        		img.setAdminorder(""+sup.get().getSupiler_id());
        	}else {
        		if(img.getCreatedBy().equals(createdBy)) {
        			  img.setAdminorder(createdBy);
        		}else {
        		  UserDTO user = utiilsConstraints.getUserDTOById(Long.parseLong(createdBy));
        		     img.setAdminorder(user.getVendorid());
        		}
        	}
           

            // Fetch admin user (productUser)
            if (img.getAdminorder() != null && !img.getAdminorder().trim().isEmpty()) {
                UserDTO adminUser = utiilsConstraints.getUserDTOById(Long.parseLong(img.getAdminorder()));
                img.setProductUser(adminUser);
            } else {
                img.setProductUser(null);
            }

            // Fetch shape object if available
            if (img.getShape() != null && !"null".equalsIgnoreCase(img.getShape().trim()) && !img.getShape().trim().isEmpty()) {
                img.setShapeObj(utiilsConstraints.getShapeDTOById(Long.parseLong(img.getShape())));
            } else {
                img.setShapeObj(null);
            }

        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }

        return new ResponseEntity<>(img, HttpStatus.OK);
    }
    @GetMapping(path = {"/list/QrCode/{id}/{createdBy}"})
    public ResponseEntity<ApiResponse> getImagecreatedByQrCode(
            @PathVariable("id") Long id,
            @PathVariable("createdBy") String createdBy) {
    	ApiResponse apiResponse=new ApiResponse();
    	Map<String,Object> data=new HashMap<String,Object>();
        // Fetch product from DB
        Optional<Product> dbImage = imageRepository.findById(id);
        if (dbImage.isEmpty()) {
        	
            apiResponse.setStatus(false);
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        Product img = dbImage.get();

        try {
            // Fetch creator user (createdBy)
        	Optional<Supiler> sup=supilerRepository.findByValidateIsAdminForOrder(Long.parseLong(img.getCreatedBy()), img.getCat(), Long.parseLong(createdBy));
        	if(sup.isPresent()) {
        		img.setAdminorder(""+sup.get().getSupiler_id());
        		System.out.println("Supiler is "+sup.get().getSupiler_id());
        	}else {
        		if(img.getCreatedBy().equals(createdBy)) {
        			  img.setAdminorder(createdBy);
        		}else {
        		  UserDTO user = utiilsConstraints.getUserDTOById(Long.parseLong(createdBy));
        		     img.setAdminorder(user.getVendorid());
        		}
        	}
           

            // Fetch admin user (productUser)
            if (img.getAdminorder() != null && !img.getAdminorder().trim().isEmpty()) {
                UserDTO adminUser = utiilsConstraints.getUserDTOById(Long.parseLong(img.getAdminorder()));
                img.setProductUser(adminUser);
            } else {
                img.setProductUser(null);
            }

            // Fetch shape object if available
            if (img.getShape() != null && !"null".equalsIgnoreCase(img.getShape().trim()) && !img.getShape().trim().isEmpty()) {
                img.setShapeObj(utiilsConstraints.getShapeDTOById(Long.parseLong(img.getShape())));
            } else {
                img.setShapeObj(null);
            }
            data.put("list", img);
            apiResponse.setData(data);
            apiResponse.setStatus(true);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
        OrderReturn item=null;
        Optional<OrderReturn> itemReturn=orderReturnRepository.QrCodeProductHistory(id,Long.parseLong(createdBy));
if(itemReturn.isPresent()) {
	item=itemReturn.get();
	
}
data.put("returnItem", item);
        return new ResponseEntity<>(apiResponse, HttpStatus.OK);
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
 @GetMapping("/delete/{id}")
 public ResponseEntity<String> deleteUmage(@PathVariable("id") Long id) throws IOException {
 		Optional<Product> p=imageRepository.findById(id);
 		if(p.isPresent()) {
 			Product p1=p.get();
 			imageRepository.delete(p1);
		        
 		      
 		}
 		return new ResponseEntity<String>("Product  Deleted",HttpStatus.OK);
		    

     
 }
 
 @GetMapping("/generateQr")
 public void CreateQrCOde() throws WriterException, IOException {
qrCodeCreate.QrCodeGenerate();
 }
 
 @DeleteMapping("productDeleteAll")
 public ApiResponse DeleteAllImage() {
	 ApiResponse apiRespons=new ApiResponse();
	 Map<String,Object> object=new HashMap<String,Object>();
	 List<String> imageName=new ArrayList<String>();
	 List<String> frontImageNameMapped=imageRepository.findAll()
			 					.stream()
			 					.map(Product::getImagename)
			 					.toList();
	 List<String> backImageNameMapped=imageRepository.findAll()
			 .stream()
				.map(Product::getBackImagename)
				.toList();
	 imageName.addAll(frontImageNameMapped);
	 imageName.addAll(backImageNameMapped);
	 
		 
		 apiRespons.setStatus(true);
		 apiRespons.setMessage("Product has been Deleted");

	 return apiRespons;
 }
 @GetMapping("/productImageList")
 public ApiResponse getImageList() {
	 ApiResponse apiRespons=new ApiResponse();
	    List<String> images = new ArrayList<>();

	    File folder = new File("uploads/products");

	    if (folder.exists() && folder.isDirectory()) {

	        File[] files = folder.listFiles();

	        if (files != null) {
	            for (File file : files) {

	                if (file.isFile() && isImage(file.getName())) {
	                    images.add(file.getAbsolutePath());  // full path
	                }
	            }
	        }
	    }
	    Map<String,Object> data=new HashMap<String,Object>();
	    data.put("image", images);
	    apiRespons.setStatus(true);
		 apiRespons.setMessage("Product has been Deleted");
		 return apiRespons;
	}
 private boolean isImage(String fileName) {

	    String lower = fileName.toLowerCase();

	    return lower.endsWith(".jpg") ||
	           lower.endsWith(".jpeg") ||
	           lower.endsWith(".png") ||
	           lower.endsWith(".gif") ||
	           lower.endsWith(".webp");
	}
 
 @DeleteMapping("productDelete/{id}")
 public ApiResponse productDelete(@PathVariable("id") Long id) {
	 ApiResponse apiRespons=new ApiResponse();
	 Map<String,Object> object=new HashMap<String,Object>();
	 Optional<Product> product=imageRepository.findById(id);
	 if(product.isPresent()) {
		 Product p=product.get();
		 File outputFile = new File(p.getImagename());
		 if(outputFile.exists()) {
			 outputFile.delete();
		 }
		 File backimage = new File(p.getBackImagename());
		 backimage.deleteOnExit();
		 imageRepository.delete(product.get());
		 apiRespons.setStatus(true);
		 apiRespons.setMessage("Product has been Deleted");
	 }else {
		 apiRespons.setStatus(false);
		 apiRespons.setMessage("Product Id Not Found");
	 }
	 return apiRespons;
 }
   
}
