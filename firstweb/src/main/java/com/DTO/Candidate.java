package com.DTO;

public class Candidate {
	private int candidateid;
	private String cname;
	private String password;
	private String party;
	private String email;
	private String phonenumber;
	
	public Candidate() {};
	public Candidate(int candidateid,String cname,String password,String party,String email,String phonenumber) {
		this.candidateid=candidateid;
		this.cname=cname;
		this.password=password;
		this.party=party;
		this.email=email;
		this.phonenumber=phonenumber;
	}
	public int getCandidateid() {
		return candidateid;
	}
	public void setCandidateid(int candidateid) {
		this.candidateid = candidateid;
	}
	public String getCname() {
		return cname;
	}
	public void setCname(String cname) {
		this.cname = cname;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getParty() {
		return party;
	}
	public void setParty(String party) {
		this.party = party;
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
		return candidateid+" : "+cname+" : "+party+" : "+email+" : "+phonenumber;
	}
}
