package com.pratham.DTO;

import java.util.List;

import com.pratham.Model.User;

public class SupilerDTOList {
	private Long supilerId;
    private String supilerName;
    private List<String> productNames;
    private User supiler;
	public Long getSupilerId() {
		return supilerId;
	}
	public void setSupilerId(Long supilerId) {
		this.supilerId = supilerId;
	}
	public String getSupilerName() {
		return supilerName;
	}
	public void setSupilerName(String supilerName) {
		this.supilerName = supilerName;
	}
	public List<String> getProductNames() {
		return productNames;
	}
	public void setProductNames(List<String> productNames) {
		this.productNames = productNames;
	}
	public User getSupiler() {
		return supiler;
	}
	public void setSupiler(User supiler) {
		this.supiler = supiler;
	}
    
}
