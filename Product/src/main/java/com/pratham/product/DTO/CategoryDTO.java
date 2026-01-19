package com.pratham.product.DTO;

import java.time.LocalDateTime;

public class CategoryDTO {

    private Long id;
    private String catName;
    private String catType;
    private String status;
    private LocalDateTime createdDate;
    private String userId;

    // Constructors
    public CategoryDTO() {
    }

    public CategoryDTO(Long id, String catName, String catType, String status, LocalDateTime createdDate, String userId) {
        this.id = id;
        this.catName = catName;
        this.catType = catType;
        this.status = status;
        this.createdDate = createdDate;
        this.userId = userId;
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCatName() {
        return catName;
    }

    public void setCatName(String catName) {
        this.catName = catName;
    }

    public String getCatType() {
        return catType;
    }

    public void setCatType(String catType) {
        this.catType = catType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
