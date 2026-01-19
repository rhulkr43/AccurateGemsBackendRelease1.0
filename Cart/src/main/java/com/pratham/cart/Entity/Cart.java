package com.pratham.cart.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@Entity
@Table(name="cart")
public class Cart {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	 	private String productName;
	 	private int quantity;
	 	private double price;
	    private long productId;
	    private String productIsApproval;
	    private long userId;
	    private String  productImage;
	    private String productuserId;
	    private String tempProductId;
	    
	    @Transient 
	    private User productowner;
	    @Transient 
	    private Product product;
	    
		public String getTempProductId() {
			return tempProductId;
		}
		public void setTempProductId(String tempProductId) {
			this.tempProductId = tempProductId;
		}
		public User getProductowner() {
			return productowner;
		}
		public void setProductowner(User productowner) {
			this.productowner = productowner;
		}
		public Product getProduct() {
			return product;
		}
		public void setProduct(Product product) {
			this.product = product;
		}
		public String getProductuserId() {
			return productuserId;
		}
		public void setProductuserId(String productuserId) {
			this.productuserId = productuserId;
		}
		public String getProductIsApproval() {
			return productIsApproval;
		}
		public void setProductIsApproval(String productIsApproval) {
			this.productIsApproval = productIsApproval;
		}
		public Long getId() {
			return id;
		}
		public String getProductImage() {
			return productImage;
		}
		public void setProductImage(String productImage) {
			this.productImage = productImage;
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
