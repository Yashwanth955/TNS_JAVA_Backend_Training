package com.tns.inheritence;

public class Student extends Citizen {
	private int rollNo;
	private String CollegeName;
	
	public int getRollNo() {
		return rollNo;
	}
	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}
	public String getCollegeName() {
		return CollegeName;
	}
	public void setCollegeName(String collegeName) {
		CollegeName = collegeName;
	}
	public Student(String name, String aadharNo, String address, long phno, String CollegeName, int rollNo) {
		super(name, aadharNo, address, phno);
		this.CollegeName = CollegeName;
		this.rollNo = rollNo;
		
	}
	@Override
	public String toString() {
		return "Student [rollNo=" + rollNo + ", CollegeName=" + CollegeName + "]";
	}

	
}
