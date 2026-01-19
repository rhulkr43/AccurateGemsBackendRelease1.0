package com.pratham.Approval.Utills;

import java.util.HashMap;
import java.util.Map;

public class ApiResponse {
	private boolean status;
	private String message;
	private Map<String,Object> data=new HashMap<String,Object>();
	public boolean isStatus() {
		return status;
	}
	public void setStatus(boolean status) {
		this.status = status;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public Map<String, Object> getData() {
		return data;
	}
	public void setData(Map<String, Object> data) {
		this.data = data;
	}

}
