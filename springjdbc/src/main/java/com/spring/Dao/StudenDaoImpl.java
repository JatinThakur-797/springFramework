package com.spring.Dao;

import java.util.HashMap;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;

import com.spring.jdbc.Student;

public class StudenDaoImpl implements StudenDao {

	private JdbcTemplate template;

	public JdbcTemplate getTemplate() {
		return template;
	}

	public void setTemplate(JdbcTemplate template) {
		this.template = template;
	}

	@Override
	public int insert(Student student) {
		// TODO Auto-generated method stub
		String querry = "insert into student(id,name,city) Values(:studentId,:studentName,:studentCity)";
		Map<String, Object> paramMap = new HashMap<>();
		paramMap.put("studentId", student.getId());
		paramMap.put("studentName", student.getName());
		paramMap.put("studentCity", student.getCity());

		int row = this.template.update(querry, paramMap);
		return row;
	}

}
