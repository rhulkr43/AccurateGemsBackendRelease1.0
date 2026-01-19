package com.pratham.order.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;

@Entity
public class OrderPayment {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	private String totalamount;
	private String payamount;
	private Long orderId;
	private Long userId;
	private Long adminId;
	private Long tempadminId;
	private String remaningamount;
	private LocalDateTime pay_date;
	private String paymentMode;
	private String comment;
	private String fineWeight;
	private String fineprice;
	private String payfineWeight;
	private String remainfineWeight;
	private String temppayfineWeight;
	private String tempremainfineWeight;
	
	@Transient
	private String status;
	@Transient
	private String orderNumber;
	
	
	public String getOrderNumber() {
		return orderNumber;
	}

	public void setOrderNumber(String orderNumber) {
		this.orderNumber = orderNumber;
	}

	public String getRemainfineWeight() {
		return remainfineWeight;
	}

	public void setRemainfineWeight(String remainfineWeight) {
		this.remainfineWeight = remainfineWeight;
	}
	@Transient
	private Order order;
	
	
	public String getFineWeight() {
		return fineWeight;
	}

	public String getTemppayfineWeight() {
		return temppayfineWeight;
	}

	public void setTemppayfineWeight(String temppayfineWeight) {
		this.temppayfineWeight = temppayfineWeight;
	}

	public String getTempremainfineWeight() {
		return tempremainfineWeight;
	}

	@Override
	public String toString() {
		return "OrderPayment [id=" + id + ", totalamount=" + totalamount + ", payamount=" + payamount + ", orderId="
				+ orderId + ", userId=" + userId + ", adminId=" + adminId + ", tempadminId=" + tempadminId
				+ ", remaningamount=" + remaningamount + ", pay_date=" + pay_date + ", paymentMode=" + paymentMode
				+ ", comment=" + comment + ", fineWeight=" + fineWeight + ", fineprice=" + fineprice
				+ ", payfineWeight=" + payfineWeight + ", remainfineWeight=" + remainfineWeight + ", temppayfineWeight="
				+ temppayfineWeight + ", tempremainfineWeight=" + tempremainfineWeight + ", status=" + status
				+ ", order=" + order + "]";
	}

	public void setTempremainfineWeight(String tempremainfineWeight) {
		this.tempremainfineWeight = tempremainfineWeight;
	}

	public void setFineWeight(String fineWeight) {
		this.fineWeight = fineWeight;
	}

	public String getPayfineWeight() {
		return payfineWeight;
	}

	public void setPayfineWeight(String payfineWeight) {
		this.payfineWeight = payfineWeight;
	}

	public String getFineprice() {
		return fineprice;
	}

	public void setFineprice(String fineprice) {
		this.fineprice = fineprice;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public Long getId() {
		return id;
	}
	
	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public Order getOrder() {
		return order;
	}

	public void setOrder(Order order) {
		this.order = order;
	}

	public Long getAdminId() {
		return adminId;
	}

	public void setAdminId(Long adminId) {
		this.adminId = adminId;
	}

	public Long getTempadminId() {
		return tempadminId;
	}

	public void setTempadminId(Long tempadminId) {
		this.tempadminId = tempadminId;
	}

	public void setId(Long id) {
		this.id = id;
	}
	public String getTotalamount() {
		return totalamount;
	}
	public void setTotalamount(String totalamount) {
		this.totalamount = totalamount;
	}
	public String getPayamount() {
		return payamount;
	}
	public void setPayamount(String payamount) {
		this.payamount = payamount;
	}
	public Long getOrderId() {
		return orderId;
	}
	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}
	public String getRemaningamount() {
		return remaningamount;
	}
	public void setRemaningamount(String remaningamount) {
		this.remaningamount = remaningamount;
	}
	public LocalDateTime getPay_date() {
		return pay_date;
	}
	public void setPay_date(LocalDateTime pay_date) {
		this.pay_date = pay_date;
	}
	
}
