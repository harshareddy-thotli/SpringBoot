package com.jfs.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="employees")
public class User {
	
	@Id
	//@GeneratedValue(strategy=GenerationType.IDENTITY) //reverse bind
	@Column(name="empId")
	private int empId;
	
	private String email;
	
	private double salary;
	
	public User(String email, double salary) {
		super();
		this.email = email;
		this.salary = salary;
	}
	
	
	

}
