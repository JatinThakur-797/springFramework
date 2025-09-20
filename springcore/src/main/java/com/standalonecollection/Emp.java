package com.standalonecollection;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class Emp {

	private List<String> name;

	private List<String> phone;
	private Set<String> address;
	private Map<String, String> course;

	public void setName(List<String> name) {
		this.name = name;
	}

	public void setPhone(List<String> phone) {
		this.phone = phone;
	}

	public void setAddress(Set<String> address) {
		this.address = address;
	}

	public void setCourse(Map<String, String> course) {
		this.course = course;
	}

	@Override
	public String toString() {
		return "Emp [\nname=" + name + ", \nphone=" + phone + ", \naddress=" + address + ", \ncourse=" + course + "]";
	}

}
