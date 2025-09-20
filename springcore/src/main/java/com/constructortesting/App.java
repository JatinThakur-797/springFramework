package com.constructortesting;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext("com/constructortesting/constructorConfig.xml");
		Addition addition = context.getBean("addBeans", Addition.class);
		System.out.println("Sum :" + addition.doSum());
	}

}
