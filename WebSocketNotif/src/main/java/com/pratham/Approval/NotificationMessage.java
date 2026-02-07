package com.pratham.Approval;

public class NotificationMessage {
    private String title;
    private String message;
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public NotificationMessage(String title, String message) {
		super();
		this.title = title;
		this.message = message;
	}
    
    
}
