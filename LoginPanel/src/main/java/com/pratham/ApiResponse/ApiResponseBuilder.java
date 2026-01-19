package com.pratham.ApiResponse;

import java.util.HashMap;
import java.util.Map;

public class ApiResponseBuilder {
	   private ApiResponseBuilder() {}

	    public static ApiResponse build(boolean status, String message, Object data) {
	        ApiResponse response = new ApiResponse();
	        Map<String, Object> map = new HashMap<>();
	        if (data != null) {
	            map.put("data", data);
	        }
	        response.setStatus(status);
	        response.setMessage(message);
	        response.setData(map);
	        return response;
	    }
}
