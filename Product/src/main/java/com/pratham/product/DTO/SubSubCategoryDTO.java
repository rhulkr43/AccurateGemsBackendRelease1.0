package com.pratham.product.DTO;
public class SubSubCategoryDTO {

    private Long id;
    private String catId;
    private String catName;
    private String subcatId;
    private String subcatName;
    private String name;
    private String isActive;

    // Constructors
    public SubSubCategoryDTO() {
    }

    public SubSubCategoryDTO(Long id, String catId, String catName, String subcatId, String subcatName, String name, String isActive) {
        this.id = id;
        this.catId = catId;
        this.catName = catName;
        this.subcatId = subcatId;
        this.subcatName = subcatName;
        this.name = name;
        this.isActive = isActive;
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCatId() {
        return catId;
    }

    public void setCatId(String catId) {
        this.catId = catId;
    }

    public String getCatName() {
        return catName;
    }

    public void setCatName(String catName) {
        this.catName = catName;
    }

    public String getSubcatId() {
        return subcatId;
    }

    public void setSubcatId(String subcatId) {
        this.subcatId = subcatId;
    }

    public String getSubcatName() {
        return subcatName;
    }

    public void setSubcatName(String subcatName) {
        this.subcatName = subcatName;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIsActive() {
        return isActive;
    }

    public void setIsActive(String isActive) {
        this.isActive = isActive;
    }
}
