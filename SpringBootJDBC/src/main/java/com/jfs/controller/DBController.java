package com.jfs.controller;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.jfs.SpringBootJdbcApplication;
import com.jfs.model.Employee;

@RestController
public class DBController {

    private final SpringBootJdbcApplication springBootJdbcApplication;
	
	@Autowired
	JdbcTemplate jdbcTemplate;

    DBController(SpringBootJdbcApplication springBootJdbcApplication) {
        this.springBootJdbcApplication = springBootJdbcApplication;
    }
	
	@GetMapping("/save")
	public String save() {
		jdbcTemplate.update("insert into employees values(?,?,?)",30,"email3@email.com",2600);
		return "Sa data";
	}
	@GetMapping("/hi")
	public String save1() {
		return "hi";
	}
	
	@GetMapping("/get")
	public void getEmployee() {
		jdbcTemplate.queryForObject("select * from employees where empId=12",new RowMapper<Employee>() {

			@Override
			public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
				return new Employee(rs.getInt(1),rs.getString(2),rs.getDouble(3));
			}
			
		});
	}
	
}
