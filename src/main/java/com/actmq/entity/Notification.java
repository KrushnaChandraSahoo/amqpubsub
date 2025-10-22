package com.actmq.entity;

import java.time.LocalDateTime;

public class Notification {
    private String type; // INVENTORY, BILLING, SHIPPING
    private String message;
    private LocalDateTime timestamp;
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public LocalDateTime getTimestamp() {
		return timestamp;
	}
	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}
	public Notification() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Notification(String type, String message, LocalDateTime timestamp) {
		super();
		this.type = type;
		this.message = message;
		this.timestamp = timestamp;
	}

    // Constructors, getters, setters
}