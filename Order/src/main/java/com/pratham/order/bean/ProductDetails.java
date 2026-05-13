package com.pratham.order.bean;

import com.pratham.order.Entity.Product;

public class ProductDetails {
    private int id;
    private double price;
    private Product product;
    private int productId;
    private String productImage;
    private String productIsApproval;
    private String productName;
    private ProductOwner productowner;
    private String productuserId;
    private String tempProductId;
    
    private int quantity;
    private int userId;
    
    
	public String getTempProductId() {
		return tempProductId;
	}
	public void setTempProductId(String tempProductId) {
		this.tempProductId = tempProductId;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public Product getProduct() {
		return product;
	}
	public void setProduct(Product product) {
		this.product = product;
	}
	public int getProductId() {
		return productId;
	}
	public void setProductId(int productId) {
		this.productId = productId;
	}
	public String getProductImage() {
		return productImage;
	}
	public void setProductImage(String productImage) {
		this.productImage = productImage;
	}
	public String getProductIsApproval() {
		return productIsApproval;
	}
	public void setProductIsApproval(String productIsApproval) {
		this.productIsApproval = productIsApproval;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public ProductOwner getProductowner() {
		return productowner;
	}
	public void setProductowner(ProductOwner productowner) {
		this.productowner = productowner;
	}
	public String getProductuserId() {
		return productuserId;
	}
	public void setProductuserId(String productuserId) {
		this.productuserId = productuserId;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}

    // Getters and Setters
}
