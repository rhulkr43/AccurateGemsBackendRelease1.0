package com.advance;

public class TokenRequest {

	private Long paymentId;
	private String tokenId;
	private Long orderItem;
	
	public Long getOrderItem() {
		return orderItem;
	}
	public void setOrderItem(Long orderItem) {
		this.orderItem = orderItem;
	}
	public Long getPaymentId() {
		return paymentId;
	}
	public void setPaymentId(Long paymentId) {
		this.paymentId = paymentId;
	}
	public String getTokenId() {
		return tokenId;
	}
	public void setTokenId(String tokenId) {
		this.tokenId = tokenId;
	}
	

}
