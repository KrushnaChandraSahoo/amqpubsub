package com.actmq.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Order implements Serializable{
	private static final long serialVersionUID = 1L;
    private Long orderId;
    private String user;
    private String product;
    private int quantity;
    private double price;
    private String status; // CREATED, PROCESSING, CANCELLED
    private LocalDateTime orderTime;
    
    
	public Long getOrderId() {
		return orderId;
	}
	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}
	public String getUser() {
		return user;
	}
	public void setUser(String user) {
		this.user = user;
	}
	public String getProduct() {
		return product;
	}
	public void setProduct(String product) {
		this.product = product;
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
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public LocalDateTime getOrderTime() {
		return orderTime;
	}
	public void setOrderTime(LocalDateTime orderTime) {
		this.orderTime = orderTime;
	}
	public Order() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Order(Long orderId, String user, String product, int quantity, double price, String status,
			LocalDateTime orderTime) {
		super();
		this.orderId = orderId;
		this.user = user;
		this.product = product;
		this.quantity = quantity;
		this.price = price;
		this.status = status;
		this.orderTime = orderTime;
	}

    // Constructors, getters, setters
}