package com.spel;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Spel {

	@Value("#{T(java.lang.Math).sqrt(25)}")
	private int i;
	@Value("#{T(java.lang.Math).PI}")
	private double j;
	@Value("#{T(com.stereotype.Student).i}")
	private int k;
	@Value("#{spel.i+spel.j+spel.k}")
	private double sum;

	public int getI() {
		return i;
	}

	public double getJ() {
		return j;
	}

	public int getK() {
		return k;
	}

	@Override
	public String toString() {
		return "Spel [i=" + i + ", j=" + j + " k = " + k + " Sum =" + sum + "]";
	}

}
