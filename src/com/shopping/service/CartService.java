package com.shopping.service;

import java.util.List;

import com.shopping.dao.CartDAO;
import com.shopping.dto.Cart_Details;

public class CartService {
	CartDAO cartDao=new CartDAO();
	
	public void addCartDetails(Cart_Details cartDetails)
	{
		if(cartDao.inserCartDetails(cartDetails))
		{
			System.out.println("product added to the cart ");
		}
		else
		{
			System.out.println("server error 500 ");
		}
		
	}
	public List<Cart_Details> allCartDetails()
	{
		List<Cart_Details> list=cartDao.getCartDetails();
		return list;
	}
	
}