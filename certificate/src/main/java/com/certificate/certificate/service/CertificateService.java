package com.certificate.certificate.service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.URL;
import com.certificate.certificate.Repository.CertificateRepository;
import com.certificate.certificate.Repository.OrderItemRepository;
import com.certificate.certificate.Repository.ProductRepository;
import com.certificate.certificate.Repository.ShapeRepository;
import com.certificate.certificate.Repository.SubSubCategoryRepository;
import com.certificate.certificate.Response.ApiResponse;
import com.certificate.certificate.dto.CertificateRequest;
import com.certificate.certificate.dto.SubSubCategory;
import com.certificate.certificate.entity.Certicate;
import com.certificate.certificate.entity.OrderItem;
import com.certificate.certificate.entity.Product;
import com.certificate.certificate.entity.Shape;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;

@Service
public class CertificateService {

	private String BASE_URL="http://localhost";
	
	@Value("${VALIDATE_USER_TOKEN}")
    private String tokenURL;
	
	@Autowired
	private ProductRepository productRepository;
	@Autowired
	private SubSubCategoryRepository subCategoryRepository;
	@Autowired
	private OrderItemRepository orderItemRepository;
	@Autowired
	private CertificateRepository certificateRepository;
	
	@Autowired
	private ShapeRepository shapeRepository;
	
	public static byte[] convertImageToBytes(String imageUrl) throws IOException {

	    URL url = new URL(imageUrl);
	    ByteArrayOutputStream baos = new ByteArrayOutputStream();

	    try (InputStream is = url.openStream()) {
	        byte[] buffer = new byte[4096];
	        int n;
	        while ((n = is.read(buffer)) != -1) {
	            baos.write(buffer, 0, n);
	        }
	    }

	    return baos.toByteArray();
	}
	public ApiResponse GenerateCertificateRequest(CertificateRequest request) throws IOException, WriterException {
		ApiResponse apiResponse=new ApiResponse();
		Map<String,Object> object=new HashMap<String,Object>();
		Map<String,Object> data=new LinkedHashMap<String,Object>();
		Certicate cer=new Certicate();
		Optional<Product> product=productRepository.findById(request.getProductId());
		if(product.isPresent()) {
			Product p=product.get();
			if(p.getShape()!=null) {
			Optional<Shape> p1=	shapeRepository.findById(Long.parseLong(p.getShape()));
			if(p1.isPresent()) {
				Shape shape=p1.get();
				p.setShape(shape.getName());
			}
			}
			data.put("productName", p.getProductname());
			data.put("mmsize", p.getMmsize());
			data.put("enhancement", p.getEnhancement());
			
			createProductQrCode(p,cer);
			Optional<SubSubCategory> subcat=subCategoryRepository.getCat(p.getCat(),p.getCat1(),p.getCat2());
			
			if("Color Stone".equals(p.getProductCategoryType())) {
				data.put("carat", p.getCarat());
				data.put("shape", p.getShape());
				if(subcat.isPresent()) {
					SubSubCategory sub=subcat.get();
					
					data.put("RefractiveIndex", sub.getRefractiveIndex());
					data.put("SpecificGravity", sub.getSpecificGravity());
					data.put("Hardness", sub.getHardness());
					data.put("origin", sub.getName());
					data.put("Species", sub.getSpecies());
					data.put("Color", p.getCat1());
				}
				
			 }
			if("Jewellery".equals(p.getProductCategoryType())) {
				data.put("Gross Weight", p.getPweight());
				
				data.put("Netweight", p.getNetweight());
				data.put("Malting", p.getMukhi());
				data.put("Meena", p.getMini());
				data.put("kalamani", p.getKalamani());
				data.put("Ad", p.getAd());
				data.put(p.getPsize(), p.getPsizevalue());
				
				
				
			}
			if("Diamond".equals(p.getProductCategoryType())) {
				data.put("Gross Weight", p.getPweight());
				data.put("Netweight", p.getNetweight());
				data.put("Grading", p.getKalamani());
				data.put("Color", p.getKalamaniless());
				data.put("Cut", p.getCut());
				data.put("Shape", p.getShape());
				data.put("Carat", p.getCarat());
				data.put("Solitaire", p.getSolitaire());
				data.put("Stone", p.getStone());
				data.put("Diamond Pcs", p.getExpanceless());
				data.put("Mm Size", p.getMmsize());
				data.put(p.getPsize(), p.getPsizevalue());
				
				data.put("Fluorescence", p.getFluorescence().toUpperCase());
				if(subcat.isPresent()) {
					SubSubCategory sub=subcat.get();
					
					data.put("RefractiveIndex", sub.getRefractiveIndex());
					data.put("SpecificGravity", sub.getSpecificGravity());
					data.put("Hardness", sub.getHardness());
					data.put("origin", sub.getName());
					data.put("Species", sub.getSpecies());
					data.put("Color", p.getCat1());
				}
				
				
			}
			if("Rudraksh".equals(p.getProductCategoryType())) {
				data.put("mukhi", p.getMukhi());
				data.put(""+p.getPsize(), p.getPsizevalue());
				data.put("Weight",p.getPweight());
				data.put("Mm Size",p.getMmsize());
			}
			cer.setNo(generateNumber());
			cer.setDescr("");
			cer.setUserId(request.getUserId());
			cer.setData(data.toString());
			cer.setAdminId(Long.parseLong(p.getCreatedBy()));
			cer.setImage(convertImageToBytes("http://103.185.75.110/~prodaccurategems/PRODUCT_9005/"+p.getImagename()));
			cer.setImage2(convertImageToBytes("http://103.185.75.110/~prodaccurategems/PRODUCT_9005/"+p.getBackImagename()));
			cer.setCreateDatetime(LocalDateTime.now());
			 certificateRepository.save(cer);
			 if(request.getOrderItemId()!=null) {
				Optional<OrderItem> iteam= orderItemRepository.findById(request.getOrderItemId());
				 if(iteam.isPresent()) {
					 OrderItem item=iteam.get();
					 item.setCertificateNo(cer.getNo());
					 orderItemRepository.save(item);
				 }
			 }
			object.put("request", cer);
			apiResponse.setData(object);
			apiResponse.setData(object);
			apiResponse.setStatusCode("true");
			apiResponse.setMessage("Certificate Generate Sucessfully");
		}else {
			
			apiResponse.setStatusCode("false");
			apiResponse.setMessage("Invalid Product id"+request.getProductId());
	
		}
		
		return apiResponse;
	}
	public static String generateNumber() {
	    SecureRandom random = new SecureRandom();
	    int number = 10000 + random.nextInt(90000);
	   return String.valueOf(number);
	}
public  void createProductQrCode(Product p,Certicate certicate) throws WriterException, IOException {
		
		
			 QRCodeWriter qrCodeWriter = new QRCodeWriter();
			 String data=certicate.getId().toString()+"&"+certicate.getData();
			 BitMatrix bitMatrix = qrCodeWriter.encode(data, BarcodeFormat.QR_CODE, 70,80);

		        ByteArrayOutputStream pngOutputStream = new ByteArrayOutputStream();
		        MatrixToImageWriter.writeToStream(bitMatrix, "PNG", pngOutputStream);
		        certicate.setQrCode(pngOutputStream.toByteArray());
		        
		        
		}
	public ApiResponse getCertificateByNo(String no) {
		ApiResponse apiResponse=new ApiResponse();
		Map<String,Object> object=new HashMap<String,Object>();
		Optional<Certicate> data=certificateRepository.findByNo(no);
		if(data.isPresent()) {
			object.put("details", data.get());
			apiResponse.setData(object);
			apiResponse.setStatusCode("200");
			apiResponse.setMessage("Found");
			return apiResponse;
		}
		apiResponse.setStatusCode("404");
		apiResponse.setMessage("Not Found");
		return apiResponse;
	}
		
	public ApiResponse getByAdmin(Long adminId) {
		ApiResponse apiResponse=new ApiResponse();
		Map<String,Object> object=new HashMap<String,Object>();
		List<Certicate> list=certificateRepository.findByAdminId(adminId);
		if(list.size()>0) {
			object.put("response", list);
			apiResponse.setStatusCode("true");
			apiResponse.setMessage("List Of Certificate");
			apiResponse.setData(object);
		}else {
			apiResponse.setStatusCode("false");
			apiResponse.setMessage("No  Certificate Found");
		
		}
		return apiResponse;
	}
	public ApiResponse getByUser(Long userId) {
		ApiResponse apiResponse=new ApiResponse();
		Map<String,Object> object=new HashMap<String,Object>();
		List<Certicate> list=certificateRepository.findByUserId(userId);
		if(list.size()>0) {
			object.put("response", list);
			apiResponse.setStatusCode("true");
			apiResponse.setMessage("List Of Certificate");
			apiResponse.setData(object);
		}else {
			apiResponse.setStatusCode("false");
			apiResponse.setMessage("No  Certificate Found");
		
		}
		return apiResponse;
	}
	   public ApiResponse validateToken(String token) {
		   ApiResponse apiResponse=new ApiResponse();
	        try {
	        	System.out.println("response"+token+"=="+BASE_URL+tokenURL+token);
		        
//	        	ResponseEntity<String> response =
//	        	        restTemplate.getForEntity(BASE_URL+tokenURL, String.class);
//	        	apiResponse.setMessage(response.getBody());
	        	
	        } catch (Exception e) {
	        	apiResponse.setStatusCode("401");
	        	apiResponse.setMessage("Not Validate Token");
	        }
	        return apiResponse;
	    }
	
	
}
