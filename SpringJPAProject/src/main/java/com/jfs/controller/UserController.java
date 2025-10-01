package com.jfs.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jfs.model.User;
import com.jfs.service.UserPageService;
import com.jfs.service.UserService;

@RestController
public class UserController {
	
	@Autowired
	UserService userService;
	
	@Autowired
	UserPageService userPageService;
	
	@PostMapping("/save")
	public void save() {
		userService .save();
	}
	
	
	@GetMapping("/user-byid")
	public void getUser() {
		
		userService.getUserByName();
		
	}
	
	
	@GetMapping("/user-byemail")
	public void userByEmail() {
		
		userService.getUserByEmail();
		
	}
	@GetMapping("/get-byemail")
	public void getByEmail() {
		
		userService.getUserByEmail();
		
	}
	
	@GetMapping("/getByEmailAndSalary")
	public User getByEmailAndSalary(@RequestParam(name="email")String email,@RequestParam(name="salary")Double salary) {
		return userService.findByEmailAndSalary(email, salary);
		
	} 
	
	@GetMapping("/getUserByPageAndSorted")
	public Page<User> getUserByPage(@RequestParam(name= "page")int page,@RequestParam(name= "size")int size){
		Page<User> userByPage = userPageService.getUserByPageAndSort(page, size);
		return userByPage;
	}
	
}
