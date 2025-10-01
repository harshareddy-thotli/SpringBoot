package com.jfs.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.jdbc.core.JdbcTemplate;

import com.jfs.dto.EmployeeResponseDto;
import com.jfs.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee,Long>  {
	
	Employee findByEmail(String email);
}
