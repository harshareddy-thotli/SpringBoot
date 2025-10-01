package com.jfs.controller;
import com.jfs.service.impl.EmployeeServiceImpl;

import io.micrometer.core.annotation.Counted;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jfs.dto.EmployeeRequestDto;
import com.jfs.dto.EmployeeResponseDto;
import com.jfs.model.Employee;

@RestController
public class EmployeeController {
	
	@Autowired
    EmployeeServiceImpl employeeServiceImpl;
	
	@Counted(value="add.employee.count")
	@PostMapping("/addEmployee")
	public EmployeeResponseDto addEmployee(@RequestBody EmployeeRequestDto employeeRequest) {
		return employeeServiceImpl.addEmployee(employeeRequest);
	}
	
	@GetMapping("/getAllEmployees")
	public List<EmployeeResponseDto> getAllEmployees(){
		return employeeServiceImpl.getAllEmployees();
	}
	@GetMapping("/getEmployeesSortBySalary")
	public List<EmployeeResponseDto> getEmployeesSortBySalary(){
		return employeeServiceImpl.getEmployeesSortBySalary();
	}
	
	@GetMapping("/findByEmail")
	public EmployeeResponseDto findEmployeeByEmail(@RequestParam(name="email") String email) {
		return employeeServiceImpl.findEmployeeByEmail(email);
	}
}
