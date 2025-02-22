package com.pratham.order.Entity;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

@Entity
@Table(name = "product_order")
public class Order {
@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private Long id;
	
    @Column(name = "order_number", nullable = false, unique = false)
    private String orderNumber=orderNumberGenerate();
  @Column(name = "order_type", nullable = false)
    private String orderType;
  @Column(name = "order_date", nullable = false)
    private LocalDateTime createdDate = LocalDateTime.now();
   @OneToMany(cascade = {CascadeType.ALL}, orphanRemoval = false)
    @JoinColumn(name = "order_id", nullable = false)
    private List<OrderItem> orderItems;
   @Column(name="user_id")
    private long userId;
   @Transient
   private User requestor;
   @Transient
   private User admin;
   @Column(name = "approval_date", nullable = true)
   private LocalDateTime approvedDate;
   @Column(name="approver_comment")
   private String approverComment;
   
    public String getApproverComment() {
	return approverComment;
}


public void setApproverComment(String approverComment) {
	this.approverComment = approverComment;
}


	public User getAdmin() {
	return admin;
}


public LocalDateTime getApprovedDate() {
		return approvedDate;
	}


	public void setApprovedDate(LocalDateTime approvedDate) {
		this.approvedDate = approvedDate;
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


	@Column(name="product_user_id")
   private long productuserId;
    private String comment;
    private int approvaldays;
    private int totalquantity;
    
    private String fullname;
    private String address;
    private String paymenttype;
    private String phoneNumber;
    
   public String getPhoneNumber() {
		return phoneNumber;
	}


	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}


public String getFullname() {
		return fullname;
	}


	public void setFullname(String fullname) {
		this.fullname = fullname;
	}


	public String getAddress() {
		return address;
	}


	public void setAddress(String address) {
		this.address = address;
	}


	public String getPaymenttype() {
		return paymenttype;
	}


	public void setPaymenttype(String paymenttype) {
		this.paymenttype = paymenttype;
	}


public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


public int getTotalquantity() {
		return totalquantity;
	}


	public void setTotalquantity(int totalquantity) {
		this.totalquantity = totalquantity;
	}


public String getComment() {
		return comment;
	}


	public void setComment(String comment) {
		this.comment = comment;
	}


	public int getApprovaldays() {
		return approvaldays;
	}


	public void setApprovaldays(int approvaldays) {
		this.approvaldays = approvaldays;
	}


private String status;
  
    
   public String getOrderNumber() {
	return orderNumber;
}


public void setOrderNumber(String orderNumber) {
	this.orderNumber = orderNumber;
}


public String getOrderType() {
	return orderType;
}


public void setOrderType(String orderType) {
	this.orderType = orderType;
}


public LocalDateTime getCreatedDate() {
	return createdDate;
}


public void setCreatedDate(LocalDateTime createdDate) {
	this.createdDate = createdDate;
}


public List<OrderItem> getOrderItems() {
	return orderItems;
}


public void setOrderItems(List<OrderItem> orderItems) {
	this.orderItems = orderItems;
}


public long getUserId() {
	return userId;
}


public void setUserId(long userId) {
	this.userId = userId;
}


public long getProductuserId() {
	return productuserId;
}


public void setProductuserId(long productuserId) {
	this.productuserId = productuserId;
}


public String getStatus() {
	return status;
}


public void setStatus(String status) {
	this.status = status;
}


public String orderNumberGenerate() {
	   Random random = new Random();
       long randomNumber = 1000000000L + (long)(random.nextDouble() * 9000000000L); // Ensure it's 10 digits
       
       return String.valueOf(randomNumber);
   }
}
