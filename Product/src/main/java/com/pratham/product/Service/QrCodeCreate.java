package com.pratham.product.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.pratham.product.Entity.Product;
import com.pratham.product.Repository.ImageRepository;

@Service
public class QrCodeCreate {

	@Autowired
	private ImageRepository imageRepository;
	
	public  void createProductQrCode(Product p) throws WriterException, IOException {
		
		Optional<Product> product=imageRepository.findById(p.getId());
		if(product.isPresent()) {
			 QRCodeWriter qrCodeWriter = new QRCodeWriter();
			 String data=p.getId().toString()+"&"+p.getCreatedBy();
			 BitMatrix bitMatrix = qrCodeWriter.encode(data, BarcodeFormat.QR_CODE, 70,80);

		        ByteArrayOutputStream pngOutputStream = new ByteArrayOutputStream();
		        MatrixToImageWriter.writeToStream(bitMatrix, "PNG", pngOutputStream);
		        p.setQrCode(pngOutputStream.toByteArray());
		        imageRepository.save(p);
		        
		}
		
		
	}
	
public  void QrCodeGenerate() throws WriterException, IOException {
		
		List<Product> product=imageRepository.findAll();
		if(product.size()>0) {
			product.forEach((p)->{
				 QRCodeWriter qrCodeWriter = new QRCodeWriter();
				 String data=p.getId().toString()+"&"+p.getCreatedBy();
				 BitMatrix bitMatrix = null;
				try {
					bitMatrix = qrCodeWriter.encode(data, BarcodeFormat.QR_CODE, 70,80);
				} catch (WriterException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

			        ByteArrayOutputStream pngOutputStream = new ByteArrayOutputStream();
			        try {
						MatrixToImageWriter.writeToStream(bitMatrix, "PNG", pngOutputStream);
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
			        p.setQrCode(pngOutputStream.toByteArray());
			        imageRepository.save(p);
			});
			
		        
		}
		
		
	}
}
