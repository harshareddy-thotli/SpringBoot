package com.jfs.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jfs.model.Person;

@RestController
public class LoginController {
	
	@PostMapping("/login")
	public String login(@RequestBody Person person) {
		return "You are Logged in";
	}
}
