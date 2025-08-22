package com.DTO;

public class Constituency {
	private int constituencyid;
    private String constituencyname;
    
    public Constituency() {}

    public Constituency(int constituencyid, String constituencyname) {
        this.constituencyid = constituencyid;
        this.constituencyname = constituencyname;
    }

	public int getConstituencyid() {
		return constituencyid;
	}

	public void setConstituencyid(int constituencyid) {
		this.constituencyid = constituencyid;
	}

	public String getConstituencyname() {
		return constituencyname;
	}

	public void setConstituencyname(String constituencyname) {
		this.constituencyname = constituencyname;
	}
    
	@Override
    public String toString() {
        return constituencyid + " : " + constituencyname;
    }
}
