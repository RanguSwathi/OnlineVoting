package com.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.DTO.Constituency;

public class ConstituencyDAO {
	public List<Constituency> getAllConstituencies(){
		List<Constituency> list = new ArrayList<>();
		try {
			Connection con=DBUtility.getConnection();
            PreparedStatement ps=con.prepareStatement("select * from constituency");
            ResultSet rs=ps.executeQuery();
            while(rs.next()) {
            	Constituency c=new Constituency();
            	c.setConstituencyid(rs.getInt("constituencyid"));
            	c.setConstituencyname(rs.getString("constituencyname"));
            	list.add(c);
            	//System.out.println("DAO called, found " + list.size() + " constituencies");
            }
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	public String addConstituency(Constituency c) {
		String status="failure";
		try {
			Connection con=DBUtility.getConnection();
	        PreparedStatement ps = con.prepareStatement("INSERT INTO constituency (constituencyname) VALUES (?)");
	        ps.setString(1, c.getConstituencyname());
	        int n=ps.executeUpdate();
	        if(n>0) {
	            status="success";
	            System.out.println(n+"row(s) affected");
	        }
	        else {
	            System.out.println("something went wrong");
	        }
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return status;
	}
	
	public String updateConstituency(Constituency c) {
		String status="failure";
		try {
			Connection con=DBUtility.getConnection();
	        PreparedStatement ps = con.prepareStatement("update constituency set constituencyname=? where constituencyid=?");
	        ps.setString(1, c.getConstituencyname());
	        ps.setInt(2, c.getConstituencyid());
	        int n=ps.executeUpdate();
	        if(n>0) {
	            status="success";
	            System.out.println(n+"row(s) affected");
	        }
	        else {
	            System.out.println("something went wrong");
	        }
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return status;
	}
	
	public String deleteConstituency(int constituencyid) {
		String status="failure";
		try {
			Connection con=DBUtility.getConnection();
	        PreparedStatement ps = con.prepareStatement("delete from constituency where constituencyid=?");
	        ps.setInt(1, constituencyid);
	        int n=ps.executeUpdate();
	        if(n>0) {
	            status="success";
	            System.out.println(n+"row(s) affected");
	        }
	        else {
	            System.out.println("something went wrong");
	        }
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return status;
	}
}
