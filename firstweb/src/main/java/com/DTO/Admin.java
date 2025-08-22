package com.DTO;

public class Admin {
	private int adminid;
	private String adminname;
	private String password;
	private String email;
	private String phonenumber;
	
	public Admin() {};
	public Admin(int adminid,String adminname,String password,String email,String phonenumber) {
		this.adminid=adminid;
		this.adminname=adminname;
		this.password=password;
		this.email=email;
		this.phonenumber=phonenumber;
	}
	public int getAdminid() {
		return adminid;
	}
	public void setAdminid(int adminid) {
		this.adminid = adminid;
	}
	public String getAdminname() {
		return adminname;
	}
	public void setAdminname(String adminname) {
		this.adminname = adminname;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhonenumber() {
		return phonenumber;
	}
	public void setPhonenumber(String phonenumber) {
		this.phonenumber = phonenumber;
	}
	
	@Override
	public String toString() {
		return adminid+" : "+adminname+" : "+email+" : "+phonenumber;
	}
}
