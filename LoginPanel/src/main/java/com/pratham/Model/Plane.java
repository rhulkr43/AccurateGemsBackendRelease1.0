package com.pratham.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Plane {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int durationDays;
    private double price;

    private boolean createUser;
    private boolean uploadForm;
    private boolean fullFormAccess;
    private boolean sharingEnabled;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getDurationDays() {
		return durationDays;
	}
	public void setDurationDays(int durationDays) {
		this.durationDays = durationDays;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public boolean isCreateUser() {
		return createUser;
	}
	public void setCreateUser(boolean createUser) {
		this.createUser = createUser;
	}
	public boolean isUploadForm() {
		return uploadForm;
	}
	public void setUploadForm(boolean uploadForm) {
		this.uploadForm = uploadForm;
	}
	public boolean isFullFormAccess() {
		return fullFormAccess;
	}
	public void setFullFormAccess(boolean fullFormAccess) {
		this.fullFormAccess = fullFormAccess;
	}
	public boolean isSharingEnabled() {
		return sharingEnabled;
	}
	public void setSharingEnabled(boolean sharingEnabled) {
		this.sharingEnabled = sharingEnabled;
	}
    
    
}
