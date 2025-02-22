package com.pratham.order.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "order_items")
public class OrderItem {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 	private String productName;
 	private int quantity;
 	@Transient
 	private int cquantity;
 	private double price;
    private long productId;
    private long userId;
    private String orderstatus;
    private LocalDateTime date_return;
    private LocalDateTime appoved_date;
    
    
    
    public int getCquantity() {
		return cquantity;
	}
	public void setCquantity(int cquantity) {
		this.cquantity = cquantity;
	}
	@Transient
    private Product product;
    
	public LocalDateTime getDate_return() {
		return date_return;
	}
	public void setDate_return(LocalDateTime date_return) {
		this.date_return = date_return;
	}
	public LocalDateTime getAppoved_date() {
		return appoved_date;
	}
	public void setAppoved_date(LocalDateTime appoved_date) {
		this.appoved_date = appoved_date;
	}
	public String getOrderstatus() {
		return orderstatus;
	}
	public void setOrderstatus(String orderstatus) {
		this.orderstatus = orderstatus;
	}
	public Product getProduct() {
		return product;
	}
	public void setProduct(Product product) {
		this.product = product;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public long getProductId() {
		return productId;
	}
	public void setProductId(long productId) {
		this.productId = productId;
	}
	public long getUserId() {
		return userId;
	}
	public void setUserId(long userId) {
		this.userId = userId;
	}
	
    
    
}
