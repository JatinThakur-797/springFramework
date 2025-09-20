package com.autowiring.anotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App {
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("com/autowiring/anotation/config.xml");
		Student s1 = (Student) context.getBean("studentBean");
		System.out.println(s1);
	}
}
