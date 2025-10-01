package com.jfs.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.jfs.dto.EmployeeRequestDto;
import com.jfs.dto.EmployeeResponseDto;
import com.jfs.service.impl.EmployeeServiceImpl;

@Controller
public class EmployeeThymeLeafController {
	
	@Autowired
	EmployeeServiceImpl employeeServiceImpl;
	
	@GetMapping("/hi")
	public String addEmp(Model model) {
		model.addAttribute("employee",new EmployeeRequestDto());
		return "addEmployee";
	}
	
	@PostMapping("/addEmployeeFromForm")
	public String addEmployeeFromForm(@ModelAttribute("employee") EmployeeRequestDto emp,Model model) {
		EmployeeResponseDto employee = employeeServiceImpl.addEmployee(emp);
		model.addAttribute("name",employee.getEmpName());
		return "success";
		
	}
}
