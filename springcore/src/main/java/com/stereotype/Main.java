package com.stereotype;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext("com/stereotype/config.xml");
		Student student = context.getBean("ob", Student.class);
		System.out.println(student.hashCode());
		System.out.println(context.getBean("ob").hashCode());

	}
}
