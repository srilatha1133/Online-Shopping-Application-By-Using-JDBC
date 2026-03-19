package com.shopping.dto;

import java.io.Serializable;

public class Admin_Details implements Serializable{
	private int adminId;
	private String adminEmailId;
	private String adminPassWord;
	private String adminRole;
	
	public Admin_Details()
	{
		
	}

	public Admin_Details(int adminId, String adminEmailId, String adminPassWord, String adminRole) {
		super();
		this.adminId = adminId;
		this.adminEmailId = adminEmailId;
		this.adminPassWord = adminPassWord;
		this.adminRole = adminRole;
	}

	public int getAdminId() {
		return adminId;
	}

	public void setAdminId(int adminId) {
		this.adminId = adminId;
	}

	public String getAdminEmailId() {
		return adminEmailId;
	}

	public void setAdminEmailId(String adminEmailId) {
		this.adminEmailId = adminEmailId;
	}

	public String getAdminPassWord() {
		return adminPassWord;
	}

	public void setAdminPassWord(String adminPassWord) {
		this.adminPassWord = adminPassWord;
	}

	public String getAdminRole() {
		return adminRole;
	}

	public void setAdminRole(String adminRole) {
		this.adminRole = adminRole;
	}

	@Override
	public String toString() {
		return "Admin_Details \n adminId=" + adminId + " \n adminEmailId=" + adminEmailId + "\n adminPassWord="
				+ adminPassWord + "\n adminRole=" + adminRole + "]";
	}
	

}
