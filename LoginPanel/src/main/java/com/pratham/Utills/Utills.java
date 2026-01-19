package com.pratham.Utills;

import java.security.SecureRandom;
import java.util.Base64;

import org.springframework.stereotype.Component;

@Component
public class Utills {

	 public  static  String generateToken() {
		  SecureRandom random = new SecureRandom();
	        byte[] bytes = new byte[24]; // 24 bytes = 32 chars approx in Base64
	        random.nextBytes(bytes);

	        String token = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
	return token;
	 }

}
