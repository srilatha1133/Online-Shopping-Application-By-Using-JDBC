package com.shopping.service;

import java.time.LocalDate;
import java.util.Scanner;

import com.shopping.dao.PaymentDAO;
import com.shopping.dto.Customer_Details;
import com.shopping.dto.Payment_Details;

public class PaymentService {
	Scanner sc=new Scanner(System.in);
	Payment_Details payment_Details=new Payment_Details();
	PaymentDAO paymentDAO=new PaymentDAO();
	OrderService orderService=new OrderService();
	Customer_Details customer_Details=new Customer_Details();
	public void paymentProcessDetails(int id,double amount,int pid){
		payment_Details.setCustomerId(id);

		payment_Details.setPaymentDat(LocalDate.now());
		System.out.println("Enter \n 1.For UPI \n 2.Cash On Delivery \n 3.Debit \n 4.Net Banking \n 5.EMI");
		switch(sc.nextInt())
		{
		case 1:
			payment_Details.setPaymentType("UPI");
			payment_Details.setPaymentStatus("Payment successful");
			break;
		case 2:
			payment_Details.setPaymentType("Cash On Delivery ");
			payment_Details.setPaymentStatus("Payment Under processing ");
			break;
		case 3:
			payment_Details.setPaymentType("Debit Card");
			payment_Details.setPaymentStatus("Payment successful");
			break;
		case 4:
			payment_Details.setPaymentType("Net Bnaking");
			payment_Details.setPaymentStatus("Payment successful");
			break;
		case 5:
			payment_Details.setPaymentType("EMI");
			payment_Details.setPaymentStatus("Payment under processing");
			break;
		default:
			System.out.println("invalid choice ");
		}
		System.out.println("enter amount ");
		double uamount=sc.nextDouble();
		if(uamount==amount)
		{
			payment_Details.setCustomerId(id);
			payment_Details.setPaymentDat(LocalDate.now());
			payment_Details.setProductId(pid);
			payment_Details.setAmount(uamount);
			//System.out.println(payment_Details);
			if(paymentDAO.insertPaymentDetails(payment_Details))
			{
				System.out.println("order placed successfully");
	
				
				
			}
			else
			{
				System.out.println("server error");
			}
		}
		else
		{
			System.out.println("invalid amount ");
		}


	}
}
