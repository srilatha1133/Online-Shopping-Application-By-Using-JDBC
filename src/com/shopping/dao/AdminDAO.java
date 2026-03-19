package com.shopping.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.shopping.dto.Admin_Details;
import com.shopping.util.JDBCConnection;

public class AdminDAO {
	//Admin_Details adminDetails=new Admin_Details();
	
		private static String insert="insert into admin_details( Admin_EmailId, Admin_Password, Admin_Role) values (?,?,?)";
private static String admin_login="select * from admin_details where (Admin_EmailId=? and Admin_Password=?)";
	public boolean insertIntoAdminDetails(Admin_Details adminDetails)
	{
		try
		{
			Connection connection=JDBCConnection.forMySqlConnection();
			PreparedStatement preparedStatement=connection.prepareStatement(insert);
			preparedStatement.setString(1,adminDetails.getAdminEmailId());
			preparedStatement.setString(2, adminDetails.getAdminPassWord());
			preparedStatement.setString(3, adminDetails.getAdminRole());
			int res=preparedStatement.executeUpdate();
			if(res>0)
			{
				return true;
			}
			else
			{
				return false;
			}
		}
		catch (ClassNotFoundException |SQLException e) {
			e.printStackTrace();
			return false;
		
	}
	}
		public boolean selectAdminDetailsByUsingPasswordAndEmai(String aEmail,String aPassword)
		{
			try {
				Connection connection=JDBCConnection.forMySqlConnection();
				PreparedStatement preparedStatement=connection.prepareStatement(admin_login);
				preparedStatement.setString(1,aEmail);
				preparedStatement.setString(2, aPassword);
				//int res=preparedStatement.executeUpdate();
				ResultSet res=preparedStatement.executeQuery();
				
				if (res.next()) {
//		            Admin_Details admin = new Admin_Details();
//		            admin.setAdminEmailId(res.getString("Admin_EmailId"));
//		            admin.setAdminPassWord(res.getString("Admin_Password"));
//		            admin.setAdminRole(res.getString("Admin_Role"));
//		            return admin;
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

