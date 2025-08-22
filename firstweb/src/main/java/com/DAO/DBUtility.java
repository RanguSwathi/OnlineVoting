package com.DAO;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtility {
	public static Connection getConnection() {
		Connection con=null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/dbname","root","root");
			//con.setAutoCommit(true); 
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return con;
	}
}
