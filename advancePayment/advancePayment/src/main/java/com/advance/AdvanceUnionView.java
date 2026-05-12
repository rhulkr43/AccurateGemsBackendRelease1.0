package com.advance;

import java.time.LocalDateTime;
import java.time.LocalDateTime;

public class AdvanceUnionView {

    private Long id;
    private Long userId;
    private Long adminId;
    private String fine;
    private String cash;
    private String token;
    private String comment;
    private String status;
    private String deleteId;
    private LocalDateTime createdDate;
    private String confirmation;
	private LocalDateTime confirmationdate;

    public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public String getDeleteId() {
		return deleteId;
	}

	public void setDeleteId(String deleteId) {
		this.deleteId = deleteId;
	}

	public String getConfirmation() {
		return confirmation;
	}

	public void setConfirmation(String confirmation) {
		this.confirmation = confirmation;
	}

	public LocalDateTime getConfirmationdate() {
		return confirmationdate;
	}

	public void setConfirmationdate(LocalDateTime confirmationdate) {
		this.confirmationdate = confirmationdate;
	}

	// REQUIRED constructor (8 parameters)
    public AdvanceUnionView(Long id, Long userId, Long adminId,
                            String fine, String cash,
                            String token, String status,
                            LocalDateTime createdDate,
                            String confirmation,LocalDateTime confirmationdate,String comment) {
        this.id = id;
        this.userId = userId;
        this.adminId = adminId;
        this.fine = fine;
        this.cash = cash;
        this.token = token;
        this.status = status;
        this.createdDate = createdDate;
        this.confirmation=confirmation;
        this.confirmationdate=confirmationdate;
        this.comment=comment;
    }

    // Optional: default constructor
    public AdvanceUnionView() {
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

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public LocalDateTime getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}

    // getters and setters
    
}