package com.shopping.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.shopping.dto.Payment_Details;
import com.shopping.util.JDBCConnection;

public class PaymentDAO {
	
	private static final String insert ="insert into payment_details(Customer_Id, Product_Id, Payment_Type, Payment_Status, amount, Payment_Date) values(?,?,?,?,?,?)";
	public boolean insertPaymentDetails(Payment_Details payment_Details)
	{
		try {
			Connection connection=JDBCConnection.forMySqlConnection();
			PreparedStatement preparedStatement=connection.prepareStatement(insert);
			preparedStatement.setInt(1,payment_Details.getCustomerId());
			preparedStatement.setInt(2, payment_Details.getProductId());
			preparedStatement.setString(3, payment_Details.getPaymentType());
			preparedStatement.setString(4, payment_Details.getPaymentStatus());
			preparedStatement.setDouble(5,payment_Details.getAmount());
			preparedStatement.setDate(6,Date.valueOf(payment_Details.getPaymentDat()));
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
