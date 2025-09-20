package com.spel;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {

		ApplicationContext con = new ClassPathXmlApplicationContext("com/spel/config.xml");
		Spel spel = con.getBean("spel", Spel.class);
		System.out.println(spel);
	}
}
