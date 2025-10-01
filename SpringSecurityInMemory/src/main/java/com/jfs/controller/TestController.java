package com.jfs.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
	
	@GetMapping("/hi")
	public String hi() {
		return "Hi!!";
	}
	
	@GetMapping("/bye")
	public String bye() {
		return "Bye!";
	}
	@GetMapping("/open")
	public String open() {
		return "Open for all";
		
	}
	@GetMapping("/noaccess")
	public String noAccess(){
		return "no access";
	}
	
}
