package com.pratham.product.DTO;

public class ApiAccessDTO {
	
	private Long UserId;
	private String token;
	public Long getUserId() {
		return UserId;
	}
	public void setUserId(Long userId) {
		UserId = userId;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}

}
