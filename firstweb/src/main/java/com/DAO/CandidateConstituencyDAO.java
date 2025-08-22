package com.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.DTO.CandidateConstituency;

public class CandidateConstituencyDAO {
	
	public String assignCandidateToConstituency(int candidateId, int constituencyId) {
		String status="failure";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
	        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/dbname", "root", "root");
	        PreparedStatement ps = con.prepareStatement("insert into candidateconstituency (candidateid, constituencyid) VALUES (?, ?)");
	        ps.setInt(1, candidateId);
            ps.setInt(2, constituencyId);
            int n = ps.executeUpdate();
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
	
	public List<CandidateConstituency> getAllCandidateConstituencies(){
		List<CandidateConstituency> list = new ArrayList<>();
		try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/dbname", "root", "root");
            PreparedStatement ps = con.prepareStatement("SELECT * FROM candidateconstituency");
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
            	CandidateConstituency cc=new CandidateConstituency();
            	cc.setCsno(rs.getInt("csno"));
            	cc.setCandidateid(rs.getInt("candidateid"));
            	cc.setConstituencyid(rs.getInt("constituencyid"));
            	list.add(cc);
            }
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	 public List<Integer> getCandidateIdsByConstituency(int constituencyId) {
	    List<Integer> candidateIds = new ArrayList<>();
	    try {
	        Class.forName("com.mysql.cj.jdbc.Driver");
	        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/dbname", "root", "root");
	        PreparedStatement ps = con.prepareStatement("SELECT candidateid FROM candidateconstituency WHERE constituencyid = ?");
	        ps.setInt(1, constituencyId);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	           candidateIds.add(rs.getInt("candidateid"));
	        }
	    } catch (Exception e) {
	       e.printStackTrace();
	      }
	    return candidateIds;
	 }
	 
	 public Integer getCSNO(int candidateId, int constituencyId) {
	    Integer csno = null;
	    try {
	        Class.forName("com.mysql.cj.jdbc.Driver");
	        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/dbname", "root", "root");
	        PreparedStatement ps = con.prepareStatement("SELECT csno FROM candidateconstituency WHERE candidateid = ? AND constituencyid = ?");
	        ps.setInt(1, candidateId);
	        ps.setInt(2, constituencyId);
	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            csno = rs.getInt("csno");
	        }
	     } 
	     catch (Exception e) {
	         e.printStackTrace();
	     }
	     return csno;
	  }
}
