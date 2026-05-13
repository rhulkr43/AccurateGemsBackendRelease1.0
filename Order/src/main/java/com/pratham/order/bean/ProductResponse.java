package com.pratham.order.bean;

import java.util.List;

import com.pratham.order.Entity.Order;

public class ProductResponse {
    private List<ProductDetails> product;
    private Order order;
	public List<ProductDetails> getProduct() {
		return product;
	}
	public void setProduct(List<ProductDetails> product) {
		this.product = product;
	}
	public Order getOrder() {
		return order;
	}
	public void setOrder(Order order) {
		this.order = order;
	}

    // Getters and Setters
}
