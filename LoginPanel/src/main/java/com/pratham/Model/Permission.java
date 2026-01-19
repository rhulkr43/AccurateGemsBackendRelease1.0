package com.pratham.Model;

import java.util.List;
import jakarta.persistence.*;

@Entity
public class Permission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private long userId;
    private String uploadTypeId;
    
    @Transient
    private List<UploadType> permission;
    
	public List<UploadType> getPermission() {
		return permission;
	}
	public void setPermission(List<UploadType> permission) {
		this.permission = permission;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public long getUserId() {
		return userId;
	}
	public void setUserId(long userId) {
		this.userId = userId;
	}
	public String getUploadTypeId() {
		return uploadTypeId;
	}
	public void setUploadTypeId(String uploadTypeId) {
		this.uploadTypeId = uploadTypeId;
	}
    
}
