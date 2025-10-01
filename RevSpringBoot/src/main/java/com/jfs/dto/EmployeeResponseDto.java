package com.jfs.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeResponseDto {
	private long empId;
	private String empName;
	private String email;
	private double salary;
	private String dept;
}
