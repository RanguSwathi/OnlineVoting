package com.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.DTO.Candidate;


public class CandidateDAO {
	
	
	public String addCandidate(Candidate c) {
		String status="failure";
		try {
			Connection con=DBUtility.getConnection();
			PreparedStatement ps=con.prepareStatement("insert into candidate(cname,password,party,email,phonenumber)values(?,?,?,?,?)");
			ps.setString(1, c.getCname());
			ps.setString(2, c.getPassword());
			ps.setString(3, c.getParty());
			ps.setString(4, c.getEmail());
			ps.setString(5, c.getPhonenumber());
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
	
	public String updateCandidate(Candidate c) {
		String status="failure";
		try {
			Connection con=DBUtility.getConnection();
			PreparedStatement ps=con.prepareStatement("update candidate set cname=?,party=?,email=?,phonenumber=? where candidateid=?");
			ps.setString(1, c.getCname());
			ps.setString(2, c.getPassword());
			ps.setString(3, c.getParty());
			ps.setString(4, c.getEmail());
			ps.setString(5, c.getPhonenumber());
			ps.setInt(6, c.getCandidateid());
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
	
	public String deleteCandidate(int candidateid) {
		String status="failure";
		try {
			Connection con=DBUtility.getConnection();
			
			PreparedStatement ps1 = con.prepareStatement("DELETE FROM candidateconstituency WHERE candidateid = ?");
	        ps1.setInt(1, candidateid);
	        ps1.executeUpdate();
	        
			PreparedStatement ps=con.prepareStatement("delete  from candidate where candidateid=?");
			ps.setInt(1, candidateid);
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
	
	public List<Candidate> getAllCandidates(){
		List<Candidate>list=new ArrayList<>();
		try {
			Connection con=DBUtility.getConnection();
			PreparedStatement ps=con.prepareStatement("select * from candidate");
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				Candidate c=new Candidate();
				c.setCandidateid(rs.getInt("candidateid"));
				c.setCname(rs.getString("cname"));
				c.setPassword(rs.getString("password"));
				c.setParty(rs.getString("party"));
				c.setEmail(rs.getString("email"));
				c.setPhonenumber(rs.getString("phonenumber"));
				list.add(c);
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
    public List<Map<String, String>> getAllCandidatesWithCSNO() {
        List<Map<String, String>> list = new ArrayList<>();
        try {
            Connection con = DBUtility.getConnection();
            String query = "SELECT cc.csno, c.cname, c.party FROM candidate c JOIN candidateconstituency cc ON c.candidateid = cc.candidateid";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Map<String, String> data = new HashMap<>();
                data.put("csno", String.valueOf(rs.getInt("csno")));
                data.put("cname", rs.getString("cname"));
                data.put("party", rs.getString("party"));
                list.add(data);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    
    public int addCandidateAndGetId(Candidate c) {
        int candidateId = 0;
        try {
            Connection con = DBUtility.getConnection();
            String sql = "INSERT INTO candidate (cname, password, party, email, phonenumber) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, c.getCname());
            ps.setString(2, c.getPassword());
            ps.setString(3, c.getParty());
            ps.setString(4, c.getEmail());
            ps.setString(5, c.getPhonenumber());
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                candidateId = rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return candidateId;
    }

    public String linkCandidateToConstituency(int candidateId, int constituencyId) {
        String status = "failure";
        try {
            Connection con = DBUtility.getConnection();
            String sql = "INSERT INTO candidateconstituency (candidateid, constituencyid) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, candidateId);
            ps.setInt(2, constituencyId);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                status = "success";
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }
    
    public boolean candidateExists(String email) {
        boolean exists = false;
        try {
            Connection con = DBUtility.getConnection();
            String sql = "SELECT COUNT(*) FROM candidate WHERE email = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                exists = rs.getInt(1) > 0;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return exists;
    }
    
    public int getCsnoByCandidateId(int candidateId) {
        int csno = 0;
        try (Connection con = DBUtility.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT csno FROM candidateconstituency WHERE candidateid=?")) {
            
            ps.setInt(1, candidateId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                csno = rs.getInt("csno");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return csno; 
    }

    public int getConstituencyIdByCandidateId(int candidateId) {
        int constituencyId = 0;
        try (Connection con = DBUtility.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "SELECT constituencyid FROM candidateconstituency WHERE candidateid=?")) {
            ps.setInt(1, candidateId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                constituencyId = rs.getInt("constituencyid");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return constituencyId;
    }
    
    public List<Candidate> getCandidatesByConstituency(int constituencyId) {
        List<Candidate> candidates = new ArrayList<>();
        String query = "SELECT c.candidateid, c.cname, c.party " +
                       "FROM candidate c " +
                       "JOIN candidateconstituency cc ON c.candidateid = cc.candidateid " +
                       "WHERE cc.constituencyid = ?";
        try (Connection con = DBUtility.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, constituencyId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Candidate c = new Candidate();
                c.setCandidateid(rs.getInt("candidateid"));
                c.setCname(rs.getString("cname"));
                c.setParty(rs.getString("party"));
                candidates.add(c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return candidates;
    }


}
