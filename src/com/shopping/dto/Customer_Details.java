package com.shopping.dto;

import java.io.Serializable;

public class Customer_Details implements Serializable{
	private int customerId;
	private String customerName;
	private String customerEmail;
	private long custometMobileNo;
	private String customerAddress;
	private String customerGender;
	private String customerPassword;
	
	public Customer_Details()
	{
		
	}
	
	public Customer_Details(int customerId, String customerName, String customerEmail, long custometMobileNo,
			String customerAddress, String customerGender,String customerPassword) {
		
		this.customerId = customerId;
		this.customerName = customerName;
		this.customerEmail = customerEmail;
		this.custometMobileNo = custometMobileNo;
		this.customerAddress = customerAddress;
		this.customerGender = customerGender;
		this.customerPassword=customerPassword;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCustomerEmail() {
		return customerEmail;
	}

	public void setCustomerEmail(String customerEmail) {
		this.customerEmail = customerEmail;
	}

	public long getCustometMobileNo() {
		return custometMobileNo;
	}

	public void setCustometMobileNo(long custometMobileNo) {
		this.custometMobileNo = custometMobileNo;
	}

	public String getCustomerAddress() {
		return customerAddress;
	}

	public void setCustomerAddress(String customerAddress) {
		this.customerAddress = customerAddress;
	}

	public String getCustomerGender() {
		return customerGender;
	}

	public void setCustomerGender(String customerGender) {
		this.customerGender = customerGender;
	}
	

	public String getCustomerPassword() {
		return customerPassword;
	}

	public void setCustomerPassword(String customerPassword) {
		this.customerPassword = customerPassword;
	}

	@Override
	public String toString() {
		return "Customer_Details \n customerId=" + customerId + "\n customerName=" + customerName + "\ncustomerEmail="
				+ customerEmail + "\ncustometMobileNo=" + custometMobileNo + "\n customerAddress=" + customerAddress
				+ "\n customerGender=" + customerGender +"\n customer password= "+customerPassword ;
	}
	
	

}
