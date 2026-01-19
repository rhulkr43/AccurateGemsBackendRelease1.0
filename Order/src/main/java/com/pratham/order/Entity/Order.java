package com.pratham.order.Entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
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

   @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
   private List<OrderItem> orderItems = new ArrayList<>();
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
   private String tempproductId;
   private String tempadminprice;
   private String tempadminStatus = "Approved";
   private String totalpriceuser;
   private String paymentstatus="Pending";
   private LocalDateTime tempadminDate=LocalDateTime.now();
   public String getTotalpriceuser() {
	return totalpriceuser;
}


public void setTotalpriceuser(String totalpriceuser) {
	this.totalpriceuser = totalpriceuser;
}


	public String getPaymentstatus() {
	return paymentstatus;
}


public void setPaymentstatus(String paymentstatus) {
	this.paymentstatus = paymentstatus;
}


	public String getTempadminprice() {
	return tempadminprice;
}


public void setTempadminprice(String tempadminprice) {
	this.tempadminprice = tempadminprice;
}


	public String getApproverComment() {
	return approverComment;
}


public String getTempadminStatus() {
		return tempadminStatus;
	}


	public void setTempadminStatus(String tempadminStatus) {
		this.tempadminStatus = tempadminStatus;
	}


	public LocalDateTime getTempadminDate() {
		return tempadminDate;
	}


	public void setTempadminDate(LocalDateTime tempadminDate) {
		this.tempadminDate = tempadminDate;
	}


public String getTempproductId() {
		return tempproductId;
	}


	public void setTempproductId(String tempproductId) {
		this.tempproductId = tempproductId;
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
    @Transient
    private String totalprice;
    @Transient
    private String remaningamount;
    @Transient
    private String payamount;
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


public String getTotalprice() {
		return totalprice;
	}


	public void setTotalprice(String totalprice) {
		this.totalprice = totalprice;
	}


	public String getRemaningamount() {
		return remaningamount;
	}


	public void setRemaningamount(String remaningamount) {
		this.remaningamount = remaningamount;
	}


	public String getPayamount() {
		return payamount;
	}


	public void setPayamount(String payamount) {
		this.payamount = payamount;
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
