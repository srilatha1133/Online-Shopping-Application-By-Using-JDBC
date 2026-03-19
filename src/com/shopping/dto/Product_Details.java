package com.shopping.dto;

import java.io.Serializable;
import java.sql.Date;

public class Product_Details implements Serializable{
	private int productId;
	private String productName;
	private String productBrand;
	private double productPrice;
	private Date productMFDate;
	private Date productExDate;
	private int productQuantity;
	private String productCategory;
	private double productDiscount;
	
	public Product_Details()
	{
		
	}

	public Product_Details(int productId, String productName,String productBrand, double productPrice, Date productMFDate,
			Date productExDate, int productQuantity, String productCategory, double productDiscount) {

		this.productId = productId;
		this.productName = productName;
		this.productBrand=productBrand;
		this.productPrice = productPrice;
		this.productMFDate = productMFDate;
		this.productExDate = productExDate;
		this.productQuantity = productQuantity;
		this.productCategory = productCategory;
		this.productDiscount = productDiscount;
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public double getProductPrice() {
		return productPrice;
	}

	public void setProductPrice(double productPrice) {
		this.productPrice = productPrice;
	}

	

	public Date getProductMFDate() {
		return productMFDate;
	}

	public void setProductMFDate(Date productMFDate) {
		this.productMFDate = productMFDate;
	}

	public java.sql.Date getProductExDate() {
		return productExDate;
	}

	public void setProductExDate(Date productExDate) {
		this.productExDate = productExDate;
	}

	public int getProductQuantity() {
		return productQuantity;
	}

	public void setProductQuantity(int productQuantity) {
		this.productQuantity = productQuantity;
	}

	public String getProductCategory() {
		return productCategory;
	}

	public void setProductCategory(String productCategory) {
		this.productCategory = productCategory;
	}

	public double getProductDiscount() {
		return productDiscount;
	}

	public void setProductDiscount(double productDiscount) {
		this.productDiscount = productDiscount;
	}
	

	public String getProductBrand() {
		return productBrand;
	}

	public void setProductBrand(String productBrand) {
		this.productBrand = productBrand;
	}

	@Override
	public String toString() {
		return "Product_Details \n productId=" + productId + "\n productName=" + productName + "\n productPrice="
				+ productPrice + "\n productMFDate=" + productMFDate + "\n productExDate=" + productExDate
				+ "\n productQuantity=" + productQuantity + "\n productCategory=" + productCategory + "\n productDiscount="
				+ productDiscount ;
	}
	
	
	 

}
