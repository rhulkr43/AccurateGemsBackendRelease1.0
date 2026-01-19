package com.pratham.product.DTO;

public class SubCategoryDTO {

    private Long id;
    private Long catId;
    private String name;
    private String catName;
    private String isActive;

    // Constructors
    public SubCategoryDTO() {
    }

    public SubCategoryDTO(Long id, Long catId, String name, String catName, String isActive) {
        this.id = id;
        this.catId = catId;
        this.name = name;
        this.catName = catName;
        this.isActive = isActive;
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCatId() {
        return catId;
    }

    public void setCatId(Long catId) {
        this.catId = catId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCatName() {
        return catName;
    }

    public void setCatName(String catName) {
        this.catName = catName;
    }

    public String getIsActive() {
        return isActive;
    }

    public void setIsActive(String isActive) {
        this.isActive = isActive;
    }
}

