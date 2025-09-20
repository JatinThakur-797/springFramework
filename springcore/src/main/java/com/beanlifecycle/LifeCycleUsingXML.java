package com.beanlifecycle;

public class LifeCycleUsingXML {
	private int i;

//	public LifeCycleUsingXML() {
//		super();
//		// TODO Auto-generated constructor stub
//	}

	public void setI(int i) {
		System.out.println("Setter method called");
		this.i = i;
		for (int j = 0; j < this.i; j++) {
			System.out.println("hello");
		}
	}

	public void init() {
		System.out.println("Beans Initionlize");
	}

	public void destroy() {
		System.out.println("Beans going to destroy");
	}

}
