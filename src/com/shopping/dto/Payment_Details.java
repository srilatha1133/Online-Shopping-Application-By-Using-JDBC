package com.shopping.dto;

import java.io.Serializable;
import java.time.LocalDate;

public class Payment_Details implements Serializable{
	private int paymentId;
	private int customerId;
	private int productId;
	private String paymentType;
	private String paymentStatus;
	private double amount;
	private LocalDate paymentDat;
	public Payment_Details() {
		// TODO Auto-generated constructor stub
	}
	public Payment_Details(int paymentId, int customerId,int productId, String paymentType, String paymentStatus, double amount,
			LocalDate paymentDat) {
		super();
		this.paymentId = paymentId;
		this.customerId = customerId;
		this.productId=productId;
		this.paymentType = paymentType;
		this.paymentStatus = paymentStatus;
		this.amount = amount;
		this.paymentDat = paymentDat;
	}
	public int getPaymentId() {
		return paymentId;
	}
	public void setPaymentId(int paymentId) {
		this.paymentId = paymentId;
	}
	public int getCustomerId() {
		return customerId;
	}
	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}
	public String getPaymentType() {
		return paymentType;
	}
	public void setPaymentType(String paymentType) {
		this.paymentType = paymentType;
	}
	public String getPaymentStatus() {
		return paymentStatus;
	}
	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public LocalDate getPaymentDat() {
		return paymentDat;
	}
	public void setPaymentDat(LocalDate paymentDat) {
		this.paymentDat = paymentDat;
	}
	
	public int getProductId() {
		return productId;
	}
	public void setProductId(int productId) {
		this.productId = productId;
	}
	@Override
	public String toString() {
		return "Payment_Details [paymentId=" + paymentId + ", customerId=" + customerId + ", productId=" + productId
				+ ", paymentType=" + paymentType + ", paymentStatus=" + paymentStatus + ", amount=" + amount
				+ ", paymentDat=" + paymentDat + "]";
	}
	
	
}
