package com.DTO;

public class User {
	private int userid;
	private String voterid;
	private String fullname;
	private String username;
	private String password;
	private int age;
	private String email;
	private String phonenumber;
	private int constituencyid;
	
	public User() {};
	public User(String voterid,String fullname,String username,String password,int age,String email,String phonenumber,int constituencyid) {
		this.voterid=voterid;
		this.fullname=fullname;
		this.username=username;
		this.password=password;
		this.age=age;
		this.email=email;
		this.phonenumber=phonenumber;
		this.constituencyid=constituencyid;
	}
	
	public int getUserid() {
		return userid;
	}
	public void setUserid(int userid) {
		this.userid = userid;
	}
	public String getVoterid() {
		return voterid;
	}
	public void setVoterid(String voterid) {
		this.voterid = voterid;
	}
	public String getFullname() {
		return fullname;
	}
	public void setFullname(String fullname) {
		this.fullname = fullname;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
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
	public int getConstituencyid() {
		return constituencyid;
	}
	public void setConstituencyid(int constituencyid) {
		this.constituencyid=constituencyid;
	}
	@Override
	public String toString() {
		return userid+" : "+voterid+"  : "+fullname+"  : "+username+"  : "+age+"  : "+email+"  : "+phonenumber+" : "+constituencyid;
	}
}
