package com.pratham.order.Entity;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;

@Entity
@Table(name = "order_items")
public class OrderItem {
	@Id
    private Long id;
 	private String productName;
 	private int quantity;
 	@Transient
 	private int cquantity;
 	private String fine_weight;
 	
 	private double price;
    private long productId;
    private String tempproductId;
    private long userId;
    private String orderstatus;
    private LocalDateTime date_return;
    private LocalDateTime appoved_date;
    private LocalDateTime final_date;
    private String orderNumber;
    private String PerPice;
    private String PerGram;
    private String tempadminfineweight;
   private String totalCaratPrice;
   
   private String certificateNo;
   
	public String getCertificateNo() {
	return certificateNo;
}

public void setCertificateNo(String certificateNo) {
	this.certificateNo = certificateNo;
}

	public String getTempadminfineweight() {
	return tempadminfineweight;
}

public void setTempadminfineweight(String tempadminfineweight) {
	this.tempadminfineweight = tempadminfineweight;
}

	public String getTotalCaratPrice() {
	return totalCaratPrice;
}

public void setTotalCaratPrice(String totalCaratPrice) {
	this.totalCaratPrice = totalCaratPrice;
}

	public String getPerPice() {
		return PerPice;
	}

	public void setPerPice(String perPice) {
		PerPice = perPice;
	}

	public String getPerGram() {
		return PerGram;
	}

	public void setPerGram(String perGram) {
		PerGram = perGram;
	}

	

	@Transient
    private User adminUser;
    
    public String getFine_weight() {
		return fine_weight;
	}

	public void setFine_weight(String fine_weight) {
		this.fine_weight = fine_weight;
	}

	public String getOrderNumber() {
		return orderNumber;
	}
    
	public void setOrderNumber(String orderNumber) {
		this.orderNumber = orderNumber;
	}
	
	public LocalDateTime getFinal_date() {
		return final_date;
	}
	public void setFinal_date(LocalDateTime final_date) {
		this.final_date = final_date;
	}

	@Transient
    private User requestor;
    @Transient
    private String tempApproval="Approved";
    @Transient
    private String order1;
    @ManyToOne
    @JoinColumn(name = "order_id")
    @JsonIgnore
    private Order order;
    
    
    private String tempadminprice;
    
    
    
    
 
	public String getTempApproval() {
		return tempApproval;
	}
	public void setTempApproval(String tempApproval) {
		this.tempApproval = tempApproval;
	}
	public String getTempadminprice() {
		return tempadminprice;
	}
	public void setTempadminprice(String tempadminprice) {
		this.tempadminprice = tempadminprice;
	}
	public String getOrder1() {
		return order1;
	}
	public void setOrder1(String order1) {
		this.order1 = order1;
	}
	public Order getOrder() {
		return order;
	}
	public void setOrder(Order order) {
		this.order = order;
	}
	public User getAdminUser() {
		return adminUser;
	}
	
	public User getRequestor() {
		return requestor;
	}
	public void setRequestor(User requestor) {
		this.requestor = requestor;
	}
	public void setAdminUser(User adminUser) {
		this.adminUser = adminUser;
	}
	public String getTempproductId() {
		return tempproductId;
	}
	public void setTempproductId(String tempproductId) {
		this.tempproductId = tempproductId;
	}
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
