package com.jfs.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jfs.model.User;
import com.jfs.service.UserService;

@RestController
public class UserController {
	
	@Autowired
	UserService userService;
	
	@PostMapping("/save")
	public User addUser(@RequestBody User user) {
		return userService.save(user);
	}
	
	@GetMapping("/get/{id}")
	public User getUser(@PathVariable(name="id") long id) {
		return userService.getUser(id);
	}
	
}
