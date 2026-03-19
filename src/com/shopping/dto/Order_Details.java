package com.shopping.dto;

import java.io.Serializable;
import java.time.LocalDate;

public class Order_Details implements Serializable {
	private int orderId;
	private int customerId;
	private int productId;
	private int productQuantity;
	private String orderAddress;
	private LocalDate orderDate;
	public Order_Details() {
		// TODO Auto-generated constructor stub
	}
	public Order_Details(int orderId, int customerId,int productId, int productQuantity, String orderAddress, LocalDate orderDate) {
		super();
		this.orderId = orderId;
		this.customerId = customerId;
		this.productId=productId;
		this.productQuantity = productQuantity;
		this.orderAddress = orderAddress;
		this.orderDate = orderDate;
	}
	public int getOrderId() {
		return orderId;
	}
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
	public int getCustomerId() {
		return customerId;
	}
	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}
	public int getProductQuantity() {
		return productQuantity;
	}
	public void setProductQuantity(int productQuantity) {
		this.productQuantity = productQuantity;
	}
	public String getOrderAddress() {
		return orderAddress;
	}
	public void setOrderAddress(String orderAddress) {
		this.orderAddress = orderAddress;
	}
	public LocalDate getOrderDate() {
		return orderDate;
	}
	public void setOrderDate(LocalDate orderDate) {
		this.orderDate = orderDate;
	}
	
	public int getProductId() {
		return productId;
	}
	public void setProductId(int productId) {
		this.productId = productId;
	}
	@Override
	public String toString() {
		return "Order_Details [orderId=" + orderId + ", customerId=" + customerId + ", productId=" + productId
				+ ", productQuantity=" + productQuantity + ", orderAddress=" + orderAddress + ", orderDate=" + orderDate
				+ "]";
	}
	

	

}
