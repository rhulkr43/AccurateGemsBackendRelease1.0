package com.pratham.order.bean;

public interface PaymentSummary {
    Long getOrderId();
    Double getTotalAmount();
    Double getPayAmount();
    Double getFineWeight();
    Long getUserId();
    Long getAdminId();
}