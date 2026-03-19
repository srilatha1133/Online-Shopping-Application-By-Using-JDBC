package com.shopping.service;
import java.util.*;

import java.util.Scanner;

import com.shopping.dao.CustomerDAO;
import com.shopping.dao.ProductDAO;
import com.shopping.dto.Cart_Details;
import com.shopping.dto.Customer_Details;
import com.shopping.dto.Payment_Details;
import com.shopping.dto.Product_Details;
import com.shopping.exception.CustomerDataInvalidException;

public class CustomerService {
	Scanner sc=new Scanner(System.in);
	CustomerDAO cdao=new CustomerDAO();
	List<Customer_Details> ls=cdao.selectAllCustomerDetails();
	Customer_Details customerDetails;
	ProductDAO produDao=new ProductDAO();
	ProductService productService=new ProductService();
	Product_Details proDetails=new Product_Details();
	CartService cartService=new CartService();
	PaymentService paymentService=new PaymentService();
	Payment_Details payment_Details=new Payment_Details();
	OrderService orderService=new OrderService();
	Cart_Details cart_Details=new Cart_Details();

	public void customerRegistration() {
		//Customer_Details customerDetails=new Customer_Details();
		System.out.println("Enter the Customer name ");
		String cname=sc.next();
		System.out.println("Enter the customer email id ");
		while(true)
		{
			String cemailid=sc.next();
			long emailcount=ls.stream().filter((customer)->customer.getCustomerEmail().equals(cemailid)).count();

			try
			{
				if(!cemailid.contains("@gmail.com"))
				{
					throw new CustomerDataInvalidException("Invalid Email id");
				}
				if(emailcount>0)
				{
					throw new CustomerDataInvalidException("Email id is already existed ");
				}

				else
				{
					customerDetails.setCustomerEmail(cemailid);
					break;
				}
			}
			catch (CustomerDataInvalidException e) {
				// TODO: handle exception
				System.out.println(e.getExceptionmsg());
				System.out.println("Re-Enter the email id ");
			}
		}


		System.out.println("Enter the mobile number ");
		while(true)
		{
			long cmobilenumber=sc.nextLong();

			long mobilecount=ls.stream().filter((customer)->customer.getCustometMobileNo()==(cmobilenumber)).count();

			try
			{
				if(!(cmobilenumber>=6000000000l&&cmobilenumber<=9999999999l))
				{
					throw new CustomerDataInvalidException("Invalid Mobile Number ");	
				}
				if(mobilecount>0)
				{
					throw new CustomerDataInvalidException("Mobile Number is already existed ");
				}

				else
				{
					customerDetails.setCustometMobileNo(cmobilenumber);
					break;
				}
			}
			catch(CustomerDataInvalidException e)
			{
				System.out.println(e.getExceptionmsg());
				System.out.println("Re- Enter the Customer mobile number ");
			}
		}
		System.out.println("Enter the customer Address ");
		String caddress=sc.next();
		System.out.println("etert the gender ");
		String gender=sc.next();
		System.out.println("Enter the password ");
		String cpassword=sc.next();

		customerDetails.setCustomerName(cname);

		customerDetails.setCustomerAddress(caddress);
		customerDetails.setCustomerGender(gender);

		customerDetails.setCustomerPassword(cpassword);

		if(cdao.insertCustomerDetails(customerDetails))
		{
			System.out.println("Registration Done ");
		}
		else
		{
			System.out.println("server 500");
		}

	}
	public void customerlogin()
	{
		
		System.out.println("Enter emai id or mobile number ");
		String emailOrmobile=sc.next();
		System.out.println("Enter the password");
		String password=sc.next();
		customerDetails=cdao.selectCustomerDetailsByUsingidOrMobileNumberAndPassword(emailOrmobile, password);
		{
			if(customerDetails!=null)
			{
				System.out.println("login successful ");
				if(customerDetails.getCustomerGender().equalsIgnoreCase("female"))
				{
					System.out.println("Hello miss : "+customerDetails.getCustomerName());
					customerOPeration();
				}
				if(customerDetails.getCustomerGender().equalsIgnoreCase("male"))
				{
					System.out.println("Hello mr : "+customerDetails.getCustomerName());	
					customerOPeration();
				}
			}
		}
	}
	public  void customerOPeration()
	{
		        
				System.out.println("Enter \n 1.For All Products \n 2.For cart Details \n 3.For Order Details ");
				switch (sc.nextInt()) 
				{
				case 1:
					System.out.println("All product Details ");
				List<Product_Details> allProductdetails=productService.allProductDetails();
				int i=1;
				for(Product_Details prodDetails:allProductdetails)
				{

					System.out.println("SL NO :"+i++);
					System.out.println("Product name : "+prodDetails.getProductName());
					System.out.println("product brand : "+prodDetails.getProductBrand());
					System.out.println("product price : "+prodDetails.getProductPrice());
					System.out.println("product m f date : "+prodDetails.getProductMFDate());
					System.out.println("product expiry date :"+prodDetails.getProductExDate());
					System.out.println("product category : "+prodDetails.getProductBrand());
					System.out.println("product Discount : "+prodDetails.getProductDiscount());
					System.out.println("******************************************************");
				}

				System.out.println("select serial number to cart or buy ");
				Product_Details prodDetails=allProductdetails.get(sc.nextInt()-1);

				System.out.println("Product name : "+prodDetails.getProductName());
				System.out.println("product brand : "+prodDetails.getProductBrand());
				System.out.println("product price : "+prodDetails.getProductPrice());
				System.out.println("product m f date : "+prodDetails.getProductMFDate());
				System.out.println("product expiry date :"+prodDetails.getProductExDate());
				System.out.println("product category : "+prodDetails.getProductBrand());
				System.out.println("product Discount : "+prodDetails.getProductDiscount());
				System.out.println("-----------------------------------------------------");
				System.out.println("Enter \n 1.Add the product to cart \n 2.TO Buy ");
				switch (sc.nextInt())
				{
				case 1:
					System.out.println("Add the product to cart ");
					System.out.println("Enter the product Quantity ");
					int qunatity=sc.nextInt();
					Cart_Details cartDetails=new Cart_Details();
					cartDetails.setCutomerId(customerDetails.getCustomerId());
					cartDetails.setProductId(prodDetails.getProductId());
					cartDetails.setProductQuantity(qunatity);
					cartService.addCartDetails(cartDetails);
				

				break;
				case 2:System.out.println("To buy ");
				System.out.println("ente the quantity ");
				int quantity=sc.nextInt();
				double discountPriceForSingleProduct = prodDetails.getProductPrice()- (prodDetails.getProductPrice() * prodDetails.getProductDiscount() / 100);
				double totalPrice = discountPriceForSingleProduct * quantity;
				System.out.println("************ --------------- ************");
				System.out.println("Product name : "+prodDetails.getProductName());
				System.out.println("product brand : "+prodDetails.getProductBrand());
				System.out.println("product price : "+prodDetails.getProductPrice());
				System.out.println("Total cost : "+(prodDetails.getProductPrice()*quantity));
				System.out.println("product Discount :"+prodDetails.getProductDiscount());
				System.out.println("Discounted Price per single product  :" + discountPriceForSingleProduct);
				System.out.println("Quantity: " + quantity);
				System.out.println("Total Price should pay :" + totalPrice);
				System.out.println("***************************************");
				paymentService.paymentProcessDetails(customerDetails.getCustomerId(),totalPrice,prodDetails.getProductId());
				orderService.getAllOrderDetails(customerDetails.getCustomerId(),prodDetails.getProductId(),customerDetails.getCustomerAddress(),quantity);
				
				break;

				default:
					break;
				}

				break;
				case 2:System.out.println("Cart Details ");
				List<Cart_Details> list=cartService.allCartDetails();
				for(Cart_Details cartDetails:list)
				{
					System.out.println("cart id : "+cartDetails.getCartId());
					System.out.println("Customer Id : "+cartDetails.getCutomerId());
					System.out.println("Product id  : "+cartDetails.getProductId());
					System.out.println("product Qunatity : "+cartDetails.getProductQuantity());
					System.out.println("-------------------------------------------------------");
				}
				
				break;
				case 3:System.out.println("Order Details ");
				break;

				default:System.out.println("Invalid choice");
				break;
				}


			}
			
		

	}

