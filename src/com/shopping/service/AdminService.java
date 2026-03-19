package com.shopping.service;

import java.util.Scanner;

import com.shopping.dao.AdminDAO;
import com.shopping.dto.Admin_Details;

public class AdminService {
	Scanner sc=new Scanner(System.in);
	Admin_Details adminDetails=new Admin_Details();
	AdminDAO adminDAO=new AdminDAO();
	ProductService productService=new ProductService();
	public void storeAdminDetails()
	{
		System.out.println("Enter the admin email ");
		String aEmail=sc.next();
		System.out.println("Enter the admin password ");
		String aPassword=sc.next();
		System.out.println("Enter the admin role ");
		String aRole=sc.next();
		adminDetails.setAdminEmailId(aEmail);
		adminDetails.setAdminPassWord(aPassword);
		adminDetails.setAdminRole(aRole);
		adminDAO.insertIntoAdminDetails(adminDetails);		



	}
	public void adminLogin()
	{
		System.out.println("Enter the admin email ");
		String aEmail=sc.next();
		System.out.println("Enter the admin password ");
		String aPassword=sc.next();
		//Admin_Details admin_Details=adminDAO.selectAdminDetailsByUsingPasswordAndEmai(aEmail, aPassword);
		//if(aEmail.equalsIgnoreCase(adminDetails.getAdminEmailId()) && aPassword.equalsIgnoreCase(adminDetails.getAdminPassWord()))
		if (adminDAO.selectAdminDetailsByUsingPasswordAndEmai(aEmail, aPassword))
		{  
			System.out.println("Enter \n 1.To insert Product Details \n 2.insert product details by using brand");
			switch (sc.nextInt()) 
			{
			case 1:
				System.out.println("Insert Product Detals ");
				productService.storeProductDetails();
				break;
			case 2:
				System.out.println("insert product details based on brands");
				productService.storeProductsByUsingBrand();
				break;

			default:
				System.out.println("Invalid choice");
				break;
			}

		}
		else
		{

		}


	}
}
