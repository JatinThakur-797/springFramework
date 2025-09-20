package com.autowiring.anotation;

public class Address {

	private String village;
	private String city;
	private String state;

	public Address() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Address(String village, String city, String state) {
		super();
		this.village = village;
		this.city = city;
		this.state = state;
	}

	public void setVillage(String village) {
		this.village = village;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public void setState(String state) {
		this.state = state;
	}

	@Override
	public String toString() {
		return "Address [village=" + village + ",\n city=" + city + ",\n state=" + state + "]";
	}

}
