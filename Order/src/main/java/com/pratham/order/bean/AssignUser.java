package com.pratham.order.bean;

import com.pratham.order.Entity.User;

public class AssignUser {

	private User requestor;
	private Long requestorId;
	
	private User Tempadmin;
	private Long tempadminId;
	private User ProductUser;
	private Long productUserId;
	private Long productId;
	
	public Long getRequestorId() {
		return requestorId;
	}
	public void setRequestorId(Long requestorId) {
		this.requestorId = requestorId;
	}
	public Long getTempadminId() {
		return tempadminId;
	}
	public void setTempadminId(Long tempadminId) {
		this.tempadminId = tempadminId;
	}
	public Long getProductUserId() {
		return productUserId;
	}
	public void setProductUserId(Long productUserId) {
		this.productUserId = productUserId;
	}
	public Long getProductId() {
		return productId;
	}
	public void setProductId(Long productId) {
		this.productId = productId;
	}
	public User getRequestor() {
		return requestor;
	}
	public void setRequestor(User requestor) {
		this.requestor = requestor;
	}
	public User getTempadmin() {
		return Tempadmin;
	}
	public void setTempadmin(User tempadmin) {
		Tempadmin = tempadmin;
	}
	public User getProductUser() {
		return ProductUser;
	}
	public void setProductUser(User productUser) {
		ProductUser = productUser;
	}
	
	
}
