package com.shopping.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.mysql.cj.xdevapi.Result;
import com.shopping.dto.Customer_Details;
import com.shopping.util.JDBCConnection;

public class CustomerDAO {

	private static final String insert="insert into customer_details(Customer_Name, Customer_EmailId, Custometr_Mobile_Number, Customer_Address, Customer_Gender, Customer_Password) values (?,?,?,?,?,?)";
	private static final String select_all_customers="select * from customer_details";
	private static final String customer_login="select * from customer_details where (Customer_EmailId=? or Custometr_Mobile_Number=?) and Customer_Password=?";
	public Boolean insertCustomerDetails(Customer_Details customerDetails)

	{
		try {
			
			Connection conection=JDBCConnection.forMySqlConnection();
					
			PreparedStatement preparedStatement=conection.prepareStatement(insert);
			preparedStatement.setString(1, customerDetails.getCustomerName());
			preparedStatement.setString(2,customerDetails.getCustomerEmail());
			preparedStatement.setLong(3, customerDetails.getCustometMobileNo());
			preparedStatement.setString(4, customerDetails.getCustomerAddress());
			preparedStatement.setString(5, customerDetails.getCustomerGender());
			preparedStatement.setString(6, customerDetails.getCustomerPassword());
			int res=preparedStatement.executeUpdate();
			if(res>0)
			{
				return true;
			}
			else
			{
				return false;
			}
		} catch (ClassNotFoundException |SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	public List<Customer_Details> selectAllCustomerDetails()
	{
		try {
		
			Connection connection=JDBCConnection.forMySqlConnection();
			PreparedStatement ps=connection.prepareStatement(select_all_customers);
			ResultSet res=ps.executeQuery();
			List<Customer_Details> listOfCustomers=new ArrayList<Customer_Details>();
			while(res.next())
			{
				Customer_Details customerDetails=new Customer_Details();
				customerDetails.setCustomerEmail(res.getString("Customer_EmailId"));
				customerDetails.setCustometMobileNo(res.getLong("Custometr_Mobile_Number"));
				customerDetails.setCustomerPassword(res.getString("Customer_Password"));
				listOfCustomers.add(customerDetails);
			}
			return listOfCustomers;
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;	
	}
	public Customer_Details selectCustomerDetailsByUsingidOrMobileNumberAndPassword(String emailOrmobilenumber,String password)
	{
		try
		{
			Connection connection=JDBCConnection.forMySqlConnection();
			PreparedStatement preparedStatement=connection.prepareStatement(customer_login);
			preparedStatement.setString(1, emailOrmobilenumber);
			preparedStatement.setString(2, emailOrmobilenumber);
			preparedStatement.setString(3,password);
			ResultSet res=preparedStatement.executeQuery();
			if(res.next())
			{
				Customer_Details cusDetails=new Customer_Details();
				cusDetails.setCustomerId(res.getInt("Customer_Id"));
				cusDetails.setCustomerName(res.getString("Customer_Name"));
				cusDetails.setCustomerEmail(res.getString("Customer_EmailId"));
				cusDetails.setCustomerGender(res.getString("Customer_Gender"));
				cusDetails.setCustomerAddress(res.getString("Customer_Address"));
				cusDetails.setCustomerPassword(res.getString("Customer_Password"));
				cusDetails.setCustometMobileNo(res.getLong("Custometr_Mobile_Number"));
				return cusDetails;
			}
//			else
//			{
//				return false;
//			}
		}
		catch (ClassNotFoundException |SQLException e) {
			e.printStackTrace();
			
			
		}
		return null;
		
	}
}

