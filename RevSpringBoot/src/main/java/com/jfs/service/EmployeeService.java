package com.jfs.service;

import java.util.List;

import org.springframework.stereotype.Component;

import com.jfs.dto.EmployeeRequestDto;
import com.jfs.dto.EmployeeResponseDto;
import com.jfs.model.Employee;

public interface EmployeeService {

	public EmployeeResponseDto addEmployee(EmployeeRequestDto employeeRequest);
	public EmployeeResponseDto findEmployeeByEmail(String email);
	public List<EmployeeResponseDto> getAllEmployees();
	public List<EmployeeResponseDto> getEmployeesSortBySalary(); 
}
