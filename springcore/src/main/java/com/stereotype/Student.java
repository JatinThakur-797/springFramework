package com.stereotype;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("ob")

public class Student {
	public static int i = 34;
	@Value("Jatin")
	private String studentName;
	@Value("Dhar")
	private String city;
	@Value("#{friends}")
	private List<String> friends;

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public void setFriends(List<String> friends) {
		this.friends = friends;
	}

	public List<String> getFriends() {
		return friends;
	}

	@Override
	public String toString() {
		return "Student [studentName=" + studentName + ", city=" + city + ", friends=" + friends + "]";
	}

}
