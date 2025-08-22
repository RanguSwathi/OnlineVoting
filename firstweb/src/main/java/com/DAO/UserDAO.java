package com.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.DTO.User;

public class UserDAO {
	
	
	public boolean addUser(User u) {
		boolean status=false;
		try {
			Connection con=DBUtility.getConnection();
			PreparedStatement ps=con.prepareStatement("insert into user(voterid, fullname, username, password, age, email, phonenumber,constituencyid) values (?, ?, ?, ?, ?, ?, ?, ?)");
			ps.setString(1, u.getVoterid());
			ps.setString(2, u.getFullname());
			ps.setString(3, u.getUsername());
			ps.setString(4, u.getPassword());
			ps.setInt(5, u.getAge());
			ps.setString(6, u.getEmail());
			ps.setString(7, u.getPhonenumber());
			ps.setInt(8, u.getConstituencyid());
			int n=ps.executeUpdate();
			if(n>0) {
				status=true;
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
	
	public User validateUser(String username,String password) {
		User u=null;
		try {
			Connection con=DBUtility.getConnection();
			PreparedStatement ps=con.prepareStatement("select * from user where username=? and password=?");
			ps.setString(1, username);
			ps.setString(2, password);
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				u=new User();
				u.setUserid(rs.getInt("userid"));
				u.setFullname(rs.getString("fullname"));
				u.setUsername(rs.getString("username"));
				u.setPassword(rs.getString("password"));
				u.setEmail(rs.getString("email"));
				u.setAge(rs.getInt("age"));
				u.setVoterid(rs.getString("voterid"));
				u.setPhonenumber(rs.getString("phonenumber"));
				u.setConstituencyid(rs.getInt("constituencyid"));
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return u;
	}
	
	public boolean updateUser(User u) {
		boolean status=false;
		try {
			Connection con=DBUtility.getConnection();
			PreparedStatement ps=con.prepareStatement("update user set fullname=?,username=?,password=?,emai;=?,age=?,voterid=?,phonenumber=? where userid=?");
			ps.setString(1, u.getFullname());
			ps.setString(2, u.getUsername());
			ps.setString(3, u.getPassword());
			ps.setString(4, u.getEmail());
			ps.setInt(5, u.getAge());
			ps.setString(6, u.getVoterid());
			ps.setString(7, u.getPhonenumber());
			ps.setInt(8, u.getUserid());
			int n=ps.executeUpdate();
			if(n>0) {
				status=true;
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
	
	public boolean deleteUser(int userid) {
		boolean status=false;
		try {
			Connection con=DBUtility.getConnection();
			PreparedStatement ps=con.prepareStatement("delete from user where userid=?");
			ps.setInt(1, userid);
			int n=ps.executeUpdate();
			if(n>0) {
				status=true;
				System.out.println(n+"row(s) affected");
			}
			else {
				System.out.println("something went wrong");
			}
		}
		catch(Exception e) {
			System.out.println("something went wrong");
		}
		return status;
	}
	
	public List<User> viewAllUsers(){
		List<User>list=new ArrayList<>();
		try {
			Connection con=DBUtility.getConnection();
			PreparedStatement ps=con.prepareStatement("select * from user");
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				User u=new User();
				u.setUserid(rs.getInt("userid"));
	            u.setFullname(rs.getString("fullname"));
	            u.setUsername(rs.getString("username"));
	            u.setPassword(rs.getString("password"));
	            u.setVoterid(rs.getString("voterid"));
	            u.setEmail(rs.getString("email"));
	            u.setAge(rs.getInt("age"));
	            u.setPhonenumber(rs.getString("phonenumber"));
	            list.add(u);
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return list;
	}
}
