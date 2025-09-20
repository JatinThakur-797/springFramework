package com.spring.orm;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.spring.orm.dao.StudentDao;
import com.spring.orm.entities.Student;

public class App {
	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("C:\\Users\\mayan\\eclipse-workspace\\springOrm\\src\\main\\java\\config.xml");
		StudentDao sDao = context.getBean("studentDao", StudentDao.class);
		Student student = new Student(101, "jatin", "Dhar");
		int r = sDao.insert(student);
		System.out.println(r);
	}
}
