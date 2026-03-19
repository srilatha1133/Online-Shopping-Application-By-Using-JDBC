package com.shopping.service;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.shopping.dao.ProductDAO;
import com.shopping.dto.Product_Details;

public class ProductService {
	Scanner sc=new Scanner(System.in);
	Product_Details productDetails=new Product_Details();
	ProductDAO productDAO=new ProductDAO();

	public void storeProductDetails() {
		System.out.println("Enter the product name ");
		String pName=sc.next();
		System.out.println("Enter the product price ");
		double pPrice=sc.nextDouble();
		System.out.println("Enter the brand name ");
		String pbrand=sc.next();
		System.out.println("Enter the product manufacture date ");
		String pMFDate=sc.next();
		System.out.println("Enter the product expire date ");
		String pEXPDate=sc.next();
		System.out.println("Enter product quantity ");
		int pQuantity=sc.nextInt();
		System.out.println("Enter product category ");
		String pCategory=sc.next();
		System.out.println("Enter the product Discount ");
		double pDiscount=sc.nextDouble();
		productDetails.setProductName(pName);
		productDetails.setProductPrice(pPrice);
		productDetails.setProductBrand(pbrand);
		productDetails.setProductMFDate(Date.valueOf(pMFDate));
		productDetails.setProductExDate(Date.valueOf(pEXPDate));
		productDetails.setProductQuantity(pQuantity);
		productDetails.setProductCategory(pCategory);
		productDetails.setProductDiscount(pDiscount);
		productDAO.insertProductDetails(productDetails);
		

	}
	public void storeProductsByUsingBrand()
	{
		List<Product_Details> list=new ArrayList<Product_Details>();
		System.out.println("Enter the brand name : ");
		String pBrand=sc.next();
		System.out.println("Number Of Products under "+pBrand+" brand");
		int number=sc.nextInt();
		String num[]= {"first","second","third","fourth"};
		for(int i=0;i<number;i++)
		{
			System.out.println("Enter "+num[i]+" product Details");
			System.out.println("Enter the product name ");
			String pName=sc.next();
			System.out.println("Enter the product price ");
			double pPrice=sc.nextDouble();
			System.out.println("Enter the brand name ");
			String pbrand=sc.next();
			System.out.println("Enter the product manufacture date ");
			String pMFDate=sc.next();
			System.out.println("Enter the product expire date ");
			String pEXPDate=sc.next();
			System.out.println("Enter product quantity ");
			int pQuantity=sc.nextInt();
			System.out.println("Enter product category ");
			String pCategory=sc.next();
			System.out.println("Enter the product Discount ");
			double pDiscount=sc.nextDouble();
			productDetails.setProductName(pName);
			productDetails.setProductPrice(pPrice);
			productDetails.setProductBrand(pbrand);
			productDetails.setProductMFDate(Date.valueOf(pMFDate));
			productDetails.setProductExDate(Date.valueOf(pEXPDate));
			productDetails.setProductQuantity(pQuantity);
			productDetails.setProductCategory(pCategory);
			productDetails.setProductDiscount(pDiscount);
			list.add(productDetails);
			if(productDAO.insertMoreThanOneProduct(list))
			{
				System.out.println("product inserted successfully....");
			}
			else
			{
				System.out.println("server error 500");
			}
		}
		
	}
	public List<Product_Details > allProductDetails()
	{
		List<Product_Details> list=productDAO.getAllProductDetails();
		return list;
		
	}

}
