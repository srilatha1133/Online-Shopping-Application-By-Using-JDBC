package com.shopping.dto;

import java.io.Serializable;

public class Cart_Details implements Serializable {
	private int cartId;
	private int productId;
	private int cutomerId;
	private int productQuantity;
	
	public Cart_Details() {
		// TODO Auto-generated constructor stub
	}

	public Cart_Details(int cartId, int productId, int cutomerId, int productQuantity) {
		super();
		this.cartId = cartId;
		this.productId = productId;
		this.cutomerId = cutomerId;
		this.productQuantity = productQuantity;
	}

	public int getCartId() {
		return cartId;
	}

	public void setCartId(int cartId) {
		this.cartId = cartId;
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public int getCutomerId() {
		return cutomerId;
	}

	public void setCutomerId(int cutomerId) {
		this.cutomerId = cutomerId;
	}

	public int getProductQuantity() {
		return productQuantity;
	}

	public void setProductQuantity(int productQuantity) {
		this.productQuantity = productQuantity;
	}

	@Override
	public String toString() {
		return "Cart_Details \n cartId=" + cartId + "\n productId=" + productId + "\n cutomerId=" + cutomerId
				+ "\n  productQuantity=" + productQuantity + "]";
	}
	

}
