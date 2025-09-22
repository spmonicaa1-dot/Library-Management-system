package com.kce.library.model;



public class Member {
    protected int memberId;
    protected String name;
    protected int borrowLimit = 2;
    protected int borrowDays = 7;

    public Member(int memberId, String name) {
        this.memberId = memberId;
        this.name = name;
    }

    

    public int getMemberId() {
		return memberId;
	}



	public void setMemberId(int memberId) {
		this.memberId = memberId;
	}



	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	public int getBorrowLimit() {
		return borrowLimit;
	}



	public void setBorrowLimit(int borrowLimit) {
		this.borrowLimit = borrowLimit;
	}



	public int getBorrowDays() {
		return borrowDays;
	}



	public void setBorrowDays(int borrowDays) {
		this.borrowDays = borrowDays;
	}



	@Override
    public String toString() {
        return "Member ID: " + memberId + " Name: " + name;
    }
}
