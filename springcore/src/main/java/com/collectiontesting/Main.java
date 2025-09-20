package com.collectiontesting;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("com/collectiontesting/collectionConfig.xml");
		Emp emp = context.getBean("empBean", Emp.class);
		System.out.println(emp);
	}
}
