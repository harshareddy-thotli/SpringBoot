package com.jfs.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.jfs.controller.EmployeeController;
import com.jfs.dao.EmployeeRepository;
import com.jfs.dto.EmployeeRequestDto;
import com.jfs.dto.EmployeeResponseDto;
import com.jfs.exceptions.EmployeeNotFoundException;
import com.jfs.model.Employee;
import com.jfs.service.EmployeeService;


@Service
public class EmployeeServiceImpl implements EmployeeService {
	
	@Autowired
	EmployeeRepository employeeRepository;
	
	@Autowired
	JavaMailSender javaMailSender;
	
	private static final Logger logger = LoggerFactory.getLogger(EmployeeServiceImpl.class);
	
	@Override
	public EmployeeResponseDto addEmployee(EmployeeRequestDto employeeRequest) {
		logger.debug("Entered into addEmployee method");
		Employee emp = new Employee();
		BeanUtils.copyProperties(employeeRequest, emp);
		Employee savedEmployee = employeeRepository.save(emp);
		logger.info("new Employee added");
		EmployeeResponseDto empResponse = new  EmployeeResponseDto();
		BeanUtils.copyProperties(savedEmployee, empResponse);
		sendEmail(savedEmployee);
		logger.debug("returning from addEmployee method");
		return empResponse;
	}

	private void sendEmail(Employee savedEmployee) {
		SimpleMailMessage sm = new SimpleMailMessage();
		sm.setTo(savedEmployee.getEmail());
		sm.setSubject("Employee Registration");
		sm.setFrom("harshavardhanreddythotli993@gmail.com");
		sm.setText("You have Successfully registered with empId : "+savedEmployee.getEmpId());
		javaMailSender.send(sm);
	}

	@Override
	public List<EmployeeResponseDto> getAllEmployees() {
		List<Employee> allEmployees = employeeRepository.findAll();
		return buildEmployeesListResponse(allEmployees);
	}

	private List<EmployeeResponseDto> buildEmployeesListResponse(List<Employee> allEmployees) {
		List<EmployeeResponseDto> empResponseList = new ArrayList();
		for(Employee emp:allEmployees) {
			EmployeeResponseDto empResponse = new EmployeeResponseDto();
			BeanUtils.copyProperties(emp, empResponse);
			empResponseList.add(empResponse); 
		}
		return empResponseList;
	}

	@Override
	public List<EmployeeResponseDto> getEmployeesSortBySalary() {
		Sort sort = Sort.by("salary").descending();
		PageRequest pageRequest = PageRequest.of(1,2,sort);
		List<Employee> sortedEmployees = employeeRepository.findAll(pageRequest).getContent();
		return buildEmployeesListResponse(sortedEmployees);

	}

	@Override
	public EmployeeResponseDto findEmployeeByEmail(String email) {
		Employee empByEmail = employeeRepository.findByEmail(email);
		if(empByEmail == null) {
			throw new EmployeeNotFoundException("Employee doesn't exist with the given email");
		}
		EmployeeResponseDto empResponse = new EmployeeResponseDto();
		BeanUtils.copyProperties(empByEmail, empResponse);
		return empResponse;
	}

	

}
