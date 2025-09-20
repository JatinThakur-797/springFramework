package com.autowiring.anotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class Student {
	private int studentId;
	private String studentName;
	private Address address;

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	@Autowired
	@Qualifier("addressBean")
	public void setAddress(Address address) {
		System.out.println("setaddres");
		this.address = address;
	}

	public Student(Address address) {
		super();
		System.out.println("constructor called");
		this.address = address;
		// TODO Auto-generated constructor stub
	}

	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Student [studentId=" + studentId + ",\n studentName=" + studentName + ",\n address=" + address + "]";
	}

}
