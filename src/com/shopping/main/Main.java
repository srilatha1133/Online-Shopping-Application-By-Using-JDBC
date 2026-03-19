package com.shopping.main;

import java.util.Scanner;

import com.shopping.service.AdminService;
import com.shopping.service.CustomerService;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CustomerService cs=new CustomerService();
		AdminService adminService=new AdminService();
		String choice="yes";
		Scanner sc=new Scanner(System.in);
//		String str="*****------******WELCOME TO a14_sHOPPING*****-----*****";
//		for(int i=0;i<=str.length()-1;i++)
//		{
//			try {
//				System.out.print(str.charAt(i));
//				Thread.sleep(1000);
//			} catch (InterruptedException e1) {
//				// TODO Auto-generated catch block
//				e1.printStackTrace();
//			}
//			
//		}
//		System.out.println("\n");

		do
		{
			System.out.println("Enter \n 1.Admin Login \n 2.Customer Registration \n 3.Customer Login ");
			int option=sc.nextInt();
			sc.nextLine();
			switch (option) {
			case 1:System.out.println("Admin Login ");
			//adminService.storeAdminDetails();
			adminService.adminLogin();

			break;
			case 2:System.out.println("Customer Registration");
			cs.customerRegistration();
			break;
			case 3:System.out.println("Customer login ");
			cs.customerlogin();
			break;

			default:System.out.println("Invalid choice");
			break;
			}
			System.out.println("Do you want to continue \n yes \n no");
			choice=sc.next();
			if(choice.equalsIgnoreCase("no"))
			{
				String s2="Thank you visit again";
				for(int i=0;i<s2.length();i++)
				{
					try {

						Thread.sleep(1000);
						System.out.print(s2.charAt(i));
					} catch (InterruptedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
				System.out.println();

			}


		}while(choice.equalsIgnoreCase("yes"));

	}

}
