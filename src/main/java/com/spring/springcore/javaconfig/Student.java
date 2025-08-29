package com.spring.springcore.javaconfig;

public class Student {
	
	private int studentId;
	private Address address;
	
	public void display() {
		this.address.display();
		System.out.println("Student display");
	}
	public Student(int studentId, Address adress) {
		super();
		this.studentId = studentId;
		this.address = adress;
	}
	@Override
	public String toString() {
		return "Studesnt [studentId=" + studentId + "]";
	}
	public int getStudentId() {
		return studentId;
	}
	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}

}
