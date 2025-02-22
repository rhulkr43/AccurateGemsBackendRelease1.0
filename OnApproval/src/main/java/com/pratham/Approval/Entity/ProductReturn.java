package com.pratham.Approval.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@Entity
@Table(name = "product_return")
public class ProductReturn {
	 @Id
	    @Column(name="return_id")
		@GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
	    @Column(name="approvalId")
	    private Long approvalId;
	    @Column(nullable = false)
	    private Double price;
	    private long remiderdays;
	    
	    private int quantity;
	    @Transient
	    Product product;
	    @Column(nullable = false)
	    private String customerName;
	    @Column(nullable = false)
	    private Long  userId;
	    private Long productId;
	    private Long  productUserId;
	    private String   productUsername;
	    @Column(nullable = true)
	   private String approvalMemoId;
	    
		@Column(nullable = false)
	    private LocalDateTime retrunDate=LocalDateTime.now();

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public Long getApprovalId() {
			return approvalId;
		}

		public void setApprovalId(Long approvalId) {
			this.approvalId = approvalId;
		}

		public Double getPrice() {
			return price;
		}

		public void setPrice(Double price) {
			this.price = price;
		}

		public long getRemiderdays() {
			return remiderdays;
		}

		public void setRemiderdays(long remiderdays) {
			this.remiderdays = remiderdays;
		}

		public int getQuantity() {
			return quantity;
		}

		public void setQuantity(int quantity) {
			this.quantity = quantity;
		}

		public Product getProduct() {
			return product;
		}

		public void setProduct(Product product) {
			this.product = product;
		}

		public String getCustomerName() {
			return customerName;
		}

		public void setCustomerName(String customerName) {
			this.customerName = customerName;
		}

		public Long getUserId() {
			return userId;
		}

		public void setUserId(Long userId) {
			this.userId = userId;
		}

		public Long getProductId() {
			return productId;
		}

		public void setProductId(Long productId) {
			this.productId = productId;
		}

		public Long getProductUserId() {
			return productUserId;
		}

		public void setProductUserId(Long productUserId) {
			this.productUserId = productUserId;
		}

		public String getProductUsername() {
			return productUsername;
		}

		public void setProductUsername(String productUsername) {
			this.productUsername = productUsername;
		}

		public String getApprovalMemoId() {
			return approvalMemoId;
		}

		public void setApprovalMemoId(String approvalMemoId) {
			this.approvalMemoId = approvalMemoId;
		}

		public LocalDateTime getRetrunDate() {
			return retrunDate;
		}

		public void setRetrunDate(LocalDateTime retrunDate) {
			this.retrunDate = retrunDate;
		}
		
}
