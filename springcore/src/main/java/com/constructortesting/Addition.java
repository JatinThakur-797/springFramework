package com.constructortesting;

class Addition {
	private int a;
	private int b;

	public Addition(double a, double b) {
		super();
		System.out.println("Double Constructor");
		this.a = (int) a;
		this.b = (int) b;
	}

	public Addition(int a, int b) {
		super();
		System.out.println("Int Addition");
		this.a = a;
		this.b = b;
	}

	public int doSum() {
		return (this.a + this.b);
	}

}