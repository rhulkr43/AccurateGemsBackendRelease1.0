package com.advance.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="advance_payment")
public class PaymentAdvance {

	 @Id
	      private Long id;
	 	private Long userId;
	 	private Long adminId;
	 	private String fine;
	 	private String cash;
	 	private String comment;
	 	private LocalDateTime createdDate;
	 	
		public String getComment() {
			return comment;
		}
		public void setComment(String comment) {
			this.comment = comment;
		}
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public Long getUserId() {
			return userId;
		}
		public void setUserId(Long userId) {
			this.userId = userId;
		}
		public Long getAdminId() {
			return adminId;
		}
		public void setAdminId(Long adminId) {
			this.adminId = adminId;
		}
		public String getFine() {
			return fine;
		}
		public void setFine(String fine) {
			this.fine = fine;
		}
		public String getCash() {
			return cash;
		}
		public void setCash(String cash) {
			this.cash = cash;
		}
		public LocalDateTime getCreatedDate() {
			return createdDate;
		}
		public void setCreatedDate(LocalDateTime createdDate) {
			this.createdDate = createdDate;
		}
	 
	 	
}
