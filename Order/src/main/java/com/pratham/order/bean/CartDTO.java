package com.pratham.order.bean;

import java.util.List;

public class CartDTO {
	
	private List<OrderItemDTO> order;

    public List<OrderItemDTO> getOrder() {
        return order;
    }

    public void setOrder(List<OrderItemDTO> order) {
        this.order = order;
    }

    public static class OrderItemDTO {
        private int id;
        private double price;
        private int productId;
        private String productImage;
        private String productIsApproval;
        private String productName;
        private int quantity;
        private int userId;

        // Getters and setters

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        public int getProductId() {
            return productId;
        }

        public void setProductId(int productId) {
            this.productId = productId;
        }

        public String getProductImage() {
            return productImage;
        }

        public void setProductImage(String productImage) {
            this.productImage = productImage;
        }

        public String getProductIsApproval() {
            return productIsApproval;
        }

        public void setProductIsApproval(String productIsApproval) {
            this.productIsApproval = productIsApproval;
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

        public int getUserId() {
            return userId;
        }

        public void setUserId(int userId) {
            this.userId = userId;
        }
    }
}
