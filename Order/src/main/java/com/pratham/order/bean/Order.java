package com.pratham.order.bean;

public class Order {
    private String address;
    private int approvaldays;
    private String comment;
    private String orderType;
    private String fullname;
    private String paymenttype;
    private String phoneNumber;
    private int productuserId;
    private int totalquantity;
    private int userId;
    private String tempproductId;
    

	public String getTempproductId() {
		return tempproductId;
	}
	public void setTempproductId(String tempproductId) {
		this.tempproductId = tempproductId;
	}
	public String getOrderType() {
		return orderType;
	}
	public void setOrderType(String orderType) {
		this.orderType = orderType;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public int getApprovaldays() {
		return approvaldays;
	}
	public void setApprovaldays(int approvaldays) {
		this.approvaldays = approvaldays;
	}
	public String getComment() {
		return comment;
	}
	public void setComment(String comment) {
		this.comment = comment;
	}
	public String getFullname() {
		return fullname;
	}
	public void setFullname(String fullname) {
		this.fullname = fullname;
	}
	public String getPaymenttype() {
		return paymenttype;
	}
	public void setPaymenttype(String paymenttype) {
		this.paymenttype = paymenttype;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public int getProductuserId() {
		return productuserId;
	}
	public void setProductuserId(int productuserId) {
		this.productuserId = productuserId;
	}
	public int getTotalquantity() {
		return totalquantity;
	}
	public void setTotalquantity(int totalquantity) {
		this.totalquantity = totalquantity;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}

    // Getters and Setters
}

