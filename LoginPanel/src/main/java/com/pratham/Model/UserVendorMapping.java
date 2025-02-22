package com.pratham.Model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class UserVendorMapping {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
	private long id;
	@Column(name="user_id")
	private long userId;
	@Column(name="vendor_id")
	private long VendorId;
	@Column(name="product_access_type")
	private String productType;
	@Column(name="created_Date")
	private LocalDateTime createddate=LocalDateTime.now();
	@Column(name="status")
	private boolean accessstatus;
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public long getUserId() {
		return userId;
	}
	public void setUserId(long userId) {
		this.userId = userId;
	}
	public long getVendorId() {
		return VendorId;
	}
	public void setVendorId(long vendorId) {
		VendorId = vendorId;
	}
	public String getProductType() {
		return productType;
	}
	public void setProductType(String productType) {
		this.productType = productType;
	}
	public LocalDateTime getCreateddate() {
		return createddate;
	}
	public void setCreateddate(LocalDateTime createddate) {
		this.createddate = createddate;
	}
	public boolean isAccessstatus() {
		return accessstatus;
	}
	public void setAccessstatus(boolean accessstatus) {
		this.accessstatus = accessstatus;
	}
	
	
}
