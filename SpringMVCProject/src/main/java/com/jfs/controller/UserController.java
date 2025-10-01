package com.jfs.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.jfs.model.User;


@Controller
public class UserController {
	
	@GetMapping("/home")
	public String homePage(Model model) {
		model.addAttribute("name","Mahesh");
		return "home";
	}
	
	@GetMapping("/form")
	public String formPage(Model model) {
		model.addAttribute("user",new User());
		return "form";
	}
	
	@PostMapping("/formdata")
	public String formData(@RequestParam(name="name") String name,@RequestParam(name="password")String password,Model model) {
		model.addAttribute("name",name);
		model.addAttribute("password",password);
		return "formdata";
	}
	
	@GetMapping("/list")
	public String list(Model model) {
		List <User> user = new ArrayList();
		user.add(new User("ab","cd"));
		user.add(new User("Happy","sam"));
		user.add(new User("Vaishnavi","Vysh"));
		model.addAttribute("user",user);
		return "list";
	}

//    private final WelcomeController welcomeController;
//
//    UserController(WelcomeController welcomeController) {
//        this.welcomeController = welcomeController;
//    }
//	
//	@GetMapping("/home")
//	public String home(Model model) {
//		model.addAttribute("name"," harsha ");
//		model.addAttribute("user",new User());
//		return "home";
//	}
//	
//	@PostMapping("/submit")
//	public String submit(@RequestParam(name="name") String name,@RequestParam(name="password")String password,Model model) {
//		model.addAttribute("name",name);
//		model.addAttribute("password",password);
//		return "success";
//	}
//	
//	@PostMapping("/submitObject")
//	public String submitObject(@ModelAttribute("user")User user,Model model) {
//		model.addAttribute("name",user.getName());
//		model.addAttribute("password",user.getPassword());
//		return "success";
//	}
//	
//	@GetMapping("/users")
//	public String users(Model model) {
//		List<User> users = new ArrayList();
//		users.add(new User("ab","abp"));
//		users.add(new User("ab1","abp1"));
//		users.add(new User("ab2","abp2"));
//		model.addAttribute("users",users);
//		return "users";
//		
//		
//	}
	
	
}
