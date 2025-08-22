package com.DTO;

import java.sql.Date;

public class UserVote {
	 private int sno;
	 private int userid;
	 private int csno;
	 private Date polldate;

	 public UserVote() {}

	 public UserVote(int sno, int userid, int csno, Date polldate) {
	    this.sno = sno;
	    this.userid = userid;
	    this.csno = csno;
	    this.polldate = polldate;
	 }

	public int getSno() {
		return sno;
	}

	public void setSno(int sno) {
		this.sno = sno;
	}

	public int getUserid() {
		return userid;
	}

	public void setUserid(int userid) {
		this.userid = userid;
	}

	public int getCsno() {
		return csno;
	}

	public void setCsno(int csno) {
		this.csno = csno;
	}

	public Date getPolldate() {
		return polldate;
	}

	public void setPolldate(Date polldate) {
		this.polldate = polldate;
	}
	 
	@Override
    public String toString() {
        return sno + " : UserID = " + userid + " : CSNO = " + csno + " : Date = " + polldate;
    }
}
