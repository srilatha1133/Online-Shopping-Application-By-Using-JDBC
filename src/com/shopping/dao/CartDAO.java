package com.shopping.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.shopping.dto.Cart_Details;
import com.shopping.util.JDBCConnection;

public class CartDAO {
	private static final String insert="insert into cart_details(Product_Id, Customer_Id, Product_Quantity) values(?,?,?)";
	private static final String select="SELECT * FROM cart_details";
	public boolean inserCartDetails(Cart_Details cartDetails)
	{
		try {
			Connection connection=JDBCConnection.forMySqlConnection();
			PreparedStatement preparedStatement=connection.prepareStatement(insert);
			preparedStatement.setInt(1,cartDetails.getProductId());
			preparedStatement.setInt(2,cartDetails.getCutomerId());
			preparedStatement.setInt(3,cartDetails.getProductQuantity());
			int result=preparedStatement.executeUpdate();
			if(result>0)
			{
				return true;
			}
			else
				return false;
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return false;
		}
	}
	public List<Cart_Details> getCartDetails() {
	    List<Cart_Details> cartList = new ArrayList<>();
	    try {
	        Connection connection = JDBCConnection.forMySqlConnection();
	        PreparedStatement preparedStatement = connection.prepareStatement(select);
	        ResultSet rs = preparedStatement.executeQuery();

	        while (rs.next()) {
	            Cart_Details cart = new Cart_Details();
	            cart.setCartId(rs.getInt("Cart_Id"));
	            cart.setProductId(rs.getInt("Product_Id"));
	            cart.setCutomerId(rs.getInt("Customer_Id"));
	            cart.setProductQuantity(rs.getInt("Product_Quantity"));
	            cartList.add(cart);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return cartList;
	}
	
	
	
	
	
}
