package com.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.DTO.Admin;

public class AdminDAO {
	
	
	public boolean validateAdmin(String adminname,String password) {
		boolean status=false;
		try {
			Connection con=DBUtility.getConnection();
			PreparedStatement ps=con.prepareStatement("select * from admin where adminname=? and password=?");
			ps.setString(1, adminname);
			ps.setString(2, password);
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				status=true;
			}
		}
			
		catch(Exception e) {
			e.printStackTrace();
		}
		return status;
	}
	
	public Admin getAdminDetails(int adminId) {
		Admin admin=null;
		try {
			Connection con=DBUtility.getConnection();
			PreparedStatement ps=con.prepareStatement("select * from admin where adminid=?");
			ps.setInt(1,adminId);
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				admin=new Admin();
				admin.setAdminid(rs.getInt("adminId"));
				admin.setAdminname(rs.getString("adminname"));
				admin.setPassword(rs.getString("password"));
				admin.setEmail(rs.getString("email"));
				admin.setPhonenumber(rs.getString("phonenumber"));
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return admin;
	}
	
	public Admin getAdminByName(String adminname) {
	    Admin admin = null;
	    try {
	        Connection con = DBUtility.getConnection();
	        String sql = "SELECT * FROM admin WHERE adminname=?";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, adminname);
	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            admin = new Admin();
	            admin.setAdminid(rs.getInt("adminid"));
	            admin.setAdminname(rs.getString("adminname"));
	            admin.setPassword(rs.getString("password"));
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return admin;
	}

}
