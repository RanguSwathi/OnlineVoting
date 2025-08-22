package com.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.DTO.UserVote;

public class UserVoteDAO {
	
	String status="failure";
	public boolean hasAlreadyVoted(int userid) {
		boolean hasvoted=false;
		try {
	        Connection con = DBUtility.getConnection();
	        PreparedStatement ps=con.prepareStatement("select * from uservote where userid=?");
	       ps.setInt(1, userid);
	       ResultSet rs=ps.executeQuery();
	       if(rs.next()) {
	    	   hasvoted=true;
	       }
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return hasvoted;
	}
	
	public boolean castVote(int userid, int csno) {
		boolean result=false;
		try {
			Connection con = DBUtility.getConnection();
	        PreparedStatement ps=con.prepareStatement("insert into uservote(userid,csno,polldate) values(?,?,current_date())");
	        
	        ps.setInt(1, userid);
	        ps.setInt(2, csno);
//	        ps.setDate(3, u.getPolldate());
	        System.out.println("Trying to insert: userid=" + userid + ", csno=" + csno);
	        int n=ps.executeUpdate();
	        if(n>0) {
	        	result=true;
	        	System.out.println(n+"row(s) affected");
	        }
	        else {
	        	System.out.println("something went wrong");
	        }
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	
	public List<Map<String,String>> getCandidateResults() {
	    List<Map<String,String>> results = new ArrayList<>();
	    
	    String query = "SELECT c.cname, c.party, COUNT(uv.csno) AS votes " +
	                   "FROM candidate c " +
	                   "JOIN candidateconstituency cc ON c.candidateid = cc.candidateid " +
	                   "LEFT JOIN uservote uv ON uv.csno = cc.csno " +
	                   "GROUP BY c.candidateid, c.cname, c.party " +
	                   "ORDER BY votes DESC";

	    try {
	        Connection con = DBUtility.getConnection();
	        PreparedStatement ps = con.prepareStatement(query);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            Map<String, String> data = new HashMap<>();
	            data.put("cname", rs.getString("cname"));
	            data.put("party", rs.getString("party"));
	            data.put("votes", String.valueOf(rs.getInt("votes")));
	            results.add(data);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return results;
	}

}
