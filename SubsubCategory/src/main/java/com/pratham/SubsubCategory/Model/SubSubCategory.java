package com.pratham.SubsubCategory.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="sub_sub_cat")
public class SubSubCategory {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
	
	@Column(name="cat_id")
	private String catId;
	@Column(name="cat_name")
	private String catName;
	@Column(name="sub_cat_id")
	private String subcatId;
	
	@Column(name="sub_cat_name")
	private String subcatName;
	
	@Column(name="name")
	private String name;
	
	@Column(name="refractive_index")
	private String RefractiveIndex;
	
	@Column(name="specific_gravity")
	private String SpecificGravity;
	
	@Column(name="Species")
	private String Species;
	
	@Column(name="Hardness")
	private String Hardness;
	
	@Column(name="isActive")
	private String isActive;

	public String getHardness() {
		return Hardness;
	}

	public void setHardness(String hardness) {
		Hardness = hardness;
	}

	public String getRefractiveIndex() {
		return RefractiveIndex;
	}

	public void setRefractiveIndex(String refractiveIndex) {
		RefractiveIndex = refractiveIndex;
	}

	public String getSpecificGravity() {
		return SpecificGravity;
	}

	public void setSpecificGravity(String specificGravity) {
		SpecificGravity = specificGravity;
	}

	public String getSpecies() {
		return Species;
	}

	public void setSpecies(String species) {
		Species = species;
	}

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

	public String getSubcatId() {
		return subcatId;
	}

	public void setSubcatId(String subcatId) {
		this.subcatId = subcatId;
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
	

	public String getCatName() {
		return catName;
	}

	public void setCatName(String catName) {
		this.catName = catName;
	}

	public String getSubcatName() {
		return subcatName;
	}

	public void setSubcatName(String subcatName) {
		this.subcatName = subcatName;
	}

	public void setIsActive(String isActive) {
		this.isActive = isActive;
	}

	public SubSubCategory() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}
