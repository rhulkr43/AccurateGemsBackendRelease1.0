package com.certificate.certificate.Controller;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.certificate.certificate.Response.ApiResponse;
import com.certificate.certificate.dto.CertificateRequest;
import com.certificate.certificate.service.CertificateService;
import com.google.zxing.WriterException;

@RestController
public class CertificateController {

	@Autowired
	private CertificateService certificateService;
	
	@GetMapping("/{token}")
	public  ApiResponse getResponse(@PathVariable("token") String token) {
		return certificateService.validateToken(token);
	}
	
	@PostMapping("/generate")
	public ApiResponse generateCertificate(@RequestBody CertificateRequest request) throws IOException, WriterException {
	    return certificateService.GenerateCertificateRequest(request);
	}
	
	@GetMapping("/getByUser/{userId}")
	public ApiResponse getCertificateByUserId(@PathVariable("userId") Long userId) {
	    return certificateService.getByUser(userId);
	}
	@GetMapping("/getByAdmin/{adminId}")
	public ApiResponse getCertificateByAdmin(@PathVariable("adminId") Long adminId) {
	    return certificateService.getByAdmin(adminId);
	}
	@GetMapping("/getCertificateByNo/{no}")
	public ApiResponse getCertificateByNo(@PathVariable("no") String no) {
	    return certificateService.getCertificateByNo(no);
	}
	@GetMapping("/getCertificateByProductIdAndAdminId/{ProductId}/{adminId}")
	public ApiResponse getCertificateByProductIdAndAdminId(@PathVariable("adminId") Long adminId) {
	    return certificateService.getByAdmin(adminId);
	}
	
	
}
