package com.spring.jdbc;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.spring.Dao.StudenDao;

/**
 * Hello world!
 *
 */
public class App {

	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("com/spring/jdbc/config.xml");

		StudenDao sDao = context.getBean("studenDaoImpl", StudenDao.class);

		Student student = new Student(1084, "Raj", "Indore");
		int row = sDao.insert(student);
		if (row > 0) {
			System.out.println("insertion success");
		} else {
			System.out.println("Insertion failed");
		}
	}
}
