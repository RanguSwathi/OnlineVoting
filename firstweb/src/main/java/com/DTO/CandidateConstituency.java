package com.DTO;

public class CandidateConstituency {
	 private int csno;
	 private int candidateid;
	 private int constituencyid;

	 public CandidateConstituency() {}

	 public CandidateConstituency(int csno, int candidateid, int constituencyid) {
	    this.csno = csno;
	    this.candidateid = candidateid;
	    this.constituencyid = constituencyid;
	 }

	public int getCsno() {
		return csno;
	}

	public void setCsno(int csno) {
		this.csno = csno;
	}

	public int getCandidateid() {
		return candidateid;
	}

	public void setCandidateid(int candidateid) {
		this.candidateid = candidateid;
	}

	public int getConstituencyid() {
		return constituencyid;
	}

	public void setConstituencyid(int constituencyid) {
		this.constituencyid = constituencyid;
	}

	@Override
    public String toString() {
        return csno + " : CandidateID = " + candidateid + " : ConstituencyID = " + constituencyid;
    } 
}
