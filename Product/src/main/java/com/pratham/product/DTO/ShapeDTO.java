package com.pratham.product.DTO;

import reactor.core.publisher.Mono;

public class ShapeDTO {

    private Long id;
    private String name;
    private String type;
    private String pimage;

    // Constructors
    public ShapeDTO() {
    }

    public ShapeDTO(Long id, String name, String type, String pimage) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.pimage = pimage;
    }

    // Getters & Setters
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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getPimage() {
        return pimage;
    }

    public void setPimage(String pimage) {
        this.pimage = pimage;
    }


}
