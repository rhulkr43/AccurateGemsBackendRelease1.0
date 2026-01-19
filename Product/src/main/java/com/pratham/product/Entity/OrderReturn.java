package com.pratham.product.Entity;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;

@Entity
@Table(name = "return_items")
public class OrderReturn {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 	private Long productId;
 	private Long orderId;
 	private int quantity;
    private long productUserId;
    private long userId;
    private String status;
    public String orderNumber;
    public Long tempAdminUser;
    private LocalDateTime datereturn=LocalDateTime.now();
    @Transient
    private String total;
    @Transient
    private String order1;
    
    @Transient
    private User adminUser;
    
    
    
    
    public String getOrder1() {
		return order1;
	}
	public void setOrder1(String order1) {
		this.order1 = order1;
	}
	public Long getTempAdminUser() {
		return tempAdminUser;
	}
	public void setTempAdminUser(Long tempAdminUser) {
		this.tempAdminUser = tempAdminUser;
	}
	public String getTotal() {
		return total;
	}
	public void setTotal(String total) {
		this.total = total;
	}
	public LocalDateTime getDatereturn() {
		return datereturn;
	}
	public void setDatereturn(LocalDateTime datereturn) {
		this.datereturn = datereturn;
	}
	@Transient
    private User admin;
    @Transient
    private User requestor;
    @Transient
    private Product product;
    
    
	public String getOrderNumber() {
		return orderNumber;
	}
	public void setOrderNumber(String orderNumber) {
		this.orderNumber = orderNumber;
	}
	public User getAdmin() {
		return admin;
	}
	public void setAdmin(User admin) {
		this.admin = admin;
	}
	public User getRequestor() {
		return requestor;
	}
	public void setRequestor(User requestor) {
		this.requestor = requestor;
	}
	public Product getProduct() {
		return product;
	}
	public void setProduct(Product product) {
		this.product = product;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getProductId() {
		return productId;
	}
	public void setProductId(Long productId) {
		this.productId = productId;
	}
	public Long getOrderId() {
		return orderId;
	}
	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public long getProductUserId() {
		return productUserId;
	}
	public void setProductUserId(long productUserId) {
		this.productUserId = productUserId;
	}
	public long getUserId() {
		return userId;
	}
	public void setUserId(long userId) {
		this.userId = userId;
	}
    

}
