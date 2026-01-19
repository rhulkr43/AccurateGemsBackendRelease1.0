package com.pratham.Bean;

import jakarta.persistence.Column;

public class Shape {
private Long id;
	private String name;
	private String type;
	
	@Column(name="pimage")
	private String pimage;
	


	public String getPimage() {
		return pimage;
	}
	public void setPimage(String pimage) {
		this.pimage = pimage;
	}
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

}
