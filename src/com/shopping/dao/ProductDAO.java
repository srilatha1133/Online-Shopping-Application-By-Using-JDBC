package com.shopping.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.xml.transform.Result;

import com.shopping.dto.Product_Details;
import com.shopping.util.JDBCConnection;

public class ProductDAO {
	private static final String insert="insert into product_details(Product_Name, Product_Brand, Product_Price, Product_M_F_Date, Product_Ex_Date, Product_Quantity, Product_Category, Product_Discount) values (?,?,?,?,?,?,?,?)";
	private static final String select="select * from product_details";
//	private static final String select2="select * from product_details where Product_Id=?";
	public boolean insertProductDetails(Product_Details proDetails) {
		// TODO Auto-generated method stub
		try {
			Connection connection=JDBCConnection.forMySqlConnection();
			PreparedStatement preparedStatement=connection.prepareStatement(insert);
			preparedStatement.setString(1,proDetails.getProductName());
			preparedStatement.setString(2, proDetails.getProductBrand());
			preparedStatement.setDouble(3,proDetails.getProductPrice());
			preparedStatement.setDate(4,proDetails.getProductMFDate());
			preparedStatement.setDate(5, proDetails.getProductExDate());
			preparedStatement.setInt(6, proDetails.getProductQuantity());
			preparedStatement.setString(7, proDetails.getProductCategory());
			preparedStatement.setDouble(8, proDetails.getProductDiscount());
			int res=preparedStatement.executeUpdate();
			if(res>0)
			{
				return true;
			}
			else
			{
				return false;
			}
			
			
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;

	}
	public boolean insertMoreThanOneProduct(List<Product_Details> listOfProducts) {
		try {
			Connection connection=JDBCConnection.forMySqlConnection();
			PreparedStatement preparedStatement=connection.prepareStatement(insert);
			for(Product_Details proDetails:listOfProducts)
			{
				preparedStatement.setString(1,proDetails.getProductName());
				preparedStatement.setString(2, proDetails.getProductBrand());
				preparedStatement.setDouble(3,proDetails.getProductPrice());
				preparedStatement.setDate(4,proDetails.getProductMFDate());
				preparedStatement.setDate(5, proDetails.getProductExDate());
				preparedStatement.setInt(6, proDetails.getProductQuantity());
				preparedStatement.setString(7, proDetails.getProductCategory());
				preparedStatement.setDouble(8, proDetails.getProductDiscount());
				preparedStatement.addBatch();
				
			}
			int[] results=preparedStatement.executeBatch();
			if(results.length!=0)
			{
				return true;
			}
			else
				
			{
				return false;
			}
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}
	public List<Product_Details> getAllProductDetails()
	{
		try {
			Connection connection=JDBCConnection.forMySqlConnection();
			PreparedStatement preparedStatement=connection.prepareStatement(select);
			ResultSet res=preparedStatement.executeQuery();
			List<Product_Details> listOfProd=new ArrayList<Product_Details>();
			if(res.isBeforeFirst())
			{
				while(res.next())
				{
					Product_Details productDetails=new Product_Details();
					productDetails.setProductId(res.getInt("Product_Id"));
					productDetails.setProductName(res.getString("Product_Name"));
					productDetails.setProductPrice(res.getDouble("Product_Price"));
					productDetails.setProductBrand(res.getString("Product_Brand"));
					productDetails.setProductMFDate(res.getDate("Product_M_F_Date"));
					productDetails.setProductExDate(res.getDate("Product_Ex_Date"));
					productDetails.setProductQuantity(res.getInt("Product_Quantity"));
					productDetails.setProductCategory(res.getString("Product_Category"));
					productDetails.setProductDiscount(res.getDouble("Product_Discount"));
					listOfProd.add(productDetails);
				}
				return listOfProd;
				
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
//	public List<Product_Details> getProductDetails(int pid)
//	{
//		try
//		{
//		Connection connection=JDBCConnection.forMySqlConnection();
//		PreparedStatement preparedStatement=connection.prepareStatement(select2);
//		ResultSet res=preparedStatement.executeQuery();
//		List<Product_Details> listOfProd1=new ArrayList<Product_Details>();
//		if(res.isBeforeFirst())
//		{
//			while(res.next())
//			{
//				Product_Details productDetails=new Product_Details();
//				productDetails.setProductId(res.getInt("Product_Id"));
//				productDetails.setProductName(res.getString("Product_Name"));
//				productDetails.setProductPrice(res.getDouble("Product_Price"));
//				productDetails.setProductBrand(res.getString("Product_Brand"));
//				productDetails.setProductMFDate(res.getDate("Product_M_F_Date"));
//				productDetails.setProductExDate(res.getDate("Product_Ex_Date"));
//				productDetails.setProductQuantity(res.getInt("Product_Quantity"));
//				productDetails.setProductCategory(res.getString("Product_Category"));
//				productDetails.setProductDiscount(res.getDouble("Product_Discount"));
//				listOfProd1.add(productDetails);
//			}
//			return listOfProd1;
//			
//		}
//	} catch (ClassNotFoundException | SQLException e) {
//		// TODO Auto-generated catch block
//		e.printStackTrace();
//	}
//	return null;
//}
//	
	
	
	

}
