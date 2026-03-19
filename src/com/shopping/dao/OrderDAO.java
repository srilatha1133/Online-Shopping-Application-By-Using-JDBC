package com.shopping.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.shopping.dto.Order_Details;
import com.shopping.util.JDBCConnection;

public class OrderDAO {
	
	private static final String insert="insert into order_details(Customer_Id, Product_Id, Product_Quantity, Order_Address, Order_Date) values (?,?,?,?,?)";
	public boolean insertOrderDetails(Order_Details orderDetails)
	{
		try {
			Connection connection=JDBCConnection.forMySqlConnection();
			PreparedStatement preparedStatement=connection.prepareStatement(insert);
			preparedStatement.setInt(1, orderDetails.getCustomerId());
			preparedStatement.setInt(2, orderDetails.getProductId());
			preparedStatement.setInt(3, orderDetails.getProductQuantity());
			preparedStatement.setString(4, orderDetails.getOrderAddress());
			preparedStatement.setDate(5, Date.valueOf(orderDetails.getOrderDate()));
			int result=preparedStatement.executeUpdate();
			if(result>0)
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

}
