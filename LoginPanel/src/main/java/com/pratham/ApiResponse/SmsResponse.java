package com.pratham.ApiResponse;

import com.fasterxml.jackson.annotation.JsonProperty;

public class SmsResponse {
	@JsonProperty("Status")
    private String status;

    @JsonProperty("Details")
    private String details;

    @JsonProperty("OTP")
    private String otp;
    
    public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getDetails() {
		return details;
	}

	public void setDetails(String details) {
		this.details = details;
	}

	public String getOtp() {
		return otp;
	}

	public void setOtp(String otp) {
		this.otp = otp;
	}

	@Override
    public String toString() {
        return "OtpResponse{" +
                "status='" + status + '\'' +
                ", details='" + details + '\'' +
                ", otp='" + otp + '\'' +
                '}';
    }
}
