package com.shopping.service;

import java.time.LocalDate;
import java.util.Scanner;

import com.shopping.dao.OrderDAO;
import com.shopping.dto.Customer_Details;
import com.shopping.dto.Order_Details;

public class OrderService {
	
	Order_Details order_Details=new Order_Details();
	Customer_Details customer_Details=new Customer_Details();
	OrderDAO orderDAO=new OrderDAO();
	Scanner sc=new Scanner(System.in);
	
	public void getAllOrderDetails(int id,int pid,String address,int pquantity )
	{
		order_Details.setCustomerId(id);
		order_Details.setProductId(pid);
		//order_Details.setOrderAddress(address);
		order_Details.setOrderDate(LocalDate.now());
		order_Details.setOrderAddress(address);
		order_Details.setProductQuantity(pquantity);
		
		System.out.println("Select Address to deliver the product \n 1. "+order_Details.getOrderAddress()+" \n 2.change address");
		switch (sc.nextInt()) {
		case 1:order_Details.getOrderAddress();

		break;
		case 2:System.out.println("Enter new Address ");
		String naddress=sc.next();
		order_Details.setOrderAddress(naddress);

		break;

		default:
			break;
		}
		if(orderDAO.insertOrderDetails(order_Details))
		{
		System.out.println(order_Details);
		}
		else
		{
			System.out.println("server 500");
		}
	}

}
